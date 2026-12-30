package com.thesoftmax.aiclicker.core.domain.model.condition

import com.thesoftmax.aiclicker.core.domain.internal.condition.ConditionSyntax
import com.thesoftmax.aiclicker.core.domain.internal.condition.parseConditionSyntax

/** The tree of a conditions expression, built from the [ConditionLink] of each condition. */
sealed interface ConditionExpression {

    data class Leaf(val condition: Condition) : ConditionExpression

    /** All [operands] must be fulfilled. Contains at least two operands. */
    data class And(val operands: List<ConditionExpression>) : ConditionExpression

    /** At least one of the [operands] must be fulfilled. Contains at least two operands. */
    data class Or(val operands: List<ConditionExpression>) : ConditionExpression

    /**
     * Evaluate this expression from left to right. A condition that can't change the result anymore is not verified.
     *
     * @param isFulfilled verify a condition.
     *
     * @return true if the expression is fulfilled, false if not.
     */
    suspend fun evaluate(isFulfilled: suspend (Condition) -> Boolean): Boolean =
        when (this) {
            is Leaf -> isFulfilled(condition)
            is And -> operands.allFulfilled(isFulfilled)
            is Or -> operands.anyFulfilled(isFulfilled)
        }
}

/**
 * Parse this list of conditions into an expression, AND binding tighter than OR.
 *
 * @return the expression, or null if the list is not a valid expression (see [validateConditionExpression]).
 */
fun List<Condition>.toConditionExpression(): ConditionExpression? =
    if (isConditionExpressionValid()) parseConditionSyntax()?.toConditionExpression(this)
    else null

private suspend fun List<ConditionExpression>.allFulfilled(isFulfilled: suspend (Condition) -> Boolean): Boolean {
    for (operand in this) if (!operand.evaluate(isFulfilled)) return false
    return true
}

private suspend fun List<ConditionExpression>.anyFulfilled(isFulfilled: suspend (Condition) -> Boolean): Boolean {
    for (operand in this) if (operand.evaluate(isFulfilled)) return true
    return false
}

private fun ConditionSyntax.toConditionExpression(conditions: List<Condition>): ConditionExpression =
    when (this) {
        is ConditionSyntax.Leaf -> ConditionExpression.Leaf(conditions[index])
        is ConditionSyntax.Group -> content.toConditionExpression(conditions)
        is ConditionSyntax.And -> ConditionExpression.And(operands.map { it.toConditionExpression(conditions) })
        is ConditionSyntax.Or -> ConditionExpression.Or(operands.map { it.toConditionExpression(conditions) })
    }
