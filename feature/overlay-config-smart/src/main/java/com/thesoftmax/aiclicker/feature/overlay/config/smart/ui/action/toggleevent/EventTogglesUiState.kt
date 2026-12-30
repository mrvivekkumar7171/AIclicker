package com.thesoftmax.aiclicker.feature.overlay.config.smart.ui.action.toggleevent

import androidx.annotation.DrawableRes

import com.thesoftmax.aiclicker.core.base.identifier.Identifier
import com.thesoftmax.aiclicker.core.domain.model.action.ToggleEvent

/** State of the [EventTogglesDialog]. @param groups the groups of the scenario, with their events. */
data class EventTogglesUiState(
    val groups: List<GroupToggleUiItem>,
)

/** @param toggleType the change of the event state, null if it is not changed. */
data class EventToggleUiItem(
    val eventId: Identifier,
    val name: String,
    val actionsCount: String,
    val conditionsCount: String,
    @param:DrawableRes val conditionIcon: Int,
    val toggleType: ToggleEvent.ToggleType?,
)
