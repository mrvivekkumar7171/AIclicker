package com.thesoftmax.aiclicker.feature.overlay.debugging.utils

import android.content.Context

import com.thesoftmax.aiclicker.core.domain.model.condition.Condition
import com.thesoftmax.aiclicker.core.domain.model.condition.toConditionExpressionText
import com.thesoftmax.aiclicker.feature.overlay.debugging.R

/**
 * Get the conditions expression of an event, with the condition names, such as `(A AND B) OR C`.
 * The implicit parentheses are shown, to tell which conditions have been skipped by the evaluation.
 */
internal fun List<Condition>.getConditionExpressionDisplayText(context: Context): String =
    toConditionExpressionText(
        conditionText = { condition -> condition.name },
        andText = context.getString(R.string.condition_operator_and).trim(),
        orText = context.getString(R.string.condition_operator_or).trim(),
        showImplicitParentheses = true,
    )
