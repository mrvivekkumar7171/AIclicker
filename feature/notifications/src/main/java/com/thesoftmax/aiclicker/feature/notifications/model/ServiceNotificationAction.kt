package com.thesoftmax.aiclicker.feature.notifications.model

import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import com.thesoftmax.aiclicker.feature.notifications.R


internal sealed class ServiceNotificationAction {

    abstract val textRes: Int
    abstract val iconRes: Int
    abstract val contentDescRes: Int

    data object Play : ServiceNotificationAction() {
        override val textRes: Int = R.string.notification_button_play
        override val iconRes: Int = R.drawable.ic_notification_play_arrow
        override val contentDescRes: Int = R.string.notification_content_desc_play
    }

    data object Pause : ServiceNotificationAction() {
        override val textRes: Int = R.string.notification_button_pause
        override val iconRes: Int = R.drawable.ic_notification_pause
        override val contentDescRes: Int = R.string.notification_content_desc_pause
    }

    data object Show : ServiceNotificationAction() {
        override val textRes: Int = R.string.notification_button_show
        override val iconRes: Int = R.drawable.ic_notification_visible_on
        override val contentDescRes: Int = R.string.notification_content_desc_show
    }

    data object Hide : ServiceNotificationAction() {
        override val textRes: Int = R.string.notification_button_hide
        override val iconRes: Int = R.drawable.ic_notification_visible_off
        override val contentDescRes: Int = R.string.notification_content_desc_hide
    }

    data object Scenarios : ServiceNotificationAction() {
        override val textRes: Int = R.string.notification_button_scenarios
        override val iconRes: Int = R.drawable.ic_notification_scenarios
        override val contentDescRes: Int = R.string.notification_content_desc_scenarios
    }

    data object Stop : ServiceNotificationAction() {
        override val textRes: Int = R.string.notification_button_stop
        override val iconRes: Int = R.drawable.ic_notification_stop
        override val contentDescRes: Int = R.string.notification_content_desc_stop
    }
}

internal fun getAllActionsBroadcastIntentFilter(): IntentFilter =
    IntentFilter().apply {
        addAction(ServiceNotificationAction.Play.getBroadcastAction())
        addAction(ServiceNotificationAction.Pause.getBroadcastAction())
        addAction(ServiceNotificationAction.Show.getBroadcastAction())
        addAction(ServiceNotificationAction.Hide.getBroadcastAction())
        addAction(ServiceNotificationAction.Scenarios.getBroadcastAction())
        addAction(ServiceNotificationAction.Stop.getBroadcastAction())
    }

internal fun Intent.toServiceNotificationAction(): ServiceNotificationAction? =
    when (action) {
        ServiceNotificationAction.Play.getBroadcastAction() -> ServiceNotificationAction.Play
        ServiceNotificationAction.Pause.getBroadcastAction() -> ServiceNotificationAction.Pause
        ServiceNotificationAction.Show.getBroadcastAction() -> ServiceNotificationAction.Show
        ServiceNotificationAction.Hide.getBroadcastAction() -> ServiceNotificationAction.Hide
        ServiceNotificationAction.Scenarios.getBroadcastAction() -> ServiceNotificationAction.Scenarios
        ServiceNotificationAction.Stop.getBroadcastAction() -> ServiceNotificationAction.Stop
        else -> null
    }

internal fun ServiceNotificationAction.getPendingIntent(context: Context): PendingIntent =
    PendingIntent.getBroadcast(context, 0, Intent(getBroadcastAction()), PendingIntent.FLAG_IMMUTABLE)

private fun ServiceNotificationAction.getBroadcastAction(): String =
    when (this) {
        ServiceNotificationAction.Play -> "com.thesoftmax.aiclicker.PLAY"
        ServiceNotificationAction.Pause -> "com.thesoftmax.aiclicker.PAUSE"
        ServiceNotificationAction.Show -> "com.thesoftmax.aiclicker.SHOW"
        ServiceNotificationAction.Hide -> "com.thesoftmax.aiclicker.HIDE"
        ServiceNotificationAction.Scenarios -> "com.thesoftmax.aiclicker.SCENARIOS"
        ServiceNotificationAction.Stop -> "com.thesoftmax.aiclicker.STOP"
    }
