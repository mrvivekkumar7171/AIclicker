package com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.model.condition

import androidx.annotation.ColorInt
import androidx.annotation.DrawableRes

import com.thesoftmax.aiclicker.core.base.identifier.Identifier
import com.thesoftmax.aiclicker.core.domain.model.condition.ScreenCondition

/** A screen condition, displayed as a card with a preview of what is detected. */
data class ScreenConditionUiItem(
    val id: Identifier,
    val name: String,
    @param:DrawableRes val shouldBeDetectedIcon: Int,
    /** Null when the detection type can't be configured for this condition. */
    @param:DrawableRes val detectionTypeIcon: Int?,
    val thresholdText: String,
    val visualization: ScreenConditionVisualization,
    val isInError: Boolean,
)

/** What a screen condition is looking for on the screen. */
sealed interface ScreenConditionVisualization {
    data class Color(@param:ColorInt val color: Int) : ScreenConditionVisualization
    /** The bitmap is loaded by the UI, it is too large to be kept in the state. */
    data class Image(val condition: ScreenCondition.Image) : ScreenConditionVisualization
    data class Text(val text: String) : ScreenConditionVisualization
}
