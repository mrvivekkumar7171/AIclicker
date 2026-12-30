package com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.usecase.condition

import android.content.Context

import com.thesoftmax.aiclicker.core.domain.model.condition.TriggerCondition
import com.thesoftmax.aiclicker.core.domain.model.counter.ComparisonOperation.EQUALS
import com.thesoftmax.aiclicker.core.domain.model.counter.ComparisonOperation.GREATER
import com.thesoftmax.aiclicker.core.domain.model.counter.ComparisonOperation.GREATER_OR_EQUALS
import com.thesoftmax.aiclicker.core.domain.model.counter.ComparisonOperation.LOWER
import com.thesoftmax.aiclicker.core.domain.model.counter.ComparisonOperation.LOWER_OR_EQUALS
import com.thesoftmax.aiclicker.core.ui.utils.formatDuration
import com.thesoftmax.aiclicker.feature.overlay.config.smart.R
import com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.model.condition.TriggerConditionUiItem
import com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.formatters.toNaturalDisplayString
import com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.formatters.getConditionIconRes
import com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.formatters.getDescription

import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject

/** Creates the [TriggerConditionUiItem] displaying a trigger condition in the Compose UI. */
class GetTriggerConditionUiItemUseCase @Inject constructor(
    @param:ApplicationContext private val context: Context,
) {

    /** @param isInError true if the condition must be displayed in error. Defaults to its completeness. */
    operator fun invoke(condition: TriggerCondition, isInError: Boolean = !condition.isComplete()): TriggerConditionUiItem =
        TriggerConditionUiItem(
            id = condition.id,
            name = condition.name,
            description = condition.getDescription(),
            icon = condition.getConditionIconRes(),
            isInError = isInError,
        )

    private fun TriggerCondition.getDescription(): String =
        when (this) {
            is TriggerCondition.OnBroadcastReceived -> getDescription(context)

            is TriggerCondition.OnCounterCountReached -> context.getString(
                R.string.item_counter_reached_details,
                counterName,
                getComparisonOperationDisplayName(),
                counterValue.toNaturalDisplayString(),
            )

            is TriggerCondition.OnTimerReached -> context.getString(
                R.string.item_timer_reached_details,
                formatDuration(durationMs),
            )
        }

    private fun TriggerCondition.OnCounterCountReached.getComparisonOperationDisplayName(): String =
        when (comparisonOperation) {
            GREATER -> context.getString(R.string.comparison_operator_greater)
            GREATER_OR_EQUALS -> context.getString(R.string.comparison_operator_greater_or_equals)
            EQUALS -> context.getString(R.string.comparison_operator_equals)
            LOWER_OR_EQUALS -> context.getString(R.string.comparison_operator_lower_or_equals)
            LOWER -> context.getString(R.string.comparison_operator_lower)
        }
}
