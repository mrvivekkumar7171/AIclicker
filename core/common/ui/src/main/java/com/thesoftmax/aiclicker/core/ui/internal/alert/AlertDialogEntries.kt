package com.thesoftmax.aiclicker.core.ui.internal.alert

import androidx.activity.compose.BackHandler
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.pluralStringResource
import androidx.compose.ui.res.stringResource
import androidx.lifecycle.compose.dropUnlessResumed

import com.thesoftmax.aiclicker.core.common.designsystem.components.dialogs.AlertDialogContent
import com.thesoftmax.aiclicker.core.common.overlays.navigation.OverlayBackStack
import com.thesoftmax.aiclicker.core.common.overlays.navigation.OverlayEntries
import com.thesoftmax.aiclicker.core.common.overlays.navigation.OverlayEntriesBuilder
import com.thesoftmax.aiclicker.core.common.overlays.navigation.entry
import com.thesoftmax.aiclicker.core.ui.navigation.AlertDialogButton
import com.thesoftmax.aiclicker.core.ui.navigation.AlertDialogDestination
import com.thesoftmax.aiclicker.core.ui.navigation.AlertDialogMessage

import javax.inject.Inject

internal class AlertDialogEntries @Inject constructor(
    private val backStack: OverlayBackStack,
) : OverlayEntries {

    override fun OverlayEntriesBuilder.register() {
        entry<AlertDialogDestination> { destination ->
            BackHandler { closeAlert(destination.onBack) }

            AlertDialogContent(
                title = stringResource(destination.title),
                text = when (val message = destination.message) {
                    is AlertDialogMessage.Text -> stringResource(message.text)
                    is AlertDialogMessage.Plural -> pluralStringResource(message.plural, message.quantity, message.quantity)
                },
                confirmButton = { AlertButton(destination.confirmButton) },
                dismissButton = destination.dismissButton?.let { button -> { AlertButton(button) } },
            )
        }
    }

    @Composable
    private fun AlertButton(button: AlertDialogButton) {
        TextButton(onClick = dropUnlessResumed { closeAlert(button.onClick) }) {
            Text(text = stringResource(button.text))
        }
    }

    /** Only called while the alert is RESUMED: it is the top of the back stack. */
    private fun closeAlert(action: () -> Unit) {
        backStack.pop()
        action()
    }
}
