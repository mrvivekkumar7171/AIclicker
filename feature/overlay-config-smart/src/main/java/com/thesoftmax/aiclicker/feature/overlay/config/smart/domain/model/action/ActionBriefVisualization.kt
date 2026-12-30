package com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.model.action

import android.graphics.PointF
import androidx.annotation.DrawableRes
import com.thesoftmax.aiclicker.core.ui.model.GestureDescription
import com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.model.condition.ScreenConditionVisualization

/** What an action does on the screen. All positions are in screen coordinates. */
sealed interface ActionBriefVisualization {

    /**
     * @param position where the click is made. Null when clicking on a condition, or on a position read from a counter.
     * @param condition the condition clicked on, if any. Displayed at the center of the screen, with the click.
     */
    data class Click(
        val position: PointF?,
        val pressDurationMs: Long,
        val condition: ScreenConditionVisualization? = null,
    ) : ActionBriefVisualization

    data class Gesture(val description: GestureDescription) : ActionBriefVisualization

    data class Pause(val durationMs: Long) : ActionBriefVisualization

    /** For the actions without any visual effect on the screen. */
    data class Icon(@param:DrawableRes val icon: Int) : ActionBriefVisualization
}