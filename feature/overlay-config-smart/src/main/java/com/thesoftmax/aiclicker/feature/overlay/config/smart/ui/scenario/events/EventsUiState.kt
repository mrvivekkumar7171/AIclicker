package com.thesoftmax.aiclicker.feature.overlay.config.smart.ui.scenario.events

import com.thesoftmax.aiclicker.core.base.identifier.Identifier
import com.thesoftmax.aiclicker.core.domain.model.event.Event
import com.thesoftmax.aiclicker.core.domain.model.event.EventGroup

/**
 * State of the [EventsPage].
 *
 * @param groups the event groups of the scenario, by priority.
 * @param selectedGroup the group whose events are displayed, null if there is none.
 * @param scenarioHasEvents true if at least one group of the scenario contains an event.
 * @param isCopyVisible true if the copy buttons should be displayed.
 * @param eventsMoveSelection the events of the selected group checked to be moved to another group. Null when the
 * page is not selecting events to move.
 */
data class EventsUiState(
    val groups: List<UiEventGroup>,
    val selectedGroup: UiEventGroup?,
    val scenarioHasEvents: Boolean,
    val isCopyVisible: Boolean,
    val eventsMoveSelection: Set<Identifier>? = null,
) {
    val isMovingEvents: Boolean
        get() = eventsMoveSelection != null
}

/**
 * An event group of the scenario.
 *
 * @param eventsCount the number of events in the group.
 * @param isEnabledOnStart true if the group is enabled when the scenario starts.
 * @param haveError true if the group or one of its events is not correctly configured.
 * @param events the events of the group, by priority.
 */
data class UiEventGroup(
    val group: EventGroup,
    val name: String,
    val eventsCount: Int,
    val isEnabledOnStart: Boolean,
    val haveError: Boolean,
    val events: List<UiGroupEvent>,
)

/** An event of an [UiEventGroup]. */
data class UiGroupEvent(
    val event: Event,
    val name: String,
    val actionsCountText: String,
    val conditionsCountText: String,
    val isEnabledOnStart: Boolean,
    val haveError: Boolean,
)

internal fun EventGroup.toUiEventGroup(): UiEventGroup {
    val uiEvents = events.map { it.toUiGroupEvent() }
    return UiEventGroup(
        group = this,
        name = name,
        eventsCount = uiEvents.size,
        isEnabledOnStart = enabledOnStart,
        haveError = !isComplete(),
        events = uiEvents,
    )
}

private fun Event.toUiGroupEvent(): UiGroupEvent =
    UiGroupEvent(
        event = this,
        name = name,
        actionsCountText = actions.size.toString(),
        conditionsCountText = conditions.size.toString(),
        isEnabledOnStart = enabledOnStart,
        haveError = !isComplete(),
    )
