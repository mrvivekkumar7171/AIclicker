package com.thesoftmax.aiclicker.feature.overlay.config.smart.ui.action.system

/** State of the [SystemActionDialog]. */
data class SystemActionUiState(
    val canBeSaved: Boolean,
    val name: String,
    val nameError: Boolean,
    val type: SystemActionTypeItem,
)
