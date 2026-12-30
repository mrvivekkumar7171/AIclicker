package com.thesoftmax.aiclicker.feature.overlay.config.dumb.ui.actions.copy

import androidx.annotation.StringRes

/** @param items the actions available for copy, by sections. Without sections when there is a search. */
internal data class DumbActionCopyUiState(
    val items: List<DumbActionCopyItem>,
)

/** Types of items in the action copy list. */
internal sealed class DumbActionCopyItem {

    /**
     * Header item, delimiting sections.
     * @param title the title for the header.
     */
    data class HeaderItem(@field:StringRes val title: Int) : DumbActionCopyItem()

    /**
     * Action item.
     * @param dumbActionDetails the details for the action.
     */
    data class DumbActionItem(
        val dumbActionDetails: DumbActionDetails,
    ) : DumbActionCopyItem()
}
