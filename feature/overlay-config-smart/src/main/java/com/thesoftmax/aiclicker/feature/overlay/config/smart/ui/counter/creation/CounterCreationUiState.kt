package com.thesoftmax.aiclicker.feature.overlay.config.smart.ui.counter.creation

/**
 * State of the [CounterCreationDialog].
 *
 * @param nameError true if the name is already used by another counter of the edited scenario.
 * @param startingValue the decimal number typed by the user, possibly incomplete ("", "-").
 */
data class CounterCreationUiState(
    val name: String,
    val nameError: Boolean,
    val startingValue: String,
    val canBeSaved: Boolean,
)
