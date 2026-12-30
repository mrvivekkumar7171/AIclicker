package com.thesoftmax.aiclicker.feature.overlay.config.smart.data.events

import com.thesoftmax.aiclicker.core.domain.model.event.EventGroup
import com.thesoftmax.aiclicker.core.domain.model.scenario.Scenario
import com.thesoftmax.aiclicker.feature.overlay.config.smart.data.base.ListEditor

import kotlinx.coroutines.flow.StateFlow

/**
 * Editor for the event groups of the edited scenario.
 *
 * Only the group values are edited here: the groups are always kept with an empty [EventGroup.events] list, as their
 * events are edited in the [EventsEditor] and attached back to their group when the content is read.
 */
internal class EventGroupsEditor(
    parentItem: StateFlow<Scenario?>,
) : ListEditor<EventGroup, Scenario>(canBeEmpty = true, parentItem = parentItem) {

    override fun startItemEdition(item: EventGroup) {
        super.startItemEdition(item.withoutEvents())
    }

    fun startGroupsEdition(groups: List<EventGroup>) {
        startEdition(groups.map { group -> group.withoutEvents() })
    }

    fun updateEditedGroup(group: EventGroup) {
        updateEditedItem(group.withoutEvents())
    }

    fun updateGroupsOrder(groups: List<EventGroup>) {
        updateList(groups.map { group -> group.withoutEvents() })
    }

    private fun EventGroup.withoutEvents(): EventGroup =
        if (events.isEmpty()) this else copy(events = emptyList())
}
