package com.thesoftmax.aiclicker.feature.overlay.config.smart.ui.action.brief

import com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.model.action.ActionBriefVisualization
import com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.model.action.ActionUiItem

/** State of the [SmartActionsBriefMenu]. */
data class SmartActionsBriefUiState(
    val actions: List<ActionUiItem>,
    /** The index of the action displayed in the brief. 0 when there is no actions. */
    val focusedIndex: Int,
    /**
     * What the screen displays: the focused action, or the gesture being recorded and then the recorded one, until its
     * action is focused. Null when there is nothing to display.
     */
    val visualization: ActionBriefVisualization?,
    val mode: SmartActionsBriefMode,
    /** False while a tutorial is running: the brief panel must stay displayed for its instructions. */
    val isAutoHideEnabled: Boolean,
    /** True when there are actions to copy, proposed with the creation of a new action. */
    val isCopyAvailable: Boolean,
)

enum class SmartActionsBriefMode {
    IDLE,
    GESTURE_CAPTURE,
    /** An action is executed: the screen must be left to it. */
    ACTION_TESTING,
}
