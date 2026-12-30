package com.thesoftmax.aiclicker.feature.overlay.config.smart.ui.condition.color

import androidx.annotation.ColorInt

/** State of the [ColorConditionDialog]. */
data class ColorConditionUiState(
    val canBeSaved: Boolean,
    val name: String,
    val nameError: Boolean,
    @param:ColorInt val color: Int,
    val colorText: String,
    /** The values of the color channels, between 0 and 255. */
    val red: Int,
    val green: Int,
    val blue: Int,
    val shouldBeDetected: Boolean,
    val threshold: Int,
)

/** A channel of a RGB color, editable separately by the user. */
enum class ColorChannel { RED, GREEN, BLUE }
