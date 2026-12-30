package com.thesoftmax.aiclicker.feature.overlay.config.dumb.ui.brief

import android.graphics.PointF

import com.thesoftmax.aiclicker.core.ui.model.GestureDescription
import com.thesoftmax.aiclicker.feature.overlay.config.dumb.ui.actions.copy.DumbActionDetails

internal data class DumbScenarioBriefUiState(
    val actions: List<DumbActionDetails>,
    /** The index of the action displayed in the brief. 0 when there is no actions. */
    val focusedIndex: Int,
    /**
     * What the screen displays: the focused action, or the gesture being recorded and then the recorded one, until its
     * action is focused. Null when there is nothing to display.
     */
    val visualization: DumbActionBriefVisualization?,
    val mode: DumbScenarioBriefMode,
    /** True if there is actions to copy, in this scenario or in the others. */
    val isCopyAvailable: Boolean,
)

internal enum class DumbScenarioBriefMode {
    IDLE,
    GESTURE_CAPTURE,
    /** An action is executed: the screen must be left to it. */
    ACTION_TESTING,
}

/** What a dumb action does on the screen. All positions are in screen coordinates. */
internal sealed interface DumbActionBriefVisualization {
    data class Click(val position: PointF, val pressDurationMs: Long) : DumbActionBriefVisualization
    data class Gesture(val description: GestureDescription) : DumbActionBriefVisualization
    data class Pause(val durationMs: Long) : DumbActionBriefVisualization
}
