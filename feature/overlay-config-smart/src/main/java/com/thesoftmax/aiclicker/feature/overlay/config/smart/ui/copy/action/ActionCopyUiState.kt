package com.thesoftmax.aiclicker.feature.overlay.config.smart.ui.copy.action

import androidx.annotation.StringRes

import com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.model.action.ActionUiItem

/**
 * @param items the actions available for copy, by sections. Without sections when there is a search.
 * @param canBeCopied true when at least one action is checked for copy.
 */
data class ActionCopyUiState(
    val items: List<ActionCopyItem>,
    val canBeCopied: Boolean,
)

/** Types of items in the action copy list. */
sealed class ActionCopyItem {

    /**
     * Header item, delimiting sections.
     * @param title the title for the header.
     */
    data class HeaderItem(@field:StringRes val title: Int) : ActionCopyItem()

    /**
     * Action item.
     * @param uiAction the details for the action.
     * @param checked true if the action is checked for copy.
     */
    data class ActionItem(
        val uiAction: ActionUiItem,
        val checked: Boolean,
    ) : ActionCopyItem()
}
