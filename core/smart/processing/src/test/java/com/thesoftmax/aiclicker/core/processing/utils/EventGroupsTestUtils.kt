package com.thesoftmax.aiclicker.core.processing.utils

import com.thesoftmax.aiclicker.core.base.identifier.Identifier
import com.thesoftmax.aiclicker.core.domain.model.event.Event
import com.thesoftmax.aiclicker.core.domain.model.event.EventGroup

private val TEST_SCENARIO_ID = Identifier(databaseId = 1L)

/**
 * Wraps the events into groups, one per distinct [Event.groupId], keeping the events order. Groups are enabled unless
 * listed in [disabledGroupIds]: EventsState requires an event's group to be enabled for the event to be enabled.
 */
internal fun List<Event>.toTestEventGroups(disabledGroupIds: Set<Identifier> = emptySet()): List<EventGroup> =
    groupBy { event -> event.groupId }
        .entries
        .mapIndexed { index, (groupId, events) ->
            EventGroup(
                id = groupId,
                scenarioId = TEST_SCENARIO_ID,
                name = "Group ${groupId.databaseId}",
                enabledOnStart = groupId !in disabledGroupIds,
                priority = index,
                events = events,
            )
        }
