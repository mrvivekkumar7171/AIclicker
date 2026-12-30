package com.thesoftmax.aiclicker.feature.overlay.config.smart.ui.action.settext

/** State of the [SetTextDialog]. */
data class SetTextUiState(
    val canBeSaved: Boolean,
    val name: String,
    val nameError: Boolean,
    val textToWrite: String,
    val validateInput: Boolean,
)
