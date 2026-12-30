package com.thesoftmax.aiclicker.feature.overlay.config.smart.ui.copy.event

import androidx.annotation.StringRes

import com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.model.event.UiEvent

/**
 * @param items the events available for copy, by sections. Without sections when there is a search.
 * @param canBeCopied true when at least one event is checked for copy.
 */
data class EventCopyUiState(
    val items: List<EventCopyItem>,
    val canBeCopied: Boolean,
)

/** Types of items in the event copy list. */
sealed class EventCopyItem {

    /**
     * Header item, delimiting sections.
     * @param title the title for the header.
     */
    data class Header(
        @field:StringRes val title: Int,
    ) : EventCopyItem()

    data class EventItem(
        val uiEvent: UiEvent,
        val checked: Boolean,
    ) : EventCopyItem()
}
