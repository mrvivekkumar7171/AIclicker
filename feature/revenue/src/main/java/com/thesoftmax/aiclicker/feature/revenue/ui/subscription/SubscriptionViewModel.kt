package com.thesoftmax.aiclicker.feature.revenue.ui.subscription

import android.app.Activity
import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.thesoftmax.aiclicker.core.common.revenue.domain.IRevenueRepository
import com.thesoftmax.aiclicker.core.common.revenue.domain.model.AdState
import com.thesoftmax.aiclicker.core.common.revenue.domain.model.PlanType
import com.thesoftmax.aiclicker.core.common.revenue.domain.model.ProStatus
import com.thesoftmax.aiclicker.core.common.revenue.domain.model.RestorePurchaseResult
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject
import kotlin.time.Duration.Companion.seconds

@HiltViewModel
internal class SubscriptionViewModel @Inject constructor(
    private val revenueRepository: IRevenueRepository,
) : ViewModel() {

    private val isRestoringPurchases = MutableStateFlow(false)
    private val feedback = MutableStateFlow<SubscriptionFeedback?>(null)
    private val selectedPlanType = MutableStateFlow(PlanType.YEARLY)
    private var pendingAdActivity: Activity? = null

    val uiState: StateFlow<SubscriptionUiState> = combine(
        revenueRepository.creditStatus,
        revenueRepository.subscriptionPlans,
        revenueRepository.proStatus,
        revenueRepository.adsState,
        combine(isRestoringPurchases, feedback, selectedPlanType, ::Triple),
    ) { creditStatus, plans, proStatus, adsState, (restoring, message, selectedPlan) ->
        SubscriptionUiState(
            creditStatus = creditStatus,
            plans = plans,
            selectedPlanType = selectedPlan,
            isProUnlocked = proStatus.isProActive(),
            adsState = adsState,
            isRestoringPurchases = restoring,
            feedback = message,
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = SubscriptionUiState(),
    )

    init {
        revenueRepository.refreshCreditStatus()
        viewModelScope.launch {
            revenueRepository.creditStatus
                .map { it.cooldownRemainingMs > 0L || it.isAdFreeActive }
                .distinctUntilChanged()
                .collectLatest { needsTick ->
                    while (needsTick) {
                        delay(TICKER_INTERVAL)
                        revenueRepository.refreshCreditStatus()
                    }
                }
        }
        viewModelScope.launch {
            revenueRepository.adsState.collect { adsState ->
                when (adsState) {
                    AdState.READY -> {
                        val activity = pendingAdActivity ?: return@collect
                        pendingAdActivity = null
                        if (revenueRepository.canWatchRewardedAd()) {
                            revenueRepository.showAd(activity)
                        }
                    }
                    AdState.VALIDATED -> {
                        pendingAdActivity = null
                        revenueRepository.refreshCreditStatus()
                    }
                    AdState.ERROR -> {
                        if (pendingAdActivity != null) {
                            feedback.value = SubscriptionFeedback.AD_LOAD_FAILED
                        }
                        pendingAdActivity = null
                    }
                    else -> Unit
                }
            }
        }
    }

    fun refresh() {
        revenueRepository.refreshCreditStatus()
    }

    fun loadAdIfNeeded(context: Context) {
        revenueRepository.loadAdIfNeeded(context)
    }

    fun watchRewardedAd(activity: Activity) {
        if (!revenueRepository.canWatchRewardedAd()) {
            revenueRepository.refreshCreditStatus()
            return
        }
        val currentState = revenueRepository.adsState.value
        if (currentState == AdState.READY) {
            revenueRepository.showAd(activity)
        } else {
            pendingAdActivity = activity
            if (currentState == AdState.NOT_INITIALIZED) {
                revenueRepository.startUserConsentRequestUiFlowIfNeeded(activity)
            }
            revenueRepository.loadAdIfNeeded(activity)
        }
    }

    fun activateAdFreeDay() {
        revenueRepository.activateAdFreeDay()
        revenueRepository.refreshCreditStatus()
    }

    fun selectPlan(planType: PlanType) {
        selectedPlanType.value = planType
    }

    fun purchasePlan(activity: Activity, productId: String) {
        val launched = revenueRepository.startPlanPurchaseFlow(activity, productId)
        if (!launched) {
            feedback.value = SubscriptionFeedback.PURCHASE_UNAVAILABLE
        }
    }

    fun restorePurchases() {
        if (isRestoringPurchases.value) return
        viewModelScope.launch {
            isRestoringPurchases.value = true
            feedback.value = when (revenueRepository.restorePurchases()) {
                RestorePurchaseResult.Restored -> SubscriptionFeedback.RESTORED
                RestorePurchaseResult.NoPurchasesFound -> SubscriptionFeedback.NO_PURCHASES_FOUND
                RestorePurchaseResult.Unavailable -> SubscriptionFeedback.BILLING_UNAVAILABLE
            }
            isRestoringPurchases.value = false
        }
    }

    fun clearFeedback() {
        feedback.value = null
    }

    fun onSubscriptionClosed() {
        revenueRepository.notifyPaywallFinished()
    }

    override fun onCleared() {
        pendingAdActivity = null
    }
}

private fun ProStatus.isProActive(): Boolean = when (this) {
    is ProStatus.Verified,
    is ProStatus.GracePeriod,
    is ProStatus.Finalizing -> true
    else -> false
}

private val TICKER_INTERVAL = 1.seconds
