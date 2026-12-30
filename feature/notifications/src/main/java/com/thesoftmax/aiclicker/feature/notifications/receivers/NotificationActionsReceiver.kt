package com.thesoftmax.aiclicker.feature.notifications.receivers

import android.content.Context
import android.content.Intent
import android.util.Log

import com.thesoftmax.aiclicker.core.base.SafeBroadcastReceiver
import com.thesoftmax.aiclicker.feature.notifications.model.ServiceNotificationAction
import com.thesoftmax.aiclicker.feature.notifications.model.getAllActionsBroadcastIntentFilter
import com.thesoftmax.aiclicker.feature.notifications.model.toServiceNotificationAction


internal class NotificationActionsReceiver(
    private val onReceived: (ServiceNotificationAction) -> Unit,
): SafeBroadcastReceiver(getAllActionsBroadcastIntentFilter()) {

    override fun onReceive(context: Context, intent: Intent) {
        intent.toServiceNotificationAction()?.let { action ->
            Log.i(TAG, "Notification action received: ${intent.action}")
            onReceived(action)
        }
    }
}

private const val TAG = "NotificationActionsReceiver"