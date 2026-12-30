package com.thesoftmax.aiclicker.feature.overlay.debugging.ui.dialog.live.eventtry

import com.thesoftmax.aiclicker.feature.overlay.debugging.ui.dialog.live.uistate.EventResultUiState

/**
 * @param result the last processing result of the tried event, null if there is none to display.
 * @param isOverlayVisible false when the results are hidden from the screen to let the touches reach the application
 *                         below.
 */
data class TryEventUiState(
    val result: EventResultUiState? = null,
    val isOverlayVisible: Boolean = true,
)
