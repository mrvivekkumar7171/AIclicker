package com.thesoftmax.aiclicker.core.common.designsystem.components.text

import androidx.compose.runtime.Immutable


/** Description displayed below a title, see [TitleAndDescription]. */
@Immutable
sealed interface FieldDescription {

    data class Single(val text: String) : FieldDescription

    /**
     * One of several descriptions, displayed one at a time.
     * The height is the one of the tallest description, so the layout doesn't move when [selectedIndex] changes.
     */
    data class Stable(val texts: List<String>, val selectedIndex: Int) : FieldDescription
}
