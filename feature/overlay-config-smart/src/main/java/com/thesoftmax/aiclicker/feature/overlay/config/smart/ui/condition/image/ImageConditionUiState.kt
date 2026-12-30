package com.thesoftmax.aiclicker.feature.overlay.config.smart.ui.condition.image

import android.graphics.Rect

import com.thesoftmax.aiclicker.core.domain.model.DetectionType
import com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.model.condition.ScreenConditionVisualization

/** State of the [ImageConditionDialog]. */
data class ImageConditionUiState(
    val canBeSaved: Boolean,
    val name: String,
    val nameError: Boolean,
    /** The bitmap is loaded by the UI, it is too large to be kept in the state. */
    val image: ScreenConditionVisualization.Image,
    val shouldBeDetected: Boolean,
    @param:DetectionType val detectionType: Int,
    /** The area the image is detected in, in screen coordinates. Only used by the IN_AREA detection type. */
    val detectionArea: Rect,
    val threshold: Int,
)
