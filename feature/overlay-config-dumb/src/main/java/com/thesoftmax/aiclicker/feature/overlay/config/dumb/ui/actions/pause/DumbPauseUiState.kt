package com.thesoftmax.aiclicker.feature.overlay.config.dumb.ui.actions.pause

import com.thesoftmax.aiclicker.core.common.designsystem.components.dropdown.TimeUnitDropdownItem

/** State of the [DumbPauseDialog]. */
internal data class DumbPauseUiState(
    val canBeSaved: Boolean,
    val name: String,
    val nameError: Boolean,
    /** The duration, in the selected [unit]. Empty if there is no valid duration. */
    val duration: String,
    val durationError: Boolean,
    val unit: TimeUnitDropdownItem,
)
