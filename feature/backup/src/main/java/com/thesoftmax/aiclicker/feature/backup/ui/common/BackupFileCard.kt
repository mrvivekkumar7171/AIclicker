package com.thesoftmax.aiclicker.feature.backup.ui.common

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp

import com.thesoftmax.aiclicker.core.common.designsystem.preview.ComponentPreviews
import com.thesoftmax.aiclicker.core.common.designsystem.theme.AiClickerTheme
import com.thesoftmax.aiclicker.feature.backup.R

/**
 * A backup file: `[file icon] name and details [action]`.
 *
 * @param details the second line (location, or date and size), hidden when null.
 * @param action displayed at the end of the card, usually a text button.
 */
@Composable
internal fun BackupFileCard(
    name: String,
    details: String?,
    modifier: Modifier = Modifier,
    action: (@Composable () -> Unit)? = null,
) {
    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.large,
        color = MaterialTheme.colorScheme.surfaceContainer,
    ) {
        Row(
            modifier = Modifier
                .heightIn(min = FileCardMinHeight)
                .padding(
                    start = AiClickerTheme.spacing.l,
                    end = if (action == null) AiClickerTheme.spacing.l else AiClickerTheme.spacing.xs,
                    top = AiClickerTheme.spacing.m,
                    bottom = AiClickerTheme.spacing.m,
                ),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(14.dp),
        ) {
            Icon(
                painter = painterResource(R.drawable.backup_ic_file),
                contentDescription = null,
                tint = MaterialTheme.colorScheme.onSurfaceVariant,
            )
            Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                Text(
                    text = name,
                    style = MaterialTheme.typography.bodyLarge,
                    maxLines = 1,
                    overflow = TextOverflow.MiddleEllipsis,
                )
                if (details != null) {
                    Text(
                        text = details,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
            }
            action?.invoke()
        }
    }
}

private val FileCardMinHeight = 56.dp

@ComponentPreviews
@Composable
private fun BackupFileCardPreview() {
    AiClickerTheme(dynamicColor = false) {
        Surface {
            Column(
                modifier = Modifier.padding(AiClickerTheme.spacing.l),
                verticalArrangement = Arrangement.spacedBy(AiClickerTheme.spacing.l),
            ) {
                BackupFileCard(name = "ai_clicker_backup_2026-11-30.zip", details = "Documents › AI Clicker")
                BackupFileCard(name = "ai_clicker_backup_with_a_very_long_name_2026-11-30.zip", details = null)
                BackupFileCard(name = "ai_clicker_backup_2026-11-30.zip", details = "30 Nov 2026 · 14 MB") {
                    TextButton(onClick = {}) { Text("Change") }
                }
            }
        }
    }
}
