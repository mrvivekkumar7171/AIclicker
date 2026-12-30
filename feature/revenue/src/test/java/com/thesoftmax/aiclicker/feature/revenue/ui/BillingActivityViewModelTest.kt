package com.thesoftmax.aiclicker.feature.revenue.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.ViewModelStore

import com.thesoftmax.aiclicker.core.common.revenue.domain.IRevenueRepository
import com.thesoftmax.aiclicker.core.common.revenue.domain.model.PurchaseState

import io.mockk.every
import io.mockk.mockk
import io.mockk.verify

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.advanceTimeBy
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runCurrent
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain

import org.junit.After
import org.junit.Before
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class BillingActivityViewModelTest {

    private val testDispatcher = StandardTestDispatcher()

    private val purchaseStateFlow = MutableStateFlow(PurchaseState.NOT_PURCHASED)
    private val mockRevenueRepository: IRevenueRepository = mockk(relaxed = true) {
        every { purchaseState } returns purchaseStateFlow
    }

    private val viewModelStore = ViewModelStore()

    @Before
    fun setUp() {
        Dispatchers.setMain(testDispatcher)
    }

    @After
    fun tearDown() {
        viewModelStore.clear()
        Dispatchers.resetMain()
    }

    private fun createViewModel(): BillingActivityViewModel {
        val factory = object : ViewModelProvider.Factory {
            @Suppress("UNCHECKED_CAST")
            override fun <T : ViewModel> create(modelClass: Class<T>): T =
                BillingActivityViewModel(mockRevenueRepository) as T
        }
        return ViewModelProvider(viewModelStore, factory)[BillingActivityViewModel::class.java]
    }

    @Test
    fun `purchases are refreshed on request`() {
        createViewModel().refreshPurchaseState()

        verify(exactly = 1) { mockRevenueRepository.refreshPurchases() }
    }

    @Test
    fun `purchases are not polled while not pending`() = runTest(testDispatcher) {
        createViewModel()

        advanceTimeBy(PENDING_PURCHASE_POLLING_DURATION * 3)

        verify(exactly = 0) { mockRevenueRepository.refreshPurchases() }
    }

    @Test
    fun `purchases are polled while pending`() = runTest(testDispatcher) {
        createViewModel()

        purchaseStateFlow.value = PurchaseState.PENDING
        runCurrent()
        verify(exactly = 1) { mockRevenueRepository.refreshPurchases() }

        advanceTimeBy(PENDING_PURCHASE_POLLING_DURATION)
        runCurrent()
        verify(exactly = 2) { mockRevenueRepository.refreshPurchases() }

        purchaseStateFlow.value = PurchaseState.PURCHASED
        advanceTimeBy(PENDING_PURCHASE_POLLING_DURATION * 3)
        verify(exactly = 2) { mockRevenueRepository.refreshPurchases() }
    }

    @Test
    fun `paywall finished is notified once cleared`() {
        createViewModel()
        verify(exactly = 0) { mockRevenueRepository.notifyPaywallFinished() }

        viewModelStore.clear()

        verify(exactly = 1) { mockRevenueRepository.notifyPaywallFinished() }
    }
}
