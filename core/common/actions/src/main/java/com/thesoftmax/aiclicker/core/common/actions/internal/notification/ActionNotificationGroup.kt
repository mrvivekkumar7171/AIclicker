package com.thesoftmax.aiclicker.core.common.actions.internal.notification

import androidx.core.app.NotificationCompat

internal data class ActionNotificationGroup(
    val groupName: String,
    val summaryId: Int,
    val summaryBuilder: NotificationCompat.Builder,
)