package com.thesoftmax.aiclicker.core.common.actions.internal.notification

import android.annotation.SuppressLint
import android.app.Notification
import android.content.Context
import android.os.Build
import android.util.Log

import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat

import com.thesoftmax.aiclicker.core.common.permissions.domain.model.PermissionPostNotification
import com.thesoftmax.aiclicker.core.base.notifications.NotificationIds
import com.thesoftmax.aiclicker.core.common.actions.model.ActionNotificationRequest
import com.thesoftmax.aiclicker.core.ui.utils.notificationIconResId

import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
internal class NotificationRequestExecutor @Inject constructor(
    @param:ApplicationContext private val context: Context,
    private val notificationIds: NotificationIds,
    private val scheduler: NotificationScheduler,
) {

    private val notificationManager: NotificationManagerCompat =
        NotificationManagerCompat.from(context)

    private val notificationGroups: ActionNotificationGroups =
        ActionNotificationGroups(notificationIds)

    fun init(context: Context) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            notificationManager.apply {
                createActionNotificationChannelGroup(context)
                createActionNotificationChannelLow(context)
                createActionNotificationChannelDefault(context)
                createActionNotificationChannelHigh(context)
            }
        }
    }

    @SuppressLint("MissingPermission")
    fun postNotification(notificationRequest: ActionNotificationRequest) {
        if (!PermissionPostNotification().checkIfGranted(context)) return

        val channelId = getActionNotificationChannelId(notificationRequest.importance) ?: let {
            Log.w(LOG_TAG, "Invalid channel id for importance ${notificationRequest.importance}")
            return
        }
        val notificationGroup = notificationGroups.getGroup(context, notificationRequest) ?: let {
            Log.w(LOG_TAG, "Cannot find notification group for request $notificationRequest")
            return
        }

        val builder = NotificationCompat.Builder(context, channelId)
            .setContentTitle(notificationRequest.title)
            .setContentText(notificationRequest.message)
            .setSmallIcon(notificationIconResId())
            .setCategory(Notification.CATEGORY_REMINDER)
            .setGroup(notificationGroup.groupName)

        scheduler.schedule(
            id = notificationIds.getUserNotificationId(notificationRequest.actionId),
            notification = builder.build(),
            group = notificationGroup,
        )
    }

    fun clear() {
        // We don't want to remove another notification like the foreground service one
        notificationIds.resetDynamicIdsCache().forEach { notificationId ->
            notificationManager.cancel(notificationId)
        }
    }
}

private const val LOG_TAG = "NotificationRequestExecutor"