package com.thesoftmax.aiclicker.feature.overlay.config.smart.ui.common.confirmation

import androidx.annotation.StringRes

import com.thesoftmax.aiclicker.core.common.overlays.navigation.OverlayBackStack
import com.thesoftmax.aiclicker.core.ui.navigation.AlertDialogButton
import com.thesoftmax.aiclicker.core.ui.navigation.AlertDialogDestination
import com.thesoftmax.aiclicker.core.ui.navigation.AlertDialogMessage
import com.thesoftmax.aiclicker.feature.overlay.config.smart.R

internal fun OverlayBackStack.pushCloseWithoutSavingAlert(onConfirmed: () -> Unit): Unit =
    pushConfirmationAlert(R.string.warning_dialog_message_close_without_saving, onConfirmed)

internal fun OverlayBackStack.pushDeleteEventWithAssociatedActionsAlert(onConfirmed: () -> Unit): Unit =
    pushConfirmationAlert(R.string.warning_dialog_message_event_delete_associated_action, onConfirmed)

internal fun OverlayBackStack.pushDeleteEventGroupWithAssociatedActionsAlert(onConfirmed: () -> Unit): Unit =
    pushConfirmationAlert(R.string.warning_dialog_message_event_group_delete_associated_action, onConfirmed)

internal fun OverlayBackStack.pushDeleteEventGroupWithEventsAlert(eventCount: Int, onConfirmed: () -> Unit): Unit =
    pushConfirmationAlert(
        message = AlertDialogMessage.Plural(R.plurals.warning_dialog_message_event_group_delete_events, eventCount),
        onConfirmed = onConfirmed,
    )

internal fun OverlayBackStack.pushDeleteConditionWithAssociatedActionsAlert(onConfirmed: () -> Unit): Unit =
    pushConfirmationAlert(R.string.warning_dialog_message_condition_delete_associated_action, onConfirmed)

private fun OverlayBackStack.pushConfirmationAlert(@StringRes message: Int, onConfirmed: () -> Unit): Unit =
    pushConfirmationAlert(AlertDialogMessage.Text(message), onConfirmed)

private fun OverlayBackStack.pushConfirmationAlert(message: AlertDialogMessage, onConfirmed: () -> Unit) {
    push(
        AlertDialogDestination(
            title = R.string.dialog_overlay_title_warning,
            message = message,
            confirmButton = AlertDialogButton(android.R.string.ok, onConfirmed),
            dismissButton = AlertDialogButton(android.R.string.cancel),
        )
    )
}
