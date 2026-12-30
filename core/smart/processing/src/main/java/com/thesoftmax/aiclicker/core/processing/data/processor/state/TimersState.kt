package com.thesoftmax.aiclicker.core.processing.data.processor.state

import com.thesoftmax.aiclicker.core.base.identifier.Identifier
import com.thesoftmax.aiclicker.core.domain.model.condition.TriggerCondition
import com.thesoftmax.aiclicker.core.domain.model.event.EventGroup

interface ITimersState {

    fun getTimerEndMs(conditionId: Identifier): Long?
    fun setTimerStartToNow(condition: TriggerCondition.OnTimerReached)

    fun setTimerToDisabled(conditionId: Identifier)
}

internal class TimersState(
    private val eventGroups: List<EventGroup>,
): ITimersState {

    private val idToTimerEnd: MutableMap<Identifier, Long> = mutableMapOf()

    fun onProcessingStarted() {
        val startTimeMs = System.currentTimeMillis()

        eventGroups.forEach { group ->
            if (!group.enabledOnStart) return@forEach

            group.events.forEach { event ->
                if (!event.enabledOnStart) return@forEach

                event.conditions.forEach { condition ->
                    if (condition is TriggerCondition.OnTimerReached) {
                        idToTimerEnd[condition.id] = condition.getEndTimeMs(startTimeMs)
                    }
                }
            }
        }
    }

    fun onProcessingStopped() {
        idToTimerEnd.clear()
    }

    override fun getTimerEndMs(conditionId: Identifier): Long? =
        idToTimerEnd[conditionId]

    override fun setTimerStartToNow(condition: TriggerCondition.OnTimerReached) {
        idToTimerEnd[condition.id] = condition.getEndTimeMs(System.currentTimeMillis())
    }

    override fun setTimerToDisabled(conditionId: Identifier) {
        idToTimerEnd.remove(conditionId)
    }

    private fun TriggerCondition.OnTimerReached.getEndTimeMs(startTimeMs: Long): Long =
        if (Long.MAX_VALUE - durationMs < startTimeMs) Long.MAX_VALUE
        else startTimeMs + durationMs
}