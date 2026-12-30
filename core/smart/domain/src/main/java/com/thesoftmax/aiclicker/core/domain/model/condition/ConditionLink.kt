package com.thesoftmax.aiclicker.core.domain.model.condition

import com.thesoftmax.aiclicker.core.domain.model.AND
import com.thesoftmax.aiclicker.core.domain.model.ConditionOperator

/** The maximum number of parentheses a single side of a connector can hold in a valid expression. */
const val MAX_CONDITION_PARENTHESES = 3

/**
 * The part of the conditions expression stored on a condition.
 *
 * The connector between two consecutive conditions Cₖ and Cₖ₊₁ is made of Cₖ.[closingParentheses],
 * Cₖ₊₁.[operator] and Cₖ₊₁.[openingParentheses]. The [openingParentheses] of the first condition are the start of the
 * expression, and the [closingParentheses] of the last condition are its end.
 *
 * @param operator the operator joining the previous condition to this one. Ignored on the first condition.
 * @param openingParentheses the number of parentheses opened before this condition.
 * @param closingParentheses the number of parentheses closed after this condition.
 */
data class ConditionLink(
    @param:ConditionOperator val operator: Int = AND,
    val openingParentheses: Int = 0,
    val closingParentheses: Int = 0,
)
