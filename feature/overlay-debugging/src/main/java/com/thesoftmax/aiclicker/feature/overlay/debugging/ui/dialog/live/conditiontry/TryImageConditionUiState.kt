package com.thesoftmax.aiclicker.feature.overlay.debugging.ui.dialog.live.conditiontry

import com.thesoftmax.aiclicker.feature.overlay.debugging.ui.dialog.live.uistate.ScreenConditionResultUiState

/**
 * @param threshold the threshold selected by the user, between [MIN_THRESHOLD] and [MAX_THRESHOLD].
 * @param thresholdText the minimum confidence rate matching the [threshold], formatted for display.
 * @param result the last detection result of the tried condition, evaluated with the [threshold]. Null if there is
 *               none to display.
 * @param isOverlayVisible false when the result is hidden from the screen to let the touches reach the application
 *                         below.
 */
data class TryImageConditionUiState(
    val threshold: Int,
    val thresholdText: String,
    val result: ScreenConditionResultUiState? = null,
    val isOverlayVisible: Boolean = true,
)
