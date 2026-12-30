package com.thesoftmax.aiclicker.core.domain.model.scenario

import com.thesoftmax.aiclicker.core.domain.model.counter.Counter
import com.thesoftmax.aiclicker.core.domain.model.event.Event
import com.thesoftmax.aiclicker.core.domain.model.event.EventGroup

/**
 * A scenario with all of its content.
 *
 * @param scenario the scenario.
 * @param eventGroups all event groups of the scenario, with their events, conditions and actions.
 * @param counters all counters of the scenario.
 */
data class ScenarioContent(
    val scenario: Scenario,
    val eventGroups: List<EventGroup>,
    val counters: List<Counter>,
) {

    /** All events of the scenario, from all groups. */
    val events: List<Event>
        get() = eventGroups.flatMap { group -> group.events }
}
