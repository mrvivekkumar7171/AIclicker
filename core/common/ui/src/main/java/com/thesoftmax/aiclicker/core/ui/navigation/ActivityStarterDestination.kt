package com.thesoftmax.aiclicker.core.ui.navigation

import android.content.Intent

import com.thesoftmax.aiclicker.core.common.overlays.navigation.MenuDestination

/**
 * Starts an Activity, and displays a menu with a back button over it until the user goes back to the previous
 * destination.
 *
 * The Activity is started once per push, when the destination is first displayed. An Activity closing itself once
 * done should also pop this destination, the menu would stay displayed otherwise.
 *
 * @param intent the Activity to start. It must have the FLAG_ACTIVITY_NEW_TASK flag, it is started from a service.
 * @param fallbackIntent started if [intent] can't be.
 */
class ActivityStarterDestination(
    val intent: Intent,
    val fallbackIntent: Intent? = null,
) : MenuDestination {
    override val menuPositionKey: String = "ActivityStarter"
}
