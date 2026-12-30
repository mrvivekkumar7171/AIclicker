package com.thesoftmax.aiclicker.feature.overlay.config.smart.ui.action.click

import com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.model.position.GesturePositionUiState

/** State of the [ClickDialog]. */
data class ClickUiState(
    val canBeSaved: Boolean,
    val name: String,
    val nameError: Boolean,
    /** The press duration in milliseconds. Empty if there is none. */
    val pressDuration: String,
    val pressDurationError: Boolean,
    val position: GesturePositionUiState,
    /** False when the parent event has no screen condition to click on, forcing the click on a position. */
    val offsetDescription: String,
)
