package com.thesoftmax.aiclicker.feature.overlay.config.smart.ui.action.notification

import androidx.annotation.StringRes
import androidx.core.app.NotificationManagerCompat
import com.thesoftmax.aiclicker.core.common.designsystem.components.dropdown.DropdownItem
import com.thesoftmax.aiclicker.feature.overlay.config.smart.R


sealed class NotificationImportanceItem(
    @StringRes title: Int,
    @StringRes helperText: Int,
) : DropdownItem(title, helperText) {

    data object Low : NotificationImportanceItem(
        title = R.string.field_dropdown_item_notification_importance_type_low,
        helperText = R.string.field_dropdown_item_notification_importance_type_low_desc,
    )

    data object Default : NotificationImportanceItem(
        title = R.string.field_dropdown_item_notification_importance_type_default,
        helperText = R.string.field_dropdown_item_notification_importance_type_default_desc,
    )

    data object High : NotificationImportanceItem(
        title = R.string.field_dropdown_item_notification_importance_type_high,
        helperText = R.string.field_dropdown_item_notification_importance_type_high_desc,
    )
}

internal val notificationImportanceItems: List<NotificationImportanceItem>
    get() = listOf(
        NotificationImportanceItem.High,
        NotificationImportanceItem.Default,
        NotificationImportanceItem.Low,
    )

internal fun Int.toImportanceItem(): NotificationImportanceItem =
    when (this) {
        NotificationManagerCompat.IMPORTANCE_LOW -> NotificationImportanceItem.Low
        NotificationManagerCompat.IMPORTANCE_DEFAULT -> NotificationImportanceItem.Default
        NotificationManagerCompat.IMPORTANCE_HIGH -> NotificationImportanceItem.High
        else -> throw UnsupportedOperationException("Value is not a valid notification importance")
    }

internal fun NotificationImportanceItem.toNotificationImportance(): Int =
    when (this) {
        NotificationImportanceItem.Low  -> NotificationManagerCompat.IMPORTANCE_LOW
        NotificationImportanceItem.Default  -> NotificationManagerCompat.IMPORTANCE_DEFAULT
        NotificationImportanceItem.High -> NotificationManagerCompat.IMPORTANCE_HIGH
    }