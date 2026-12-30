package com.thesoftmax.aiclicker.feature.backup.ui.common

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp

import com.thesoftmax.aiclicker.core.common.designsystem.preview.ComponentPreviews
import com.thesoftmax.aiclicker.core.common.designsystem.theme.AiClickerTheme

/**
 * Card showing the progress of a backup: title, [detail], progress bar and [footer].
 *
 * @param progress the progress, between 0 and 1. Null for an indeterminate progress.
 * @param progressDescription read by accessibility services for the progress bar.
 */
@Composable
internal fun BackupProgressCard(
    title: String,
    progress: Float?,
    progressDescription: String,
    modifier: Modifier = Modifier,
    detail: String? = null,
    footer: String? = null,
) {
    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.extraLarge,
        color = MaterialTheme.colorScheme.surfaceContainer,
    ) {
        Column(
            modifier = Modifier.padding(BackupCardPadding),
            verticalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            Text(text = title, style = MaterialTheme.typography.titleMedium)
            if (detail != null) {
                Text(
                    text = detail,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }

            val progressModifier = Modifier
                .fillMaxWidth()
                .padding(vertical = AiClickerTheme.spacing.xs)
                .semantics { contentDescription = progressDescription }
            if (progress == null) {
                LinearProgressIndicator(modifier = progressModifier)
            } else {
                val animatedProgress by animateFloatAsState(targetValue = progress.coerceIn(0f, 1f))
                LinearProgressIndicator(progress = { animatedProgress }, modifier = progressModifier)
            }

            if (footer != null) {
                Text(
                    text = footer,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
        }
    }
}

@ComponentPreviews
@Composable
private fun BackupProgressCardPreview() {
    AiClickerTheme(dynamicColor = false) {
        Surface {
            Column(
                modifier = Modifier.padding(AiClickerTheme.spacing.l),
                verticalArrangement = Arrangement.spacedBy(AiClickerTheme.spacing.l),
            ) {
                BackupProgressCard(
                    title = "Exporting...",
                    progress = 0.58f,
                    progressDescription = "Export progress",
                    detail = "Packing condition images · 18 of 31",
                    footer = "3 scenarios · 14 MB",
                )
                BackupProgressCard(title = "Reading backup...", progress = null, progressDescription = "Progress")
            }
        }
    }
}
