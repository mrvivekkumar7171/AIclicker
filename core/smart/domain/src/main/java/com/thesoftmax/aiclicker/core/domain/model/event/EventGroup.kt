package com.thesoftmax.aiclicker.core.domain.model.event

import com.thesoftmax.aiclicker.core.base.identifier.Identifier
import com.thesoftmax.aiclicker.core.base.interfaces.Completable
import com.thesoftmax.aiclicker.core.base.interfaces.Identifiable
import com.thesoftmax.aiclicker.core.base.interfaces.Prioritizable
import com.thesoftmax.aiclicker.core.base.interfaces.areComplete

/**
 * A group of events in a scenario.
 *
 * @param id the unique identifier of the group.
 * @param scenarioId the identifier of the scenario containing this group.
 * @param name the name of the group.
 * @param enabledOnStart tells if the events of this group should be evaluated with the scenario, or if the group
 * should be enabled by an action.
 * @param priority the evaluation order of this group in the scenario.
 * @param events the events of this group, ordered by priority.
 */
data class EventGroup(
    override val id: Identifier,
    val scenarioId: Identifier,
    val name: String,
    val enabledOnStart: Boolean,
    override var priority: Int,
    val events: List<Event>,
): Identifiable, Completable, Prioritizable {

    override fun isComplete(): Boolean =
        name.isNotEmpty() && events.areComplete()
}
