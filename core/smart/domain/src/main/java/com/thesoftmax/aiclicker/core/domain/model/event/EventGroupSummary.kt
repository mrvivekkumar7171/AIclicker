package com.thesoftmax.aiclicker.core.domain.model.event

import com.thesoftmax.aiclicker.core.base.identifier.Identifier
import com.thesoftmax.aiclicker.core.base.interfaces.Identifiable

/**
 * Light description of an [EventGroup], without its events.
 *
 * @param id the unique identifier of the group.
 * @param name the name of the group.
 * @param eventCount the number of events in the group.
 */
data class EventGroupSummary(
    override val id: Identifier,
    val name: String,
    val eventCount: Int,
): Identifiable
