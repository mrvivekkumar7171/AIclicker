package com.thesoftmax.aiclicker.feature.tutorial.ui.game

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.size
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp

import com.thesoftmax.aiclicker.core.common.designsystem.preview.ComponentPreviews
import com.thesoftmax.aiclicker.core.common.designsystem.theme.KlickrTheme
import com.thesoftmax.aiclicker.feature.tutorial.R

/**
 * Shown once a tutorial game is won.
 *
 * @param onKeepPlaying called when the dialog is dismissed, to stay on the game.
 * @param onClose called to leave the game.
 */
@Composable
internal fun TutorialGameCompletedDialog(
    onKeepPlaying: () -> Unit,
    onClose: () -> Unit,
) {
    AlertDialog(
        onDismissRequest = onKeepPlaying,
        confirmButton = {
            TextButton(onClick = onClose) {
                Text(text = stringResource(R.string.button_tutorial_completed_close))
            }
        },
        dismissButton = {
            OutlinedButton(onClick = onKeepPlaying) {
                Text(text = stringResource(R.string.button_tutorial_completed_keep_playing))
            }
        },
        icon = {
            Image(
                painter = painterResource(R.drawable.ic_tutorial_completed),
                contentDescription = null,
                modifier = Modifier.size(COMPLETED_ICON_SIZE),
            )
        },
        title = { Text(text = stringResource(R.string.dialog_title_tutorial_completed)) },
        text = {
            Text(
                text = stringResource(R.string.message_tutorial_completed),
                textAlign = TextAlign.Center,
            )
        },
    )
}

private val COMPLETED_ICON_SIZE = 64.dp

@ComponentPreviews
@Composable
private fun TutorialGameCompletedDialogPreview() {
    KlickrTheme(dynamicColor = false) {
        Surface {
            TutorialGameCompletedDialog(onKeepPlaying = {}, onClose = {})
        }
    }
}
