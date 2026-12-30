package com.thesoftmax.aiclicker.feature.backup.ui.common

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource

import com.thesoftmax.aiclicker.core.common.backup.model.BackupError
import com.thesoftmax.aiclicker.core.common.designsystem.preview.ComponentPreviews
import com.thesoftmax.aiclicker.core.common.designsystem.theme.AiClickerTheme
import com.thesoftmax.aiclicker.feature.backup.R

/** Replaces the progress card when a backup fails: `[error icon] title`, and the [cause] below. */
@Composable
internal fun BackupErrorCard(
    title: String,
    cause: BackupError,
    modifier: Modifier = Modifier,
) {
    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.extraLarge,
        color = MaterialTheme.colorScheme.errorContainer,
        contentColor = MaterialTheme.colorScheme.onErrorContainer,
    ) {
        Row(
            modifier = Modifier.padding(BackupCardPadding),
            horizontalArrangement = Arrangement.spacedBy(AiClickerTheme.spacing.l),
        ) {
            Icon(painter = painterResource(R.drawable.backup_ic_error), contentDescription = null)
            Column(verticalArrangement = Arrangement.spacedBy(AiClickerTheme.spacing.xs)) {
                Text(text = title, style = MaterialTheme.typography.titleMedium)
                Text(text = backupErrorText(cause), style = MaterialTheme.typography.bodyMedium)
            }
        }
    }
}

/** The explanation of a backup [error], for the user. */
@Composable
internal fun backupErrorText(error: BackupError): String =
    stringResource(
        when (error) {
            BackupError.UNREADABLE -> R.string.backup_error_unreadable
            BackupError.NOT_A_BACKUP -> R.string.backup_error_not_a_backup
            BackupError.WRITE_FAILED -> R.string.backup_error_write_failed
            BackupError.NO_SPACE -> R.string.backup_error_no_space
            BackupError.PERMISSION_LOST -> R.string.backup_error_permission_lost
        }
    )

@ComponentPreviews
@Composable
private fun BackupErrorCardPreview() {
    AiClickerTheme(dynamicColor = false) {
        Surface {
            BackupErrorCard(
                title = "Export failed",
                cause = BackupError.NO_SPACE,
                modifier = Modifier.padding(AiClickerTheme.spacing.l),
            )
        }
    }
}
