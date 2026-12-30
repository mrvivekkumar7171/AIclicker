package com.thesoftmax.aiclicker.feature.overlay.debugging.ui.dialog.report.details.condition

import androidx.annotation.DrawableRes
import com.thesoftmax.aiclicker.core.domain.model.condition.ScreenCondition


sealed interface DebugConditionContentUiState {

    data object Loading : DebugConditionContentUiState
    data class Available(
        val items: List<EventOccurrenceItem>,
    ) : DebugConditionContentUiState
}

sealed interface EventOccurrenceItem {

    data class Header(
        val conditionExpressionText: String,
    ) : EventOccurrenceItem

    data class Screen(
        val id: Long,
        val conditionName: String,
        val durationText: String,
        val condition: ScreenCondition,
        val confidenceText: String,
        val confidenceValid: Boolean,
        val shouldDetectedValue: Boolean,
        val isFulfilledValue: Boolean,
    ) : EventOccurrenceItem

    data class Trigger(
        val id: Long,
        val conditionName: String,
        @field:DrawableRes val iconRes: Int,
        val description: String,
    ) : EventOccurrenceItem

    /** A condition skipped by the evaluation, as it could not change the event result. */
    data class NotEvaluated(
        val id: Long,
        val conditionName: String,
        @field:DrawableRes val iconRes: Int,
    ) : EventOccurrenceItem
}
