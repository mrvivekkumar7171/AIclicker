package com.thesoftmax.aiclicker.core.database.mapper

import com.thesoftmax.aiclicker.core.database.entity.EventEntity
import com.thesoftmax.aiclicker.core.database.entity.EventExecutionFlowType
import com.thesoftmax.aiclicker.core.database.entity.EventGroupEntity
import com.thesoftmax.aiclicker.core.domain.model.action.Action
import com.thesoftmax.aiclicker.core.domain.model.condition.Condition
import com.thesoftmax.aiclicker.core.domain.model.event.Event
import com.thesoftmax.aiclicker.core.domain.model.event.EventExecutionFlow
import com.thesoftmax.aiclicker.core.domain.model.event.EventGroup

internal object EventTestsData {

    const val EVENT_GROUP_SCENARIO_ID = ScenarioTestsData.SCENARIO_ID
    const val EVENT_GROUP_ID = 1337L
    const val EVENT_GROUP_NAME = "GroupName"
    const val EVENT_GROUP_ENABLED_ON_START = true

    const val EVENT_ID = 1667L
    const val EVENT_NAME = "EventName"
    const val EVENT_ENABLED_ON_START = true

    fun getNewEventGroupEntity(
        id: Long = EVENT_GROUP_ID,
        scenarioId: Long = EVENT_GROUP_SCENARIO_ID,
        name: String = EVENT_GROUP_NAME,
        enabledOnStart: Boolean = EVENT_GROUP_ENABLED_ON_START,
        priority: Int = 0,
    ) = EventGroupEntity(id, scenarioId, name, enabledOnStart, priority)

    fun getNewEventGroup(
        id: Long = EVENT_GROUP_ID,
        scenarioId: Long = EVENT_GROUP_SCENARIO_ID,
        name: String = EVENT_GROUP_NAME,
        enabledOnStart: Boolean = EVENT_GROUP_ENABLED_ON_START,
        priority: Int = 0,
        events: List<Event> = emptyList(),
    ) = EventGroup(id.asIdentifier(), scenarioId.asIdentifier(), name, enabledOnStart, priority, events)

    fun getNewEventEntity(
        id: Long = EVENT_ID,
        groupId: Long = EVENT_GROUP_ID,
        name: String = EVENT_NAME,
        enabledOnStart: Boolean = EVENT_ENABLED_ON_START,
        priority: Int = 0,
        executionFlow: EventExecutionFlowType = EventExecutionFlowType.BREAK_FRAME,
        cooldownMs: Long = 0,
    ) = EventEntity(id, groupId, name, priority, enabledOnStart, executionFlow, cooldownMs)

    fun getNewEvent(
        id: Long = EVENT_ID,
        groupId: Long = EVENT_GROUP_ID,
        name: String = EVENT_NAME,
        enabledOnStart: Boolean = EVENT_ENABLED_ON_START,
        actions: List<Action> = emptyList(),
        conditions: List<Condition> = emptyList(),
        priority: Int = 0,
        executionFlow: EventExecutionFlow = EventExecutionFlow.BREAK_FRAME,
        cooldownMs: Long = 0,
    ) = Event(id.asIdentifier(), groupId.asIdentifier(), name, enabledOnStart, actions, conditions,
        executionFlow, cooldownMs, priority)
}
