package com.thesoftmax.aiclicker.feature.overlay.config.smart.ui.condition.timer

import com.thesoftmax.aiclicker.core.common.designsystem.components.dropdown.TimeUnitDropdownItem

/** State of the [TimerReachedConditionDialog]. */
data class TimerReachedConditionUiState(
    val canBeSaved: Boolean,
    val name: String,
    val nameError: Boolean,
    /** The duration, in the selected [unit]. Empty if there is no valid duration. */
    val duration: String,
    val durationError: Boolean,
    val unit: TimeUnitDropdownItem,
    val restartWhenReached: Boolean,
)
