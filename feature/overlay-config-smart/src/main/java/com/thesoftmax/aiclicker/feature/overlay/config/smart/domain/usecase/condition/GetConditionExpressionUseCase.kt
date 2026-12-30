package com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.usecase.condition

import com.thesoftmax.aiclicker.core.domain.model.condition.Condition
import com.thesoftmax.aiclicker.core.domain.model.condition.ConditionExpressionToken
import com.thesoftmax.aiclicker.core.domain.model.condition.ConditionExpressionValidity
import com.thesoftmax.aiclicker.core.domain.model.condition.toConditionExpressionTokens
import com.thesoftmax.aiclicker.core.domain.model.condition.validateConditionExpression
import com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.model.condition.ConditionConnectorUiState
import com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.model.condition.ConditionExpressionError
import com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.model.condition.ConditionExpressionUiState
import com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.model.condition.ConditionExpressionUiToken

import javax.inject.Inject

/** Creates the [ConditionExpressionUiState] of a list of conditions. */
class GetConditionExpressionUseCase @Inject constructor() {

    operator fun invoke(conditions: List<Condition>): ConditionExpressionUiState {
        val validity = conditions.validateConditionExpression()
        val errorConnectorIndex = validity.getErrorConnectorIndex()

        return ConditionExpressionUiState(
            tokens = conditions
                .toConditionExpressionTokens(showImplicitParentheses = true)
                .map { token -> token.toUiToken() },
            connectors = conditions.toConnectors(errorConnectorIndex),
            error = validity.toError(conditions),
        )
    }

    private fun ConditionExpressionToken.toUiToken(): ConditionExpressionUiToken =
        when (this) {
            is ConditionExpressionToken.OpeningParenthesis -> ConditionExpressionUiToken.OpeningParenthesis(isImplicit)
            is ConditionExpressionToken.ClosingParenthesis -> ConditionExpressionUiToken.ClosingParenthesis(isImplicit)
            is ConditionExpressionToken.Operator -> ConditionExpressionUiToken.Operator(operator)
            is ConditionExpressionToken.Operand -> ConditionExpressionUiToken.Operand(conditionIndex, condition.name)
        }

    /** The connectors are the start, one between each pair of conditions, then the end. */
    private fun List<Condition>.toConnectors(errorConnectorIndex: Int?): List<ConditionConnectorUiState> {
        if (isEmpty()) return emptyList()

        return buildList {
            add(
                ConditionConnectorUiState.Start(
                    openingParentheses = this@toConnectors.first().link.openingParentheses,
                    isInError = errorConnectorIndex == 0,
                )
            )

            for (index in 0 until this@toConnectors.lastIndex) {
                val next = this@toConnectors[index + 1].link
                add(
                    ConditionConnectorUiState.Between(
                        index = index,
                        closingParentheses = this@toConnectors[index].link.closingParentheses,
                        operator = next.operator,
                        openingParentheses = next.openingParentheses,
                        isInError = errorConnectorIndex == index + 1,
                    )
                )
            }

            add(
                ConditionConnectorUiState.End(
                    closingParentheses = this@toConnectors.last().link.closingParentheses,
                    isInError = errorConnectorIndex == this@toConnectors.size,
                )
            )
        }
    }

    /** The connector before the condition at index i is at index i, the one after it at index i + 1. */
    private fun ConditionExpressionValidity.getErrorConnectorIndex(): Int? =
        when (this) {
            ConditionExpressionValidity.Valid,
            ConditionExpressionValidity.Empty -> null

            is ConditionExpressionValidity.ParenthesesCountOutOfRange -> when (side) {
                ConditionExpressionValidity.ParenthesesSide.OPENING -> conditionIndex
                ConditionExpressionValidity.ParenthesesSide.CLOSING -> conditionIndex + 1
            }

            is ConditionExpressionValidity.UnopenedClosingParenthesis -> conditionIndex + 1
            is ConditionExpressionValidity.UnclosedOpeningParentheses -> conditionIndex
        }

    private fun ConditionExpressionValidity.toError(conditions: List<Condition>): ConditionExpressionError? =
        when (this) {
            ConditionExpressionValidity.Valid,
            ConditionExpressionValidity.Empty -> null

            is ConditionExpressionValidity.ParenthesesCountOutOfRange ->
                ConditionExpressionError.TooManyParentheses(conditionIndex, conditions[conditionIndex].name, side)

            is ConditionExpressionValidity.UnopenedClosingParenthesis ->
                ConditionExpressionError.UnopenedClosingParenthesis(conditionIndex, conditions[conditionIndex].name)

            is ConditionExpressionValidity.UnclosedOpeningParentheses ->
                ConditionExpressionError.UnclosedOpeningParentheses(conditionIndex, conditions[conditionIndex].name, count)
        }
}
