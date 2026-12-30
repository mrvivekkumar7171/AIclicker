package com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.model.counter

import com.thesoftmax.aiclicker.core.domain.model.action.Action
import com.thesoftmax.aiclicker.core.domain.model.condition.Condition
import com.thesoftmax.aiclicker.core.domain.model.event.Event

sealed class CounterReference {

    abstract val event: Event

    data class ActionElement(
        override val event: Event,
        val action: Action,
    ): CounterReference()

    data class ConditionElement(
        override val event: Event,
        val condition: Condition,
    ): CounterReference()
}