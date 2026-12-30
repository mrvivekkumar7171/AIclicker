package com.thesoftmax.aiclicker.core.database.mapper

import com.thesoftmax.aiclicker.core.base.identifier.Identifier
import com.thesoftmax.aiclicker.core.database.entity.CompleteEventGroupEntity
import com.thesoftmax.aiclicker.core.database.entity.EventGroupEntity
import com.thesoftmax.aiclicker.core.domain.model.event.EventGroup

/**
 * @param scenarioDbId the database identifier of the scenario containing this group. Default to the database
 * identifier of [EventGroup.scenarioId], but must be provided if the scenario has just been inserted.
 */
internal fun EventGroup.toEntity(scenarioDbId: Long = scenarioId.databaseId): EventGroupEntity =
    EventGroupEntity(
        id = id.databaseId,
        scenarioId = scenarioDbId,
        name = name,
        enabledOnStart = enabledOnStart,
        priority = priority,
    )

/** @return the event group for this entity, with its events ordered by priority. */
internal fun CompleteEventGroupEntity.toDomain(cleanIds: Boolean = false): EventGroup =
    EventGroup(
        id = Identifier(id = group.id, asTemporary = cleanIds),
        scenarioId = Identifier(id = group.scenarioId, asTemporary = cleanIds),
        name = group.name,
        enabledOnStart = group.enabledOnStart,
        priority = group.priority,
        events = events
            .map { completeEvent -> completeEvent.toDomainEvent(cleanIds) }
            .sortedBy { event -> event.priority },
    )
