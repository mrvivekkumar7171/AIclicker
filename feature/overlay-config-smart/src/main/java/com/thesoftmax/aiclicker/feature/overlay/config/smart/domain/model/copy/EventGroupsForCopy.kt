package com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.model.copy

import com.thesoftmax.aiclicker.core.domain.model.event.EventGroup

/**
 * @param thisScenario the groups of the edited scenario, with their edited values.
 * @param otherScenario the groups of all other scenarios, as saved in the database.
 */
data class EventGroupsForCopy(
    val thisScenario: List<EventGroup>,
    val otherScenario: List<EventGroup>,
)
