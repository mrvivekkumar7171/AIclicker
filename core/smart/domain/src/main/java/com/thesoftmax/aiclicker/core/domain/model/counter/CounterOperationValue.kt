package com.thesoftmax.aiclicker.core.domain.model.counter

import com.thesoftmax.aiclicker.core.base.interfaces.Completable
import com.thesoftmax.aiclicker.core.domain.model.action.position.ConditionTarget

sealed class CounterOperationValue : Completable {

    data class Number(val value: Double): CounterOperationValue() {
        override fun isComplete(): Boolean = value >= 0
    }

    data class Counter(val counterName: String): CounterOperationValue() {
        override fun isComplete(): Boolean = counterName.isNotEmpty()
    }

    /**
     * A coordinate of a detected screen condition of the event.
     *
     * @param target the condition providing the coordinate, null if the user haven't selected it yet.
     * @param positionType the coordinate of the condition to use.
     */
    data class Condition(
        val target: ConditionTarget?,
        val positionType: PositionType,
    ): CounterOperationValue() {

        override fun isComplete(): Boolean = target != null

        enum class PositionType {
            CONDITION_BOTTOM,
            CONDITION_CENTER_X,
            CONDITION_CENTER_Y,
            CONDITION_LEFT,
            CONDITION_RIGHT,
            CONDITION_TOP,
        }
    }
}