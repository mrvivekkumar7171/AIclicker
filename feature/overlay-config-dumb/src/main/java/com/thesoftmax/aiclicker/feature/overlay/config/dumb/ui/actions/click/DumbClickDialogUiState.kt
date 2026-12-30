package com.thesoftmax.aiclicker.feature.overlay.config.dumb.ui.actions.click

import com.thesoftmax.aiclicker.feature.overlay.config.dumb.ui.common.InfiniteValueUiState

/** State of the [DumbClickDialog]. */
internal data class DumbClickDialogUiState(
    val canBeSaved: Boolean,
    val name: String,
    val nameError: Boolean,
    /** The press duration, in milliseconds. */
    val pressDuration: String,
    val pressDurationError: Boolean,
    val repeatCount: InfiniteValueUiState,
    /** The delay between two repetitions, in milliseconds. */
    val repeatDelay: String,
    val repeatDelayError: Boolean,
    val positionX: String,
    val positionY: String,
)
