package com.thesoftmax.aiclicker.core.common.designsystem.components.dropdown

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import androidx.compose.runtime.Immutable


/**
 * Item of a [DropdownField].
 *
 * @param helperText text displayed below the field while this item is selected.
 * @param icon displayed before the title, in the menu and in the field while this item is selected.
 */
@Immutable
open class DropdownItem(
    @param:StringRes val title: Int,
    @param:StringRes val helperText: Int? = null,
    @param:DrawableRes val icon: Int? = null,
)
