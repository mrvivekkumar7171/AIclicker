package com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.usecase.capture

import android.graphics.Bitmap

import com.thesoftmax.aiclicker.core.base.di.Dispatcher
import com.thesoftmax.aiclicker.core.base.di.HiltCoroutineDispatchers.IO
import com.thesoftmax.aiclicker.core.display.recorder.DisplayRecorder

import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.delay
import kotlinx.coroutines.withContext

import javax.inject.Inject
import kotlin.time.Duration.Companion.milliseconds

/**
 * Takes a screenshot for the screen condition capture menus, once their menu is hidden.
 */
class TakeScreenshotUseCase @Inject constructor(
    @param:Dispatcher(IO) private val ioDispatcher: CoroutineDispatcher,
    private val displayRecorder: DisplayRecorder,
) {

    /** @return the screenshot, or null if no frame is available. */
    suspend operator fun invoke(): Bitmap? = withContext(ioDispatcher) {
        // Ensures the menu is effectively hidden, and a new frame without it is available
        delay(MENU_HIDE_DELAY)
        displayRecorder.takeScreenshot()
    }
}

private val MENU_HIDE_DELAY = 200.milliseconds
