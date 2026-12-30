package com.thesoftmax.aiclicker.feature.overlay.config.smart.ui.copy.eventgroup

import androidx.annotation.StringRes

import com.thesoftmax.aiclicker.core.domain.model.event.EventGroup

/**
 * @param items the event groups available for copy, by sections. Without sections when there is a search.
 * @param canBeCopied true when at least one group is checked for copy.
 */
data class EventGroupCopyUiState(
    val items: List<EventGroupCopyItem>,
    val canBeCopied: Boolean,
)

/** Types of items in the event group copy list. */
sealed class EventGroupCopyItem {

    /**
     * Header item, delimiting sections.
     * @param title the title for the header.
     */
    data class Header(
        @field:StringRes val title: Int,
    ) : EventGroupCopyItem()

    data class GroupItem(
        val group: EventGroup,
        val haveError: Boolean,
        val checked: Boolean,
    ) : EventGroupCopyItem()
}
