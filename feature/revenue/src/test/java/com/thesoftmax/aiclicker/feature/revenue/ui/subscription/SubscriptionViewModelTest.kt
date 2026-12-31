package com.thesoftmax.aiclicker.feature.revenue.ui.subscription

import android.app.Activity
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.ViewModelStore
import com.thesoftmax.aiclicker.core.common.revenue.config.AppConfig
import com.thesoftmax.aiclicker.core.common.revenue.data.credits.CreditStatus
import com.thesoftmax.aiclicker.core.common.revenue.domain.IRevenueRepository
import com.thesoftmax.aiclicker.core.common.revenue.domain.model.AdState
import com.thesoftmax.aiclicker.core.common.revenue.domain.model.PlanType
import com.thesoftmax.aiclicker.core.common.revenue.domain.model.ProPurchase
import com.thesoftmax.aiclicker.core.common.revenue.domain.model.ProStatus
import com.thesoftmax.aiclicker.core.common.revenue.domain.model.RestorePurchaseResult
import com.thesoftmax.aiclicker.core.common.revenue.domain.model.SubscriptionPlan
import io.mockk.coEvery
import io.mockk.every
import io.mockk.mockk
import io.mockk.verify
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.TestScope
import kotlinx.coroutines.test.advanceTimeBy
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runCurrent
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import kotlin.time.Duration.Companion.seconds

@OptIn(ExperimentalCoroutinesApi::class)
class SubscriptionViewModelTest {

    private val testDispatcher = StandardTestDispatcher()

    private val creditStatusFlow = MutableStateFlow(CreditStatus())
    private val plansFlow = MutableStateFlow<List<SubscriptionPlan>>(emptyList())
    private val proStatusFlow = MutableStateFlow<ProStatus>(ProStatus.NotPurchased("4.99 €"))
    private val adsStateFlow = MutableStateFlow(AdState.READY)
    private val viewModelStore = ViewModelStore()

    private val mockRevenueRepository: IRevenueRepository = mockk(relaxed = true) {
        every { creditStatus } returns creditStatusFlow
        every { subscriptionPlans } returns plansFlow
        every { proStatus } returns proStatusFlow
        every { adsState } returns adsStateFlow
        every { canWatchRewardedAd() } returns true
        every { startPlanPurchaseFlow(any(), any()) } returns true
        coEvery { restorePurchases() } returns RestorePurchaseResult.Restored
    }

    @Before
    fun setUp() {
        Dispatchers.setMain(testDispatcher)
    }

    @After
    fun tearDown() {
        viewModelStore.clear()
        Dispatchers.resetMain()
    }

    private fun TestScope.createViewModel(): SubscriptionViewModel {
        val factory = object : ViewModelProvider.Factory {
            @Suppress("UNCHECKED_CAST")
            override fun <T : ViewModel> create(modelClass: Class<T>): T =
                SubscriptionViewModel(mockRevenueRepository) as T
        }
        return ViewModelProvider(viewModelStore, factory)[SubscriptionViewModel::class.java].also { vm ->
            backgroundScope.launch { vm.uiState.collect {} }
        }
    }

    @Test
    fun `refreshes credit status on init and exposes pro unlock state`() = runTest(testDispatcher) {
        val viewModel = createViewModel()
        runCurrent()
        verify(atLeast = 1) { mockRevenueRepository.refreshCreditStatus() }
        assertFalse(viewModel.uiState.value.isProUnlocked)

        proStatusFlow.value = ProStatus.Verified(ProPurchase(orderId = "GPA.1", purchaseTimeMs = 1_000L))
        runCurrent()
        assertTrue(viewModel.uiState.value.isProUnlocked)
        viewModelStore.clear()
    }

    @Test
    fun `ticks every second while cooldown is active`() = runTest(testDispatcher) {
        creditStatusFlow.value = CreditStatus(cooldownRemainingMs = 3_000L)
        createViewModel()
        runCurrent()
        advanceTimeBy(2.seconds)
        runCurrent()

        verify(atLeast = 3) { mockRevenueRepository.refreshCreditStatus() }
        viewModelStore.clear()
    }

    @Test
    fun `watchRewardedAd shows ad immediately when ready`() = runTest(testDispatcher) {
        val activity: Activity = mockk()
        val viewModel = createViewModel()
        runCurrent()

        viewModel.watchRewardedAd(activity)

        verify(exactly = 1) { mockRevenueRepository.showAd(activity) }
        viewModelStore.clear()
    }

    @Test
    fun `activateAdFreeDay delegates to repository and refreshes status`() = runTest(testDispatcher) {
        val viewModel = createViewModel()
        runCurrent()

        viewModel.activateAdFreeDay()

        verify(exactly = 1) { mockRevenueRepository.activateAdFreeDay() }
        viewModelStore.clear()
    }

    @Test
    fun `purchasePlan reports feedback when launch fails`() = runTest(testDispatcher) {
        val activity: Activity = mockk()
        every { mockRevenueRepository.startPlanPurchaseFlow(activity, AppConfig.PRODUCT_LIFETIME) } returns false
        val viewModel = createViewModel()
        runCurrent()

        viewModel.purchasePlan(activity, AppConfig.PRODUCT_LIFETIME)
        runCurrent()

        assertEquals(SubscriptionFeedback.PURCHASE_UNAVAILABLE, viewModel.uiState.value.feedback)
        viewModelStore.clear()
    }

    @Test
    fun `restorePurchases maps repository results to feedback`() = runTest(testDispatcher) {
        val viewModel = createViewModel()
        runCurrent()

        coEvery { mockRevenueRepository.restorePurchases() } returns RestorePurchaseResult.Restored
        viewModel.restorePurchases()
        runCurrent()
        assertEquals(SubscriptionFeedback.RESTORED, viewModel.uiState.value.feedback)

        coEvery { mockRevenueRepository.restorePurchases() } returns RestorePurchaseResult.NoPurchasesFound
        viewModel.restorePurchases()
        runCurrent()
        assertEquals(SubscriptionFeedback.NO_PURCHASES_FOUND, viewModel.uiState.value.feedback)

        coEvery { mockRevenueRepository.restorePurchases() } returns RestorePurchaseResult.Unavailable
        viewModel.restorePurchases()
        runCurrent()
        assertEquals(SubscriptionFeedback.BILLING_UNAVAILABLE, viewModel.uiState.value.feedback)
        viewModelStore.clear()
    }

    @Test
    fun `selectedPlanType defaults to YEARLY and updates on selectPlan`() = runTest(testDispatcher) {
        val viewModel = createViewModel()
        runCurrent()

        assertEquals(PlanType.YEARLY, viewModel.uiState.value.selectedPlanType)

        viewModel.selectPlan(PlanType.LIFETIME)
        runCurrent()
        assertEquals(PlanType.LIFETIME, viewModel.uiState.value.selectedPlanType)

        viewModel.selectPlan(PlanType.WEEKLY)
        runCurrent()
        assertEquals(PlanType.WEEKLY, viewModel.uiState.value.selectedPlanType)
        viewModelStore.clear()
    }
}
