package com.thesoftmax.aiclicker.core.processing.data.scaling

import android.graphics.Rect
import com.thesoftmax.aiclicker.core.domain.model.condition.ScreenCondition

internal sealed class ScreenConditionScalingInfo {
    abstract val screenCondition: ScreenCondition
    abstract val detectionArea: Rect

    data class Color(
        override val screenCondition: ScreenCondition.Color,
        override val detectionArea: Rect,
    ) : ScreenConditionScalingInfo()

    data class Image(
        override val screenCondition: ScreenCondition.Image,
        override val detectionArea: Rect,
        val imageArea: Rect,
    ) : ScreenConditionScalingInfo()

    data class Text(
        override val screenCondition: ScreenCondition.Text,
        override val detectionArea: Rect,
    ) : ScreenConditionScalingInfo()

    data class Number(
        override val screenCondition: ScreenCondition.Number,
        override val detectionArea: Rect,
    ) : ScreenConditionScalingInfo()
}