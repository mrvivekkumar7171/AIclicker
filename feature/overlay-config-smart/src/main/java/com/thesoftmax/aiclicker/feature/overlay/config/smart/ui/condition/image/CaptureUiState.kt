package com.thesoftmax.aiclicker.feature.overlay.config.smart.ui.condition.image

import android.graphics.Bitmap

import com.thesoftmax.aiclicker.core.domain.model.condition.ScreenCondition

/** The steps of the creation of an image condition from a capture of the screen. */
sealed interface CaptureUiState {

    /**
     * The user is selecting the screen to capture.
     *
     * @param isCaptureFailed true if the last capture failed, until the failure is shown to the user.
     */
    data class ScreenSelection(val isCaptureFailed: Boolean = false) : CaptureUiState

    /** The menu is hidden while the screen is captured. */
    data object Capturing : CaptureUiState

    /**
     * The user is selecting the part of the [screenshot] to use as image condition.
     *
     * Saving is not a state of its own: the area selection must stay in the same place of the composition to keep the
     * zoom and selection of the user while the condition is created.
     *
     * @param isSaving true while the image condition is created from the selected part of the [screenshot].
     */
    data class AreaSelection(val screenshot: Bitmap, val isSaving: Boolean = false) : CaptureUiState

    /** The image condition is created, the menu must be closed. */
    data class Created(val condition: ScreenCondition.Image) : CaptureUiState
}
