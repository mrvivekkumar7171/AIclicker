package com.thesoftmax.aiclicker.feature.notifications.model

import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import android.os.Build
import androidx.annotation.RequiresApi
import com.thesoftmax.aiclicker.feature.notifications.R

@RequiresApi(Build.VERSION_CODES.O)
internal fun createAiClickerServiceNotificationChannel(context: Context): NotificationChannel =
    NotificationChannel(
        SERVICE_CHANNEL_ID,
        context.getString(R.string.notification_service_channel_name),
        NotificationManager.IMPORTANCE_LOW,
    )

/** The channel identifier for the foreground notification of the accessibility service. */
internal const val SERVICE_CHANNEL_ID = "AiClickerService"