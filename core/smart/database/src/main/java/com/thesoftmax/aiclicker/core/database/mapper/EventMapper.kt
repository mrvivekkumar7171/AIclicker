package com.thesoftmax.aiclicker.core.database.mapper

import com.thesoftmax.aiclicker.core.database.entity.CompleteEventEntity
import com.thesoftmax.aiclicker.core.database.entity.EventEntity
import com.thesoftmax.aiclicker.core.database.entity.EventExecutionFlowType
import com.thesoftmax.aiclicker.core.base.identifier.Identifier
import com.thesoftmax.aiclicker.core.base.interfaces.sortedByPriority
import com.thesoftmax.aiclicker.core.domain.model.event.Event
import com.thesoftmax.aiclicker.core.domain.model.event.EventExecutionFlow


/**
 * @param groupDbId the database identifier of the group containing this event. Default to the database identifier of
 * [Event.groupId], but must be provided if the group has not been inserted in the database yet.
 */
internal fun Event.toEntity(groupDbId: Long = groupId.databaseId): EventEntity =
    EventEntity(
        id = id.databaseId,
        groupId = groupDbId,
        name = name,
        priority = priority,
        executionFlow = executionFlow.toEntity(),
        enabledOnStart = enabledOnStart,
        detectionCooldownMs = cooldownMs,
    )

/** @return the complete event for this entity. */
internal fun CompleteEventEntity.toDomainEvent(cleanIds: Boolean = false): Event =
    Event(
        id = Identifier(id = event.id, asTemporary = cleanIds),
        groupId = Identifier(id = event.groupId, asTemporary = cleanIds),
        name= event.name,
        priority = event.priority,
        enabledOnStart = event.enabledOnStart,
        executionFlow = event.executionFlow.toDomain(),
        actions = actions.map { it.toDomain(cleanIds) }.sortedByPriority().toMutableList(),
        conditions = conditions.map { it.toDomain(cleanIds) }.sortedByPriority().toMutableList(),
        cooldownMs = event.detectionCooldownMs ?: 0L,
    )


private fun EventExecutionFlow.toEntity(): EventExecutionFlowType = EventExecutionFlowType.valueOf(name)

private fun EventExecutionFlowType.toDomain(): EventExecutionFlow = EventExecutionFlow.valueOf(name)
