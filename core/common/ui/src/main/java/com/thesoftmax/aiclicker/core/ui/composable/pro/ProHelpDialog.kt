package com.thesoftmax.aiclicker.core.ui.composable.pro

import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource

import com.thesoftmax.aiclicker.core.common.designsystem.preview.ComponentPreviews
import com.thesoftmax.aiclicker.core.common.designsystem.theme.AiClickerTheme
import com.thesoftmax.aiclicker.core.ui.R

/**
 * Explains how to get a purchase delivered by reinstalling the app with the Google account used for the purchase.
 * Its confirm button opens the Google Play web listing of the app, then dismisses the dialog.
 */
@Composable
fun ProHelpDialog(
    onDismiss: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val context = LocalContext.current

    AlertDialog(
        onDismissRequest = onDismiss,
        modifier = modifier,
        title = { Text(stringResource(R.string.dialog_title_pro_help)) },
        text = {
            Text(
                text = stringResource(R.string.message_pro_help),
                modifier = Modifier.verticalScroll(rememberScrollState()),
            )
        },
        confirmButton = {
            TextButton(
                onClick = {
                    onDismiss()
                    context.openPlayStoreWebListing()
                },
            ) {
                Text(stringResource(R.string.button_pro_help_open_play))
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text(stringResource(android.R.string.cancel)) }
        },
    )
}

@ComponentPreviews
@Composable
private fun ProHelpDialogPreview() {
    AiClickerTheme(dynamicColor = false) {
        ProHelpDialog(onDismiss = {})
    }
}
