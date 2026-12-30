package com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.usecase.condition

import com.thesoftmax.aiclicker.core.domain.model.AND
import com.thesoftmax.aiclicker.core.domain.model.ConditionOperator
import com.thesoftmax.aiclicker.core.domain.model.condition.Condition
import com.thesoftmax.aiclicker.core.domain.model.condition.ConditionLink
import com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.EditionRepository

import javax.inject.Inject

/** Edition of the conditions expression of the edited event: the operators and parentheses between its conditions. */
class EditConditionExpressionUseCase @Inject constructor(
    private val editionRepository: EditionRepository,
) {

    /** Set the number of parentheses opened before the first condition. */
    fun setStartParentheses(opening: Int) {
        updateLinks { conditions ->
            conditions.withLink(0) { link -> link.copy(openingParentheses = opening) }
        }
    }

    /**
     * Set the connector between the conditions at [index] and [index] + 1.
     *
     * @param closing the number of parentheses closed after the condition at [index].
     * @param operator the operator joining both conditions.
     * @param opening the number of parentheses opened before the condition at [index] + 1.
     */
    fun setConnector(index: Int, closing: Int, @ConditionOperator operator: Int, opening: Int) {
        updateLinks { conditions ->
            if (index + 1 !in conditions.indices) return@updateLinks conditions

            conditions
                .withLink(index) { link -> link.copy(closingParentheses = closing) }
                .withLink(index + 1) { link -> link.copy(operator = operator, openingParentheses = opening) }
        }
    }

    /** Set the number of parentheses closed after the last condition. */
    fun setEndParentheses(closing: Int) {
        updateLinks { conditions ->
            conditions.withLink(conditions.lastIndex) { link -> link.copy(closingParentheses = closing) }
        }
    }

    private fun updateLinks(transform: (List<Condition>) -> List<Condition>) {
        val conditions = editionRepository.editionState.getEditedEventConditions<Condition>() ?: return
        if (conditions.isEmpty()) return

        val newConditions = transform(conditions)
        if (newConditions != conditions) editionRepository.updateEditedEventConditions(newConditions)
    }

    private fun List<Condition>.withLink(index: Int, transform: (ConditionLink) -> ConditionLink): List<Condition> {
        val condition = getOrNull(index) ?: return this
        val newLink = transform(condition.link)
        if (newLink == condition.link) return this

        return toMutableList().apply { set(index, condition.copyWithLink(newLink)) }
    }
}

/**
 * @return the operator used between all conditions, null if they are mixed. With a single condition, the one stored
 * on it, used for the next new conditions.
 */
internal fun List<Condition>.getCommonOperator(): Int? {
    if (size <= 1) return firstOrNull()?.link?.operator ?: AND
    return drop(1).map { it.link.operator }.distinct().singleOrNull()
}
