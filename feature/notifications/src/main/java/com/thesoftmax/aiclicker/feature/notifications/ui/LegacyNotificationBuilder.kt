package com.thesoftmax.aiclicker.feature.notifications.ui

import android.app.Notification
import android.content.Context

import com.thesoftmax.aiclicker.feature.notifications.R
import com.thesoftmax.aiclicker.core.ui.utils.notificationIconResId
import com.thesoftmax.aiclicker.feature.notifications.model.ServiceNotificationAction
import com.thesoftmax.aiclicker.feature.notifications.model.ServiceNotificationState
import com.thesoftmax.aiclicker.feature.notifications.model.getPendingIntent

internal class LegacyNotificationBuilder(
    context: Context,
    channelId: String,
    initialState: ServiceNotificationState,
) : ServiceNotificationBuilder(context, channelId) {

    init {
        setSmallIcon(notificationIconResId())
        setCategory(Notification.CATEGORY_SERVICE)
        setOngoing(true)
        setLocalOnly(true)

        updateState(context, initialState)
    }

    override fun updateState(context: Context, state: ServiceNotificationState) {
        setContentTitle(context.getString(R.string.notification_title, state.scenarioName))
        setContentText(context.getString(R.string.notification_message))
        clearActions()

        setContentIntent(if (state.isScenariosEnabled) ServiceNotificationAction.Scenarios.getPendingIntent(context) else null)

        // Regular notification actions can't be disabled
        if (state.isPlayPauseEnabled) {
            addServiceNotificationAction(
                context,
                if (state.isScenarioRunning) ServiceNotificationAction.Pause else ServiceNotificationAction.Play,
            )
        }
        if (state.isShowHideEnabled) {
            addServiceNotificationAction(
                context,
                if (state.isMenuVisible) ServiceNotificationAction.Hide else ServiceNotificationAction.Show,
            )
        }
        addServiceNotificationAction(context, ServiceNotificationAction.Stop)
    }

    private fun LegacyNotificationBuilder.addServiceNotificationAction(
        context: Context,
        action: ServiceNotificationAction,
    ) =
        addAction(
            action.iconRes,
            context.getString(action.textRes),
            action.getPendingIntent(context),
        )
}


