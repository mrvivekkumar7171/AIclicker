package com.thesoftmax.aiclicker.feature.revenue.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope

import com.thesoftmax.aiclicker.core.common.revenue.domain.IRevenueRepository
import com.thesoftmax.aiclicker.core.common.revenue.domain.model.PurchaseState

import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.transformLatest

import javax.inject.Inject
import kotlin.time.Duration.Companion.seconds

@OptIn(ExperimentalCoroutinesApi::class)
@HiltViewModel
internal class BillingActivityViewModel @Inject constructor(
    private val revenueRepository: IRevenueRepository,
) : ViewModel() {

    init {
        revenueRepository.purchaseState
            .transformLatest<PurchaseState, Unit> { purchaseState ->
                if (purchaseState != PurchaseState.PENDING) return@transformLatest

                while (true) {
                    revenueRepository.refreshPurchases()
                    delay(PENDING_PURCHASE_POLLING_DURATION)
                }
            }
            .launchIn(viewModelScope)
    }

    fun refreshPurchaseState() {
        revenueRepository.refreshPurchases()
    }

    // Not called on configuration changes, unlike the activity onDestroy
    override fun onCleared() {
        revenueRepository.notifyPaywallFinished()
    }
}

internal val PENDING_PURCHASE_POLLING_DURATION = 3.seconds
