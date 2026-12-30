package com.thesoftmax.aiclicker.core.ui.internal.moveto

/** State of the [MoveToDialog]. */
internal data class MoveToUiState(
    /** The position entered by the user, starting at 1. */
    val position: String,
    /** The last valid position, the number of items. */
    val maxPosition: Int,
    /** True if [position] is between 1 and [maxPosition]. */
    val isPositionValid: Boolean,
)
