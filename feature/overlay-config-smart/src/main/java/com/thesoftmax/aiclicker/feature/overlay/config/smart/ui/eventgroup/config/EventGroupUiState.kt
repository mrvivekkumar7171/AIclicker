package com.thesoftmax.aiclicker.feature.overlay.config.smart.ui.eventgroup.config

/** State of the [EventGroupDialog]. */
data class EventGroupUiState(
    val canBeSaved: Boolean,
    val name: String,
    val nameError: Boolean,
    val enabledOnStart: Boolean,
)
