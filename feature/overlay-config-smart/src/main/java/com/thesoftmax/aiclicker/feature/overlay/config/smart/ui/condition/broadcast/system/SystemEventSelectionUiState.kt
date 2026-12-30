package com.thesoftmax.aiclicker.feature.overlay.config.smart.ui.condition.broadcast.system

import com.thesoftmax.aiclicker.core.common.intents.broadcasts.SystemBroadcast
import com.thesoftmax.aiclicker.core.common.intents.broadcasts.SystemBroadcastCategory

/**
 * State of the [SystemEventSelectionDialog].
 *
 * @param categories the categories the events can be filtered with.
 * @param selectedCategory the category displayed, null for all of them.
 * @param groups the events found, by category.
 * @param selectedEvent the event already selected, null if there is none.
 */
data class SystemEventSelectionUiState(
    val categories: List<SystemBroadcastCategory>,
    val selectedCategory: SystemBroadcastCategory?,
    val groups: List<SystemEventGroup>,
    val selectedEvent: SystemBroadcast?,
)

data class SystemEventGroup(
    val category: SystemBroadcastCategory,
    val events: List<SystemBroadcast>,
)
