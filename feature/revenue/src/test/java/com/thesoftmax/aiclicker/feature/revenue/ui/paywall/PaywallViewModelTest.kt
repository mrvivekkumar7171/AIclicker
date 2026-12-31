package com.thesoftmax.aiclicker.feature.revenue.ui.paywall

import android.app.Activity
import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.ViewModelStore
import com.thesoftmax.aiclicker.core.common.revenue.config.AppConfig
import com.thesoftmax.aiclicker.core.common.revenue.data.credits.CreditStatus
import com.thesoftmax.aiclicker.core.common.revenue.domain.IRevenueRepository
import com.thesoftmax.aiclicker.core.common.revenue.domain.model.AdState
import io.mockk.every
import io.mockk.mockk
import io.mockk.verify
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.test.UnconfinedTestDispatcher
import kotlinx.coroutines.test.advanceTimeBy
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import kotlin.time.Duration.Companion.milliseconds

@OptIn(ExperimentalCoroutinesApi::class)
class PaywallViewModelTest {

    private val testDispatcher = UnconfinedTestDispatcher()

    private val creditStatusFlow = MutableStateFlow(CreditStatus())
    private val adsStateFlow = MutableStateFlow(AdState.LOADING)
    private val viewModelStore = ViewModelStore()

    private val mockRevenueRepository: IRevenueRepository = mockk(relaxed = true) {
        every { creditStatus } returns creditStatusFlow
        every { adsState } returns adsStateFlow
        every { canWatchRewardedAd() } returns true
        every { tryAutoActivateAdFreeForPlayback() } returns false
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

    private fun createViewModel(): PaywallViewModel {
        val factory = object : ViewModelProvider.Factory {
            @Suppress("UNCHECKED_CAST")
            override fun <T : ViewModel> create(modelClass: Class<T>): T =
                PaywallViewModel(mockRevenueRepository) as T
        }
        return ViewModelProvider(viewModelStore, factory)[PaywallViewModel::class.java]
    }

    @Test
    fun `finishes immediately when ad-free is already active or auto-activated`() = runTest(testDispatcher) {
        every { mockRevenueRepository.tryAutoActivateAdFreeForPlayback() } returns true

        val viewModel = createViewModel()

        assertEquals(PaywallUiState.Finished, viewModel.uiState.value)
        viewModelStore.clear()
    }

    @Test
    fun `shows loading while ad is loading`() = runTest(testDispatcher) {
        val viewModel = createViewModel()

        assertEquals(PaywallUiState.Loading, viewModel.uiState.value)
        viewModelStore.clear()
    }

    @Test
    fun `shows ready when ad is ready`() = runTest(testDispatcher) {
        val viewModel = createViewModel()

        adsStateFlow.value = AdState.READY

        assertEquals(
            PaywallUiState.Ready(
                creditsEarned = 0,
                creditsRequired = AppConfig.CREDITS_REQUIRED_FOR_DAY,
                adsWatchedIn12h = 0,
                maxAdsPer12h = AppConfig.MAX_ADS_PER_WINDOW,
            ),
            viewModel.uiState.value,
        )
        viewModelStore.clear()
    }

    @Test
    fun `shows cooldown when cooldownRemainingMs is positive`() = runTest(testDispatcher) {
        creditStatusFlow.value = CreditStatus(cooldownRemainingMs = 5_200L)

        val viewModel = createViewModel()

        assertEquals(
            PaywallUiState.Cooldown(
                remainingSeconds = 6,
                creditsEarned = 0,
                creditsRequired = AppConfig.CREDITS_REQUIRED_FOR_DAY,
            ),
            viewModel.uiState.value,
        )
        viewModelStore.clear()
    }

    @Test
    fun `shows limit reached when max ads watched in 12h`() = runTest(testDispatcher) {
        creditStatusFlow.value = CreditStatus(
            adsWatchedIn12h = AppConfig.MAX_ADS_PER_WINDOW,
            maxAdsPer12h = AppConfig.MAX_ADS_PER_WINDOW,
            canWatchAd = false,
        )

        val viewModel = createViewModel()

        assertEquals(
            PaywallUiState.LimitReached(
                adsWatchedIn12h = AppConfig.MAX_ADS_PER_WINDOW,
                maxAdsPer12h = AppConfig.MAX_ADS_PER_WINDOW,
            ),
            viewModel.uiState.value,
        )
        viewModelStore.clear()
    }

    @Test
    fun `watching first ad increments 0 to 1 and shows CreditEarned without finishing`() = runTest(testDispatcher) {
        val activity: Activity = mockk()
        val viewModel = createViewModel()

        adsStateFlow.value = AdState.READY
        viewModel.showAd(activity)
        adsStateFlow.value = AdState.VALIDATED
        creditStatusFlow.value = CreditStatus(availableCredits = 1, adsWatchedIn12h = 1, cooldownRemainingMs = 10_000L)

        val state = viewModel.uiState.value
        assertTrue(state is PaywallUiState.CreditEarned)
        state as PaywallUiState.CreditEarned
        assertEquals(1, state.creditsEarned)
        assertEquals(AppConfig.CREDITS_REQUIRED_FOR_DAY, state.creditsRequired)
        assertEquals(10, state.cooldownSeconds)
        assertFalse(state.limitReached)
        verify(exactly = 1) { mockRevenueRepository.tryAutoActivateAdFreeForPlayback() }
        viewModelStore.clear()
    }

    @Test
    fun `watching second ad increments 1 to 2 activates ad free and finishes`() = runTest(testDispatcher) {
        val activity: Activity = mockk()
        creditStatusFlow.value = CreditStatus(availableCredits = 1, adsWatchedIn12h = 1)
        val viewModel = createViewModel()

        adsStateFlow.value = AdState.READY
        viewModel.showAd(activity)
        creditStatusFlow.value = CreditStatus(availableCredits = 2, adsWatchedIn12h = 2)

        assertEquals(PaywallUiState.AdFreeActivated, viewModel.uiState.value)
        verify(exactly = 2) { mockRevenueRepository.tryAutoActivateAdFreeForPlayback() }

        advanceTimeBy(1_001.milliseconds)
        assertEquals(PaywallUiState.Finished, viewModel.uiState.value)
        viewModelStore.clear()
    }

    @Test
    fun `no race when AdState VALIDATED arrives before creditStatus increments`() = runTest(testDispatcher) {
        val activity: Activity = mockk()
        creditStatusFlow.value = CreditStatus(availableCredits = 1, adsWatchedIn12h = 1)
        val viewModel = createViewModel()

        adsStateFlow.value = AdState.READY
        viewModel.showAd(activity)
        adsStateFlow.value = AdState.VALIDATED
        assertTrue(viewModel.uiState.value !is PaywallUiState.AdFreeActivated)
        assertTrue(viewModel.uiState.value !is PaywallUiState.Finished)
        verify(exactly = 1) { mockRevenueRepository.tryAutoActivateAdFreeForPlayback() }

        creditStatusFlow.value = CreditStatus(availableCredits = 2, adsWatchedIn12h = 2)
        assertEquals(PaywallUiState.AdFreeActivated, viewModel.uiState.value)
        verify(exactly = 2) { mockRevenueRepository.tryAutoActivateAdFreeForPlayback() }
        viewModelStore.clear()
    }

    @Test
    fun `shows error when ad fails to load`() = runTest(testDispatcher) {
        val viewModel = createViewModel()

        adsStateFlow.value = AdState.ERROR

        assertEquals(
            PaywallUiState.Error(
                creditsEarned = 0,
                creditsRequired = AppConfig.CREDITS_REQUIRED_FOR_DAY,
            ),
            viewModel.uiState.value,
        )
        viewModelStore.clear()
    }

    @Test
    fun `auto shows ad only once`() = runTest(testDispatcher) {
        val activity: Activity = mockk()
        val viewModel = createViewModel()

        viewModel.onAdReadyForAutoShow(activity)
        viewModel.onAdReadyForAutoShow(activity)

        verify(exactly = 1) { mockRevenueRepository.showAd(activity) }
        viewModelStore.clear()
    }

    @Test
    fun `loadAdIfNeeded forwards when ad can be watched`() = runTest(testDispatcher) {
        val context: Context = mockk()
        val viewModel = createViewModel()

        viewModel.loadAdIfNeeded(context)

        verify(exactly = 1) { mockRevenueRepository.loadAdIfNeeded(context) }
        viewModelStore.clear()
    }
}
