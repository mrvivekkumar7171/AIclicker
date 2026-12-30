package com.thesoftmax.aiclicker.core.ui.navigation

import androidx.annotation.PluralsRes
import androidx.annotation.StringRes

import com.thesoftmax.aiclicker.core.common.overlays.navigation.AlertDestination

/**
 * An alert with a [title], a [message] and up to two buttons, the overlay equivalent of MaterialAlertDialogBuilder.
 *
 * The alert is popped before calling the action of the button: the action can navigate.
 * The overlay windows are not restored after a process death, holding the actions in the destination is safe.
 *
 * @param onBack called when the alert is closed with back. Defaults to the action of the [dismissButton], if any.
 */
class AlertDialogDestination(
    @param:StringRes val title: Int,
    val message: AlertDialogMessage,
    val confirmButton: AlertDialogButton,
    val dismissButton: AlertDialogButton? = null,
    val onBack: () -> Unit = dismissButton?.onClick ?: {},
) : AlertDestination {

    constructor(
        @StringRes title: Int,
        @StringRes message: Int,
        confirmButton: AlertDialogButton,
        dismissButton: AlertDialogButton? = null,
        onBack: () -> Unit = dismissButton?.onClick ?: {},
    ) : this(title, AlertDialogMessage.Text(message), confirmButton, dismissButton, onBack)
}

sealed interface AlertDialogMessage {

    class Text(@param:StringRes val text: Int) : AlertDialogMessage

    /** The [quantity] is also the only format argument of the plural. */
    class Plural(@param:PluralsRes val plural: Int, val quantity: Int) : AlertDialogMessage
}

class AlertDialogButton(
    @param:StringRes val text: Int,
    val onClick: () -> Unit = {},
)
