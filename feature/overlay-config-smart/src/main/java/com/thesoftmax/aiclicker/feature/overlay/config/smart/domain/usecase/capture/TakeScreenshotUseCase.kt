package com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.usecase.capture

import android.graphics.Bitmap

import com.thesoftmax.aiclicker.core.base.di.Dispatcher
import com.thesoftmax.aiclicker.core.base.di.HiltCoroutineDispatchers.IO
import com.thesoftmax.aiclicker.core.base.di.HiltCoroutineDispatchers.Main
import com.thesoftmax.aiclicker.core.common.tutorial.domain.MonitoredViewsManager
import com.thesoftmax.aiclicker.core.common.tutorial.domain.model.monitoring.MonitoredViewType
import com.thesoftmax.aiclicker.core.display.recorder.DisplayRecorder

import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.delay
import kotlinx.coroutines.withContext

import javax.inject.Inject
import kotlin.time.Duration.Companion.milliseconds

/**
 * Takes a screenshot for the screen condition capture menus, once their menu is hidden.
 * A successful capture is reported to the tutorials as a click on the capture button.
 */
class TakeScreenshotUseCase @Inject constructor(
    @param:Dispatcher(Main) private val mainDispatcher: CoroutineDispatcher,
    @param:Dispatcher(IO) private val ioDispatcher: CoroutineDispatcher,
    private val displayRecorder: DisplayRecorder,
    private val monitoredViewsManager: MonitoredViewsManager,
) {

    /** @return the screenshot, or null if no frame is available. */
    suspend operator fun invoke(): Bitmap? {
        val screenshot = withContext(ioDispatcher) {
            // Ensures the menu is effectively hidden, and a new frame without it is available
            delay(MENU_HIDE_DELAY)
            displayRecorder.takeScreenshot()
        }

        if (screenshot != null) withContext(mainDispatcher) {
            monitoredViewsManager.notifyClick(MonitoredViewType.SCREEN_CONDITION_CAPTURE_MENU_BUTTON_CAPTURE)
        }

        return screenshot
    }
}

private val MENU_HIDE_DELAY = 200.milliseconds
