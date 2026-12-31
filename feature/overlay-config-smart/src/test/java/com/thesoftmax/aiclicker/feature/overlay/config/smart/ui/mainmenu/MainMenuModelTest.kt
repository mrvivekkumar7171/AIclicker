package com.thesoftmax.aiclicker.feature.overlay.config.smart.ui.mainmenu

import android.content.Context
import android.os.Build

import com.thesoftmax.aiclicker.core.common.navigation.navigator.RevenueNavigator
import com.thesoftmax.aiclicker.core.common.navigation.navigator.getRevenueNavigator
import com.thesoftmax.aiclicker.core.common.revenue.domain.IRevenueRepository
import com.thesoftmax.aiclicker.core.processing.domain.SmartProcessingRepository
import com.thesoftmax.aiclicker.core.processing.domain.model.DetectionState
import com.thesoftmax.aiclicker.core.smart.debugging.domain.DebuggingRepository
import com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.EditionRepository
import com.thesoftmax.aiclicker.feature.overlay.config.smart.navigation.SmartConfigNavigatorImpl

import io.mockk.coVerify
import io.mockk.every
import io.mockk.mockk
import io.mockk.mockkStatic
import io.mockk.unmockkStatic
import io.mockk.verify

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.UnconfinedTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.setMain

import org.junit.After
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@OptIn(ExperimentalCoroutinesApi::class)
@RunWith(RobolectricTestRunner::class)
@Config(sdk = [Build.VERSION_CODES.Q])
class MainMenuModelTest {

    private val testDispatcher = UnconfinedTestDispatcher()

    private val paywallFinished = MutableSharedFlow<Unit>(extraBufferCapacity = 1)

    private val mockContext: Context = mockk()
    private val mockRevenueNavigator: RevenueNavigator = mockk(relaxed = true)
    private val mockRevenueRepository: IRevenueRepository = mockk(relaxed = true) {
        every { paywallFinished } returns this@MainMenuModelTest.paywallFinished
        every { tryAutoActivateAdFreeForPlayback() } returns false
    }
    private val mockSmartProcessingRepository: SmartProcessingRepository = mockk(relaxed = true) {
        every { scenarioId } returns MutableStateFlow(null)
        every { detectionState } returns flowOf(DetectionState.RECORDING)
        every { canStartDetection } returns flowOf(true)
    }
    private val mockEditionRepository: EditionRepository = mockk(relaxed = true) {
        every { isEditionSynchronized } returns flowOf(true)
    }
    private val mockDebuggingRepository: DebuggingRepository = mockk(relaxed = true) {
        every { isLiveDebugging } returns flowOf(false)
    }
    private val mockSmartConfigNavigator: SmartConfigNavigatorImpl = mockk {
        every { overMainMenuClosed } returns MutableSharedFlow()
    }

    private lateinit var viewModel: MainMenuModel

    @Before
    fun setUp() {
        Dispatchers.setMain(testDispatcher)
        mockkStatic(Context::getRevenueNavigator)
        every { any<Context>().getRevenueNavigator() } returns mockRevenueNavigator

        viewModel = MainMenuModel(
            mockSmartProcessingRepository,
            mockEditionRepository,
            mockRevenueRepository,
            mockk(relaxed = true),
            mockDebuggingRepository,
            mockk(relaxed = true),
            mockSmartConfigNavigator,
        )
    }

    @After
    fun tearDown() {
        unmockkStatic(Context::getRevenueNavigator)
        Dispatchers.resetMain()
    }

    @Test
    fun toggleDetection_showsPaywall_whenAdFreeNotActive() {
        viewModel.toggleDetection(mockContext)

        verify(exactly = 1) { mockRevenueNavigator.startPaywallActivity(mockContext) }
        coVerify(exactly = 0) { mockSmartProcessingRepository.startDetection(mockContext, false, false, null) }
    }

    @Test
    fun toggleDetection_startsDetection_whenPaywallFinishesWithAdFreeActive() {
        viewModel.toggleDetection(mockContext)
        every { mockRevenueRepository.tryAutoActivateAdFreeForPlayback() } returns true
        paywallFinished.tryEmit(Unit)

        coVerify(exactly = 1) { mockSmartProcessingRepository.startDetection(mockContext, false, false, null) }
    }

    @Test
    fun toggleDetection_doesNotStartDetection_whenPaywallFinishesWithoutAdFree() {
        viewModel.toggleDetection(mockContext)
        paywallFinished.tryEmit(Unit)

        coVerify(exactly = 0) { mockSmartProcessingRepository.startDetection(mockContext, false, false, null) }
    }

    @Test
    fun toggleDetection_startsDetectionWithoutPaywall_whenAdFreeOrProActive() {
        every { mockRevenueRepository.tryAutoActivateAdFreeForPlayback() } returns true

        viewModel.toggleDetection(mockContext)

        verify(exactly = 0) { mockRevenueNavigator.startPaywallActivity(any()) }
        coVerify(exactly = 1) { mockSmartProcessingRepository.startDetection(mockContext, false, false, null) }
    }
}
