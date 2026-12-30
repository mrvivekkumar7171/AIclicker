package com.thesoftmax.aiclicker.feature.launcher.ui.scenarios.rename

/** State of the [ScenarioRenameScreen]. */
data class ScenarioRenameUiState(
    val name: String,
    val nameError: Boolean,
    val canBeSaved: Boolean,
    /** True once the renaming is completed, the dialog should then be closed. */
    val isRenamed: Boolean,
)
