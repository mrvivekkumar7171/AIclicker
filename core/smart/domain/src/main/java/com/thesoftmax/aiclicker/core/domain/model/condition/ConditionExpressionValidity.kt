package com.thesoftmax.aiclicker.core.domain.model.condition

/** The result of the validation of a conditions expression, with the first problem found when reading it. */
sealed interface ConditionExpressionValidity {

    data object Valid : ConditionExpressionValidity

    /** There is no conditions. */
    data object Empty : ConditionExpressionValidity

    /**
     * A parentheses count is negative or above [MAX_CONDITION_PARENTHESES].
     *
     * @param conditionIndex the index of the condition holding the count.
     * @param side which count of the condition is out of range.
     */
    data class ParenthesesCountOutOfRange(
        val conditionIndex: Int,
        val side: ParenthesesSide,
    ) : ConditionExpressionValidity

    /**
     * A parenthesis is closed while none is open.
     *
     * @param conditionIndex the index of the condition closing the parenthesis.
     */
    data class UnopenedClosingParenthesis(
        val conditionIndex: Int,
    ) : ConditionExpressionValidity

    /**
     * Parentheses are still open at the end of the expression.
     *
     * @param conditionIndex the index of the condition opening the first parenthesis never closed.
     * @param count the number of parentheses never closed.
     */
    data class UnclosedOpeningParentheses(
        val conditionIndex: Int,
        val count: Int,
    ) : ConditionExpressionValidity

    enum class ParenthesesSide {
        OPENING,
        CLOSING,
    }
}

fun List<Condition>.isConditionExpressionValid(): Boolean =
    validateConditionExpression() == ConditionExpressionValidity.Valid

fun List<Condition>.validateConditionExpression(): ConditionExpressionValidity {
    if (isEmpty()) return ConditionExpressionValidity.Empty

    // Index of the condition opening each parenthesis currently open, innermost last.
    val openedBy = ArrayDeque<Int>()
    forEachIndexed { index, condition ->
        val link = condition.link

        if (link.openingParentheses !in 0..MAX_CONDITION_PARENTHESES) return ConditionExpressionValidity
            .ParenthesesCountOutOfRange(index, ConditionExpressionValidity.ParenthesesSide.OPENING)
        repeat(link.openingParentheses) { openedBy.addLast(index) }

        if (link.closingParentheses !in 0..MAX_CONDITION_PARENTHESES) return ConditionExpressionValidity
            .ParenthesesCountOutOfRange(index, ConditionExpressionValidity.ParenthesesSide.CLOSING)
        repeat(link.closingParentheses) {
            if (openedBy.removeLastOrNull() == null)
                return ConditionExpressionValidity.UnopenedClosingParenthesis(index)
        }
    }

    return if (openedBy.isEmpty()) ConditionExpressionValidity.Valid
    else ConditionExpressionValidity.UnclosedOpeningParentheses(openedBy.first(), openedBy.size)
}
