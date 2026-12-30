package com.thesoftmax.aiclicker.feature.overlay.config.smart.ui.condition.text

/** State of the [TextConditionDialog]. */
data class TextConditionUiState(
    val canBeSaved: Boolean,
    val name: String,
    val nameError: Boolean,
    val textToDetect: String,
    /** The display name of the alphabet used to recognize the text. */
    val alphabetDescription: String,
    val shouldBeDetected: Boolean,
    val detectionAreaDescription: String,
    val detectionAreaError: Boolean,
    val threshold: Int,
)
