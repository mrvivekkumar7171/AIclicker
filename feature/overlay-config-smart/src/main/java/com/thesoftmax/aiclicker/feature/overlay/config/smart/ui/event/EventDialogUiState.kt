package com.thesoftmax.aiclicker.feature.overlay.config.smart.ui.event

import androidx.annotation.DrawableRes

import com.thesoftmax.aiclicker.core.common.designsystem.components.dropdown.TimeUnitDropdownItem
import com.thesoftmax.aiclicker.core.domain.model.event.EventExecutionFlow
import com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.model.condition.ConditionExpressionUiState
import com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.model.condition.ScreenConditionUiItem
import com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.model.condition.TriggerConditionUiItem

/** State of the [EventDialog]. */
data class EventDialogUiState(
    /** True if the edited event is valid and can be saved in the scenario. */
    val canBeSaved: Boolean,
    val name: String,
    val nameError: Boolean,
    val enabledOnStart: Boolean,
    /** The operator used between all conditions, null if they use different operators. */
    val conditionOperator: Int?,
    /** The expression of the conditions, null if there is none. */
    val conditionExpression: ConditionExpressionUiState?,
    val actions: List<EventChildUiItem>,
    val conditions: List<EventConditionUiItem>,
    val executionFlow: EventExecutionFlow,
    val cooldown: CooldownUiState,
    /** True if the event is complete and has screen conditions, allowing to try it on the screen. */
    val canTryEvent: Boolean,
)

/** A condition of the event, displayed as a card in the conditions list. */
sealed interface EventConditionUiItem {
    data class Screen(val item: ScreenConditionUiItem) : EventConditionUiItem
    data class Trigger(val item: TriggerConditionUiItem) : EventConditionUiItem
}

/** An action of the event, displayed as its icon, and its name in two panes dialogs. */
data class EventChildUiItem(
    @param:DrawableRes val icon: Int,
    val name: String,
    val isInError: Boolean,
)

/**
 * @param value the cooldown duration, in [unit].
 * @param isEnabled false when the event can be detected again right away. The value and unit can't be edited.
 */
data class CooldownUiState(
    val isEnabled: Boolean,
    val value: String,
    val unit: TimeUnitDropdownItem,
)

/** The units the cooldown can be configured with. */
internal val cooldownTimeUnits: List<TimeUnitDropdownItem> =
    listOf(
        TimeUnitDropdownItem.Milliseconds,
        TimeUnitDropdownItem.Seconds,
        TimeUnitDropdownItem.Minutes,
    )
