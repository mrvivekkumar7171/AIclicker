package com.thesoftmax.aiclicker.feature.overlay.config.smart.ui.condition.color.capture

import android.graphics.Bitmap
import android.graphics.Point
import androidx.annotation.ColorInt

/** The steps of the selection of a color on a capture of the screen. */
sealed interface ColorCaptureUiState {

    /**
     * The user is selecting the screen to capture.
     *
     * @param isCaptureFailed true if the last capture failed, until the failure is shown to the user.
     */
    data class ScreenSelection(val isCaptureFailed: Boolean = false) : ColorCaptureUiState

    /** The menu is hidden while the screen is captured. */
    data object Capturing : ColorCaptureUiState

    /**
     * The user is selecting a pixel of the [screenshot].
     *
     * @param selectedPixel the selected pixel, in screenshot pixels.
     * @param selectedColor the color of the [selectedPixel].
     * @param selectedColorText the [selectedColor] as displayed to the user.
     */
    data class PixelSelection(
        val screenshot: Bitmap,
        val selectedPixel: Point,
        @param:ColorInt val selectedColor: Int,
        val selectedColorText: String,
    ) : ColorCaptureUiState
}
