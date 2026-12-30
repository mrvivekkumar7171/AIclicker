package com.thesoftmax.aiclicker.feature.notifications.ui

import android.content.Context
import android.util.Log
import androidx.core.app.NotificationCompat
import com.thesoftmax.aiclicker.feature.notifications.model.ServiceNotificationState


internal abstract class ServiceNotificationBuilder(
    context: Context,
    channelId: String,
) : NotificationCompat.Builder(context, channelId) {

    abstract fun updateState(context: Context, state: ServiceNotificationState)
}

internal fun Context.newServiceNotificationBuilder(
    channelId: String,
    initialState: ServiceNotificationState,
    forceLegacy: Boolean,
): ServiceNotificationBuilder {
    if (forceLegacy) return LegacyNotificationBuilder(this, channelId, initialState)

    return try {
        CustomLayoutNotificationBuilder(this, channelId, initialState)
            .apply { checkCustomViewsInflation(this@newServiceNotificationBuilder) }
    } catch (ex: Exception) {
        // Some devices doesn't support custom views in notification, use the regular format instead
        Log.w(TAG, "Can't create the custom views notification, fallback to the legacy one", ex)
        LegacyNotificationBuilder(this, channelId, initialState)
    }
}

private const val TAG = "ServiceNotificationBuilder"

