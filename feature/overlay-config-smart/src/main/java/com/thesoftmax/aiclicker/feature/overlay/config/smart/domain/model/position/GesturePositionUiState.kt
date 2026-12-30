package com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.model.position

import com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.model.condition.ScreenConditionUiItem

/** The position of a click or of a gesture motion, in the Compose UI. */
sealed interface GesturePositionUiState {

    /** @param x the x coordinate as displayed: a number, or a counter reference as `{name}`. */
    data class Coordinates(
        val x: String,
        val y: String,
    ) : GesturePositionUiState

    /**
     * @param condition the condition to click on. Null when it is the first detected one, or when the selected condition
     * doesn't exist anymore or can't be clicked on.
     * @param isFirstDetected true when the position is the one of the first condition detected, whichever it is.
     */
    data class OnCondition(
        val condition: ScreenConditionUiItem?,
        val isFirstDetected: Boolean,
        val inError: Boolean,
    ) : GesturePositionUiState
}
