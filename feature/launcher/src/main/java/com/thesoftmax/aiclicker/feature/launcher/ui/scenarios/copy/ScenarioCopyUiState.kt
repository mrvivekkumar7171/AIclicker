package com.thesoftmax.aiclicker.feature.launcher.ui.scenarios.copy

/** State of the [ScenarioCopyScreen]. */
data class ScenarioCopyUiState(
    val name: String,
    val nameError: Boolean,
    val canBeSaved: Boolean,
    /** True once the copy is completed, the dialog should then be closed. */
    val isCopied: Boolean,
)
