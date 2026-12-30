package com.thesoftmax.aiclicker.feature.overlay.config.smart.ui.action.gesture.offset

import androidx.annotation.ColorInt
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.IntSize

import com.thesoftmax.aiclicker.core.domain.model.condition.ScreenCondition

/**
 * @param x the x offset as displayed in its field: the number, or the counter reference as `{name}`.
 * @param y the y offset as displayed in its field: the number, or the counter reference as `{name}`.
 * @param previewOffset the offset in px drawn over the preview, null if any of its coordinates is a counter.
 * @param reference what the offset is applied to, drawn behind the offset at its size on the screen.
 */
data class GestureOffsetUiState(
    val x: String,
    val y: String,
    val previewOffset: IntOffset?,
    val reference: GestureOffsetReference = GestureOffsetReference.Unknown,
)

/** The representation of what an offset is applied to, centered on the position the offset starts from. */
sealed interface GestureOffsetReference {

    /** Not on a specific condition, the first detected one is only known during the detection. */
    data object Unknown : GestureOffsetReference

    /** @param size the size of the image on the screen, in px. */
    data class Image(val condition: ScreenCondition.Image, val size: IntSize) : GestureOffsetReference

    /** The area of a color can be a single pixel, it is represented by an icon of its color. */
    data class Color(@field:ColorInt val color: Int) : GestureOffsetReference

    /**
     * The size of a detected text or number isn't known before its detection, only that it is in its detection area.
     *
     * @param text the text to detect, or a sample number.
     * @param maxSize the size of the detection area, in px.
     */
    data class Text(val text: String, val maxSize: IntSize) : GestureOffsetReference
}
