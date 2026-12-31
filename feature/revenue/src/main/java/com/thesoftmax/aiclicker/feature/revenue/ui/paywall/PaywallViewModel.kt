package com.thesoftmax.aiclicker.feature.revenue.ui.paywall

import android.app.Activity
import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.thesoftmax.aiclicker.core.common.revenue.config.AppConfig
import com.thesoftmax.aiclicker.core.common.revenue.data.credits.CreditStatus
import com.thesoftmax.aiclicker.core.common.revenue.domain.IRevenueRepository
import com.thesoftmax.aiclicker.core.common.revenue.domain.model.AdState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.launch
import javax.inject.Inject
import kotlin.math.ceil
import kotlin.time.Duration.Companion.seconds

@HiltViewModel
internal class PaywallViewModel @Inject constructor(
    private val revenueRepository: IRevenueRepository,
) : ViewModel() {

    private val _uiState = MutableStateFlow<PaywallUiState>(PaywallUiState.Loading)
    val uiState: StateFlow<PaywallUiState> = _uiState.asStateFlow()

    private val hasEarnedCreditInSession = MutableStateFlow(false)
    private val hasActivatedAdFree = MutableStateFlow(false)
    private var autoShowEnabled = true
    private var creditsBeforeAd: Int? = null

    init {
        revenueRepository.refreshCreditStatus()
        if (revenueRepository.tryAutoActivateAdFreeForPlayback()) {
            _uiState.value = PaywallUiState.Finished
        } else {
            observeCreditIncrements()
            observeState()
            observeCooldownTicker()
        }
    }

    private fun observeCreditIncrements() {
        viewModelScope.launch {
            revenueRepository.creditStatus.collect { creditStatus ->
                val baseline = creditsBeforeAd ?: return@collect
                if (creditStatus.availableCredits <= baseline) return@collect

                creditsBeforeAd = null
                if (creditStatus.availableCredits >= AppConfig.CREDITS_REQUIRED_FOR_DAY) {
                    revenueRepository.tryAutoActivateAdFreeForPlayback()
                    if (!hasActivatedAdFree.value) {
                        hasActivatedAdFree.value = true
                        viewModelScope.launch {
                            delay(AD_FREE_DISPLAY_DURATION)
                            _uiState.value = PaywallUiState.Finished
                        }
                    }
                } else {
                    hasEarnedCreditInSession.value = true
                    autoShowEnabled = false
                }
            }
        }
    }

    private fun observeState() {
        viewModelScope.launch {
            combine(
                revenueRepository.creditStatus,
                revenueRepository.adsState,
                hasEarnedCreditInSession,
                hasActivatedAdFree,
            ) { creditStatus, adsState, earnedInSession, activated ->
                when {
                    activated -> PaywallUiState.AdFreeActivated
                    creditStatus.isAdFreeActive -> PaywallUiState.Finished
                    earnedInSession && adsState != AdState.LOADING && adsState != AdState.SHOWING -> {
                        PaywallUiState.CreditEarned(
                            creditsEarned = creditStatus.availableCredits,
                            creditsRequired = AppConfig.CREDITS_REQUIRED_FOR_DAY,
                            cooldownSeconds = creditStatus.cooldownSeconds(),
                            limitReached = creditStatus.isLimitReached(),
                        )
                    }
                    creditStatus.isLimitReached() -> PaywallUiState.LimitReached(
                        adsWatchedIn12h = creditStatus.adsWatchedIn12h,
                        maxAdsPer12h = creditStatus.maxAdsPer12h,
                    )
                    creditStatus.cooldownRemainingMs > 0L -> PaywallUiState.Cooldown(
                        remainingSeconds = creditStatus.cooldownSeconds(),
                        creditsEarned = creditStatus.availableCredits,
                        creditsRequired = AppConfig.CREDITS_REQUIRED_FOR_DAY,
                    )
                    adsState == AdState.SHOWING || adsState == AdState.INITIALIZED || adsState == AdState.LOADING -> {
                        PaywallUiState.Loading
                    }
                    adsState == AdState.READY -> PaywallUiState.Ready(
                        creditsEarned = creditStatus.availableCredits,
                        creditsRequired = AppConfig.CREDITS_REQUIRED_FOR_DAY,
                        adsWatchedIn12h = creditStatus.adsWatchedIn12h,
                        maxAdsPer12h = creditStatus.maxAdsPer12h,
                    )
                    else -> PaywallUiState.Error(
                        creditsEarned = creditStatus.availableCredits,
                        creditsRequired = AppConfig.CREDITS_REQUIRED_FOR_DAY,
                    )
                }
            }.collect { nextState ->
                _uiState.value = nextState
            }
        }
    }

    private fun observeCooldownTicker() {
        viewModelScope.launch {
            revenueRepository.creditStatus
                .map { it.cooldownRemainingMs > 0L }
                .distinctUntilChanged()
                .collectLatest { isCoolingDown ->
                    while (isCoolingDown) {
                        delay(TICKER_INTERVAL)
                        revenueRepository.refreshCreditStatus()
                    }
                }
        }
    }

    fun loadAdIfNeeded(context: Context) {
        if (_uiState.value == PaywallUiState.Finished || hasActivatedAdFree.value) return
        if (!revenueRepository.canWatchRewardedAd()) return
        revenueRepository.loadAdIfNeeded(context)
    }

    fun showAd(activity: Activity) {
        if (!revenueRepository.canWatchRewardedAd()) {
            revenueRepository.refreshCreditStatus()
            return
        }
        hasEarnedCreditInSession.value = false
        creditsBeforeAd = revenueRepository.creditStatus.value.availableCredits
        revenueRepository.showAd(activity)
    }

    fun onAdReadyForAutoShow(activity: Activity) {
        if (!autoShowEnabled) return
        if (!revenueRepository.canWatchRewardedAd()) return
        autoShowEnabled = false
        creditsBeforeAd = revenueRepository.creditStatus.value.availableCredits
        revenueRepository.showAd(activity)
    }

    fun retryAd(context: Context) {
        hasEarnedCreditInSession.value = false
        autoShowEnabled = true
        creditsBeforeAd = null
        revenueRepository.refreshCreditStatus()
        if (revenueRepository.canWatchRewardedAd()) {
            revenueRepository.loadAdIfNeeded(context)
        }
    }
}

private fun CreditStatus.cooldownSeconds(): Int =
    if (cooldownRemainingMs <= 0L) 0 else ceil(cooldownRemainingMs / 1000.0).toInt()

private fun CreditStatus.isLimitReached(): Boolean =
    adsWatchedIn12h >= maxAdsPer12h

private val AD_FREE_DISPLAY_DURATION = 1.seconds
private val TICKER_INTERVAL = 1.seconds
