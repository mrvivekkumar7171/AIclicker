package com.thesoftmax.aiclicker.core.common.actions.internal.notification

import android.content.Context
import androidx.core.app.NotificationCompat
import com.thesoftmax.aiclicker.core.base.notifications.NotificationIds
import com.thesoftmax.aiclicker.core.common.actions.model.ActionNotificationRequest
import com.thesoftmax.aiclicker.core.ui.utils.notificationIconResId


internal class ActionNotificationGroups(private val notificationIds: NotificationIds) {

    private val groups: MutableMap<Long, ActionNotificationGroup> =
        mutableMapOf()

    fun getGroup(context: Context, notificationRequest: ActionNotificationRequest): ActionNotificationGroup? {
        val builder = notificationRequest.createSummaryNotificationBuilder(context) ?: return null

        return groups[notificationRequest.eventId] ?: ActionNotificationGroup(
            groupName = notificationRequest.groupName,
            summaryId = notificationIds.getSummaryNotificationId(notificationRequest.eventId),
            summaryBuilder = builder,
        )
    }
}

private fun ActionNotificationRequest.createSummaryNotificationBuilder(context: Context): NotificationCompat.Builder? {
    val channelId = getActionNotificationChannelId(importance) ?: return null

    return NotificationCompat.Builder(context, channelId)
        .setContentTitle(groupName)
        .setSmallIcon(notificationIconResId())
        .setGroup(groupName)
        .setGroupSummary(true)
}