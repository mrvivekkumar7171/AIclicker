package com.thesoftmax.aiclicker.feature.backup.ui.importing

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp

import com.thesoftmax.aiclicker.core.common.backup.model.ImportStatus
import com.thesoftmax.aiclicker.core.common.backup.model.ScenarioKey
import com.thesoftmax.aiclicker.core.common.designsystem.components.scenario.ScenarioTypeAvatar
import com.thesoftmax.aiclicker.core.common.designsystem.preview.ComponentPreviews
import com.thesoftmax.aiclicker.core.common.designsystem.theme.AiClickerTheme
import com.thesoftmax.aiclicker.feature.backup.R
import com.thesoftmax.aiclicker.feature.backup.ui.common.BackupListRowSpacing
import com.thesoftmax.aiclicker.feature.backup.ui.common.backupListRowShape

/**
 * A selected scenario during and after the import: `[type avatar] name and screen size label [status]`.
 *
 * @param isFirst true for the first row of the list, its top corners are rounded.
 * @param isLast true for the last row of the list, its bottom corners are rounded.
 */
@Composable
internal fun ImportProgressRow(
    row: ImportStatusRow,
    isFirst: Boolean,
    isLast: Boolean,
    modifier: Modifier = Modifier,
) {
    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = backupListRowShape(isFirst, isLast),
        color = MaterialTheme.colorScheme.surfaceContainer,
    ) {
        Row(
            modifier = Modifier
                .heightIn(min = RowMinHeight)
                .padding(horizontal = AiClickerTheme.spacing.l),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(AiClickerTheme.spacing.l),
        ) {
            ScenarioTypeAvatar(isSmart = row.isSmart, isEmpty = false)
            Column(
                modifier = Modifier
                    .weight(1f)
                    .padding(vertical = AiClickerTheme.spacing.s),
                verticalArrangement = Arrangement.spacedBy(2.dp),
            ) {
                Text(
                    text = row.name,
                    style = MaterialTheme.typography.bodyLarge,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
                if (row.screenSizeMismatch) ScreenSizeMismatchLabel()
            }
            ImportStatusText(status = row.status)
        }
    }
}

/** "Waiting", "Importing…", "✓ Imported" or "Not imported". */
@Composable
private fun ImportStatusText(status: ImportStatus) {
    val (textRes, color) = when (status) {
        ImportStatus.WAITING -> R.string.backup_import_status_waiting to MaterialTheme.colorScheme.onSurfaceVariant
        ImportStatus.IMPORTING -> R.string.backup_import_status_importing to MaterialTheme.colorScheme.onSurfaceVariant
        ImportStatus.IMPORTED -> R.string.backup_import_status_imported to MaterialTheme.colorScheme.primary
        ImportStatus.FAILED -> R.string.backup_import_status_failed to MaterialTheme.colorScheme.error
    }

    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(6.dp),
    ) {
        if (status == ImportStatus.IMPORTED) {
            Icon(
                painter = painterResource(R.drawable.backup_ic_check),
                contentDescription = null,
                modifier = Modifier.size(StatusIconSize),
                tint = color,
            )
        }
        Text(text = stringResource(textRes), style = MaterialTheme.typography.bodyMedium, color = color)
    }
}

private val RowMinHeight = 60.dp
private val StatusIconSize = 18.dp

@ComponentPreviews
@Composable
private fun ImportProgressRowPreview() {
    AiClickerTheme(dynamicColor = false) {
        Surface {
            Column(
                modifier = Modifier.padding(AiClickerTheme.spacing.l),
                verticalArrangement = Arrangement.spacedBy(BackupListRowSpacing),
            ) {
                val rows = previewImportRows(ImportStatus.IMPORTED, ImportStatus.IMPORTING, ImportStatus.WAITING) +
                        ImportStatusRow(ScenarioKey(ScenarioKey.Type.SMART, 4), "Raid", ImportStatus.FAILED, false)
                rows.forEachIndexed { index, row ->
                    ImportProgressRow(row = row, isFirst = index == 0, isLast = index == rows.lastIndex)
                }
            }
        }
    }
}

internal fun previewImportRows(
    vararg statuses: ImportStatus,
    screenSizeMismatch: Boolean = false,
): List<ImportStatusRow> = listOf(
    ImportStatusRow(ScenarioKey(ScenarioKey.Type.SMART, 1), "Auto quest", statuses[0], screenSizeMismatch),
    ImportStatusRow(ScenarioKey(ScenarioKey.Type.SMART, 2), "Farm loop", statuses[1], false),
    ImportStatusRow(ScenarioKey(ScenarioKey.Type.DUMB, 3), "Fishing", statuses[2], false),
)
