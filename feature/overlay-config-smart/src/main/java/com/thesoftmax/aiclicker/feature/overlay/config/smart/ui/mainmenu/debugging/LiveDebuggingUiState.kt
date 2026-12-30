package com.thesoftmax.aiclicker.feature.overlay.config.smart.ui.mainmenu.debugging

import androidx.annotation.DrawableRes

/**
 * State of the live debugging view on the main menu.
 * This shows the state of the last/currently executed event in the scenario.
 *
 * @param eventIcon resource of the icon indicating the type of Event.
 * @param eventName the name of the event.
 * @param eventFulfilledCount the number of times the event has been fulfilled.
 * @param eventDuration the duration of the event. This accounts for detection time (if any) and actions completion.
 * @param actions the list of icons for the actions being executed.
 */
data class LiveDebuggingUiState(
    @field:DrawableRes val eventIcon: Int,
    val eventName: String,
    val eventFulfilledCount: String,
    val eventDuration: String,
    val actions: List<LiveDebuggingActionsItem>,
)

/**
 * Visibility of each part of the live debugging view on the main menu.
 *
 * @param showEventStats true to show the event fulfilled count and processing duration.
 * @param showActions true to show the actions of the event.
 * @param showHeldFinger true to show the event currently holding a pointer on the screen.
 */
data class LiveDebuggingDisplayConfig(
    val showEventStats: Boolean,
    val showActions: Boolean,
    val showHeldFinger: Boolean,
)

/** Icons for the actions of the event being executed.*/
data class LiveDebuggingActionsItem(
    @field:DrawableRes val icon: Int,
)