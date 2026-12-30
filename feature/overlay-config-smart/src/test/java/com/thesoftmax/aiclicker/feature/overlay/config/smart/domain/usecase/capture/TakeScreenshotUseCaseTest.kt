package com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.usecase.capture

import android.graphics.Bitmap

import com.thesoftmax.aiclicker.core.common.tutorial.domain.MonitoredViewsManager
import com.thesoftmax.aiclicker.core.common.tutorial.domain.model.monitoring.MonitoredViewType
import com.thesoftmax.aiclicker.core.display.recorder.DisplayRecorder

import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.mockk
import io.mockk.verify

import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.async
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.TestScope
import kotlinx.coroutines.test.advanceTimeBy
import kotlinx.coroutines.test.runCurrent
import kotlinx.coroutines.test.runTest

import org.junit.Assert.assertNull
import org.junit.Assert.assertSame
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class TakeScreenshotUseCaseTest {

    private val mockDisplayRecorder: DisplayRecorder = mockk()
    private val mockMonitoredViewsManager: MonitoredViewsManager = mockk(relaxed = true)

    @Test
    fun `screenshot is returned`() = runTest {
        val screenshot = mockk<Bitmap>()
        coEvery { mockDisplayRecorder.takeScreenshot() } returns screenshot

        assertSame(screenshot, useCase()())
    }

    @Test
    fun `screenshot is taken once the menu is hidden`() = runTest {
        coEvery { mockDisplayRecorder.takeScreenshot() } returns mockk()
        val useCase = useCase()

        val result = async { useCase() }
        advanceTimeBy(199)
        runCurrent()
        coVerify(exactly = 0) { mockDisplayRecorder.takeScreenshot() }

        advanceTimeBy(1)
        runCurrent()
        coVerify(exactly = 1) { mockDisplayRecorder.takeScreenshot() }
        result.await()
    }

    @Test
    fun `successful screenshot is reported to the tutorials`() = runTest {
        coEvery { mockDisplayRecorder.takeScreenshot() } returns mockk()

        useCase()()

        verify { mockMonitoredViewsManager.notifyClick(MonitoredViewType.SCREEN_CONDITION_CAPTURE_MENU_BUTTON_CAPTURE) }
    }

    @Test
    fun `failed screenshot returns null, and is not reported to the tutorials`() = runTest {
        coEvery { mockDisplayRecorder.takeScreenshot() } returns null

        assertNull(useCase()())
        verify(exactly = 0) { mockMonitoredViewsManager.notifyClick(any()) }
    }

    private fun TestScope.useCase(): TakeScreenshotUseCase {
        val dispatcher = StandardTestDispatcher(testScheduler)
        return TakeScreenshotUseCase(dispatcher, dispatcher, mockDisplayRecorder, mockMonitoredViewsManager)
    }
}
