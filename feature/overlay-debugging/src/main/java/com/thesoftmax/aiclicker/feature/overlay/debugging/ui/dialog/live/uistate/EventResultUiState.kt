package com.thesoftmax.aiclicker.feature.overlay.debugging.ui.dialog.live.uistate

import androidx.annotation.DrawableRes


/**
 * State of the live debugging view on the main menu.
 * This shows the state of the last/currently executed event in the scenario.
 *
 * @param eventIcon resource of the icon indicating the type of Event.
 * @param eventName the name of the event.
 * @param eventConditionExpression the conditions expression of this Event.
 * @param eventDuration the duration of the event. This accounts for detection time (if any) and actions completion.
 * @param actions the list of icons for the actions being executed.
 * @param detectionResults the results for the conditions in this event.
 */
data class EventResultUiState(
    @field:DrawableRes val eventIcon: Int,
    val eventName: String,
    val eventFulfilled: Boolean,
    val eventConditionExpression: String,
    val eventDuration: String,
    val actions: List<TryEventActionsItem>,
    val detectionResults: List<ScreenConditionResultUiState>,
)

/** Icons for the actions of the event being executed.*/
data class TryEventActionsItem(
    @field:DrawableRes val icon: Int,
)
