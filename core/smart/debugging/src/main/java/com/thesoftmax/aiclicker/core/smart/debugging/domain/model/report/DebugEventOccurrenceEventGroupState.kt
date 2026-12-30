package com.thesoftmax.aiclicker.core.smart.debugging.domain.model.report

/**
 * The state of an event group, and of its events, after an event occurrence.
 * The events are processed only if their group is enabled, whatever their own state.
 *
 * @param groupId the unique identifier of the group.
 * @param groupName the name of the group.
 * @param currentValue the group state after the execution of the event occurrence.
 * @param previousValue the group state before the execution of the event occurrence. Null if the value was not changed
 * by this event occurrence.
 * @param events the state of the events of this group, ordered by priority.
 */
data class DebugEventOccurrenceEventGroupState(
    val groupId: Long,
    val groupName: String,
    val currentValue: Boolean,
    val previousValue: Boolean? = null,
    val events: List<DebugEventOccurrenceEventState>,
)
