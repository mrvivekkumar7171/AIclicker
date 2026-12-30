package com.thesoftmax.aiclicker.core.database.mapper

import com.thesoftmax.aiclicker.core.base.identifier.Identifier
import com.thesoftmax.aiclicker.core.database.entity.EventToggleEntity
import com.thesoftmax.aiclicker.core.domain.model.action.ToggleEvent
import com.thesoftmax.aiclicker.core.domain.model.action.toggleevent.EventToggle
import com.thesoftmax.aiclicker.core.domain.model.action.toggleevent.ToggleTarget

internal fun EventToggle.toEntity(): EventToggleEntity {
    val targetDbId = toggleTargetId!!.databaseId
    return EventToggleEntity(
        id = id.databaseId,
        actionId = actionId.databaseId,
        toggleEventId = targetDbId.takeIf { toggleTarget == ToggleTarget.EVENT },
        toggleEventGroupId = targetDbId.takeIf { toggleTarget == ToggleTarget.EVENT_GROUP },
        type = toggleType.toEntity(),
    )
}

internal fun EventToggleEntity.toDomain(cleanIds: Boolean = false): EventToggle {
    val (target, targetDbId) = when {
        toggleEventId != null && toggleEventGroupId == null -> ToggleTarget.EVENT to toggleEventId
        toggleEventGroupId != null && toggleEventId == null -> ToggleTarget.EVENT_GROUP to toggleEventGroupId
        else -> throw IllegalStateException("Event toggle $id must target either an event or an event group: $this")
    }

    return EventToggle(
        id = Identifier(id, cleanIds),
        actionId = Identifier(actionId, cleanIds),
        toggleTarget = target,
        toggleTargetId = Identifier(targetDbId!!, cleanIds),
        toggleType = ToggleEvent.ToggleType.valueOf(type.name),
    )
}
