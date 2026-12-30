package com.thesoftmax.aiclicker.feature.overlay.config.smart.utils

import com.thesoftmax.aiclicker.core.base.identifier.Identifier
import com.thesoftmax.aiclicker.core.domain.model.action.Action
import com.thesoftmax.aiclicker.core.domain.model.condition.Condition
import com.thesoftmax.aiclicker.core.domain.model.event.Event
import com.thesoftmax.aiclicker.core.domain.model.event.EventExecutionFlow

internal val TEST_GROUP_ID = Identifier(databaseId = 1_000L)

internal fun testEvent(
    id: Identifier,
    groupId: Identifier = TEST_GROUP_ID,
    name: String = "event",
    actions: List<Action> = emptyList(),
    conditions: List<Condition> = emptyList(),
    enabledOnStart: Boolean = true,
    executionFlow: EventExecutionFlow = EventExecutionFlow.BREAK_FRAME,
    cooldownMs: Long = 0L,
    priority: Int = 0,
): Event = Event(
    id = id,
    groupId = groupId,
    name = name,
    enabledOnStart = enabledOnStart,
    actions = actions,
    conditions = conditions,
    executionFlow = executionFlow,
    cooldownMs = cooldownMs,
    priority = priority,
)
