package com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.formatters.action

import android.content.Context
import androidx.annotation.DrawableRes
import com.thesoftmax.aiclicker.core.domain.model.action.Notification
import com.thesoftmax.aiclicker.feature.overlay.config.smart.R


@DrawableRes
internal fun getNotificationIconRes(): Int = R.drawable.ic_action_notification

internal fun Notification.getDescription(context: Context, inError: Boolean): String {
    if (inError) return context.getString(R.string.item_error_action_invalid_generic)
    return context.getString(R.string.item_notification_details_text, messageText)
}