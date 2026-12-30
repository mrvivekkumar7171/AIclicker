package com.thesoftmax.aiclicker.core.ui.errors

import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource

import com.thesoftmax.aiclicker.core.common.designsystem.preview.ComponentPreviews
import com.thesoftmax.aiclicker.core.common.designsystem.theme.AiClickerTheme
import com.thesoftmax.aiclicker.core.ui.R

/**
 * Tells the user that the device does not provide the screen capture permission dialog.
 *
 * @param onDismissed called when the user closes the dialog, with the button or not.
 */
@Composable
fun NoMediaProjectionDialog(onDismissed: () -> Unit) {
    AlertDialog(
        onDismissRequest = onDismissed,
        confirmButton = {
            TextButton(onClick = onDismissed) {
                Text(text = stringResource(android.R.string.ok))
            }
        },
        title = { Text(text = stringResource(R.string.dialog_overlay_title_warning)) },
        text = { Text(text = stringResource(R.string.message_error_screen_capture_permission_dialog_not_found)) },
    )
}

@ComponentPreviews
@Composable
private fun NoMediaProjectionDialogPreview() {
    AiClickerTheme(dynamicColor = false) {
        NoMediaProjectionDialog(onDismissed = {})
    }
}
