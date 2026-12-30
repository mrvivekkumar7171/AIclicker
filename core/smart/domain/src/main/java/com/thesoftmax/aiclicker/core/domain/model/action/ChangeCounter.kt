package com.thesoftmax.aiclicker.core.domain.model.action

import com.thesoftmax.aiclicker.core.base.identifier.Identifier
import com.thesoftmax.aiclicker.core.domain.model.action.position.ConditionTarget
import com.thesoftmax.aiclicker.core.domain.model.action.position.canBeTargeted
import com.thesoftmax.aiclicker.core.domain.model.action.position.isValidIn
import com.thesoftmax.aiclicker.core.domain.model.condition.Condition
import com.thesoftmax.aiclicker.core.domain.model.counter.CounterOperationValue

data class ChangeCounter(
    override val id: Identifier,
    override val eventId: Identifier,
    override val name: String? = null,
    override var priority: Int,
    val counterName: String,
    val operation: OperationType,
    val operationValue: CounterOperationValue,
): Action() {

    /**
     * Types of counter change of a [ChangeCounter].
     * Keep the same names as the db ones.
     */
    enum class OperationType {
        /** Add to the current counter value. */
        ADD,
        /** Remove from the current counter value. */
        MINUS,
        /** Set the counter to a specific value. */
        SET
    }

    override fun isComplete(): Boolean =
        super.isComplete() && counterName.isNotEmpty() && operationValue.isComplete()

    override fun hashCodeNoIds(): Int =
        name.hashCode() + counterName.hashCode() + operation.hashCode() + operationValue.hashCode()

    /**
     * @param conditions the conditions of the event owning this action.
     * @return true if the operand is not a condition, or if its target [isValidIn] [conditions] and, for
     * [ConditionTarget.FirstDetected], at least one of the [conditions] [canBeTargeted].
     */
    fun isConditionOperandValidIn(conditions: List<Condition>): Boolean {
        val target = (operationValue as? CounterOperationValue.Condition)?.target ?: return true
        if (target == ConditionTarget.FirstDetected && conditions.none { it.canBeTargeted() }) return false
        return target.isValidIn(conditions)
    }
}
