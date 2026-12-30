package com.thesoftmax.aiclicker.feature.overlay.config.smart.ui.condition.brief

import android.graphics.Point
import android.graphics.Rect

import androidx.annotation.ColorInt
import androidx.annotation.DrawableRes
import androidx.annotation.StringRes

import com.thesoftmax.aiclicker.core.base.identifier.Identifier
import com.thesoftmax.aiclicker.core.domain.model.condition.ScreenCondition
import com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.model.condition.ConditionExpressionUiState

/** State of the [ScreenConditionsBriefMenu]. */
data class ScreenConditionsBriefUiState(
    val conditions: List<ScreenConditionBriefItem>,
    /** The index of the condition displayed in the brief. 0 when there is no conditions. */
    val focusedIndex: Int,
    /** The focused condition on the screen. Null when there is no conditions. */
    val visualization: ScreenConditionBriefVisualization?,
    /** False while a tutorial is running: the brief panel must stay displayed for its instructions. */
    val isAutoHideEnabled: Boolean,
    /** The expression combining the conditions. Null when there is no conditions. */
    val expression: ConditionExpressionUiState? = null,
)

/** A condition of the edited event, displayed as a card in the brief panel. */
data class ScreenConditionBriefItem(
    val id: Identifier,
    val name: String,
    val icon: ScreenConditionBriefIcon,
    val details: ScreenConditionBriefDetails,
    val isInError: Boolean,
)

/** The details of a condition, displayed below its name in the brief panel. */
sealed interface ScreenConditionBriefDetails {

    data class Screen(
        @param:DrawableRes val shouldBeDetectedIcon: Int,
        @param:StringRes val shouldBeDetectedText: Int,
        val threshold: Int,
    ) : ScreenConditionBriefDetails

    /** @param description what triggers the condition, as in the trigger conditions list. */
    data class Trigger(val description: String) : ScreenConditionBriefDetails
}

/** The icon of a screen condition in the brief panel. */
sealed interface ScreenConditionBriefIcon {
    /** The color detected by a color condition. */
    data class Color(@param:ColorInt val color: Int) : ScreenConditionBriefIcon
    data class Drawable(@param:DrawableRes val icon: Int) : ScreenConditionBriefIcon
}

/** Where a condition is looking on the screen. All positions are in screen coordinates. */
sealed interface ScreenConditionBriefVisualization {

    /** @param position the pixel checked by the condition. */
    data class Color(val position: Point) : ScreenConditionBriefVisualization

    /**
     * The bitmap is loaded by the UI, it is too large to be kept in the state.
     *
     * @param imageArea where the image is displayed.
     * @param detectionArea where the image is detected. Null when detected on the whole screen.
     */
    data class Image(
        val condition: ScreenCondition.Image,
        val imageArea: Rect,
        val detectionArea: Rect?,
    ) : ScreenConditionBriefVisualization

    data class Text(
        val text: String,
        val detectionArea: Rect,
    ) : ScreenConditionBriefVisualization

    /** A trigger condition is not on the screen: its type [icon] is displayed in the center of the screen. */
    data class Trigger(@param:DrawableRes val icon: Int) : ScreenConditionBriefVisualization
}
