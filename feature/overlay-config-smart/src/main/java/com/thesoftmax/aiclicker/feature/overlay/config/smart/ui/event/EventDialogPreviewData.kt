package com.thesoftmax.aiclicker.feature.overlay.config.smart.ui.event

import com.thesoftmax.aiclicker.core.common.designsystem.components.dropdown.TimeUnitDropdownItem
import com.thesoftmax.aiclicker.core.domain.model.AND
import com.thesoftmax.aiclicker.core.domain.model.event.EventExecutionFlow
import com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.model.condition.ConditionExpressionUiState

/** An [EventDialogUiState] for the Compose previews. */
internal fun previewEventDialogUiState(
    conditions: List<EventConditionUiItem> = emptyList(),
    actions: List<EventChildUiItem> = emptyList(),
    conditionOperator: Int? = AND,
    conditionExpression: ConditionExpressionUiState? = null,
    enabledOnStart: Boolean = true,
    executionFlow: EventExecutionFlow = EventExecutionFlow.BREAK_FRAME,
    cooldown: CooldownUiState = CooldownUiState(isEnabled = true, value = "5", unit = TimeUnitDropdownItem.Seconds),
    canBeSaved: Boolean = true,
    canTryEvent: Boolean = true,
): EventDialogUiState =
    EventDialogUiState(
        canBeSaved = canBeSaved,
        name = "Collect the daily reward",
        nameError = false,
        enabledOnStart = enabledOnStart,
        conditionOperator = conditionOperator,
        conditionExpression = conditionExpression,
        actions = actions,
        conditions = conditions,
        executionFlow = executionFlow,
        cooldown = cooldown,
        canTryEvent = canTryEvent,
    )
