package com.thesoftmax.aiclicker.feature.backup.ui.importing

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.selection.toggleable
import androidx.compose.material3.Checkbox
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp

import com.thesoftmax.aiclicker.core.common.backup.model.BackupItemStatus
import com.thesoftmax.aiclicker.core.common.backup.model.BackupItemSummary
import com.thesoftmax.aiclicker.core.common.backup.model.ScenarioKey
import com.thesoftmax.aiclicker.core.common.designsystem.components.buttons.ActionIconButton
import com.thesoftmax.aiclicker.core.common.designsystem.components.scenario.ScenarioTypeAvatar
import com.thesoftmax.aiclicker.core.common.designsystem.components.scenario.dumbScenarioSummaryText
import com.thesoftmax.aiclicker.core.common.designsystem.components.scenario.smartScenarioSummaryText
import com.thesoftmax.aiclicker.core.common.designsystem.preview.ComponentPreviews
import com.thesoftmax.aiclicker.core.common.designsystem.theme.AiClickerTheme
import com.thesoftmax.aiclicker.feature.backup.R
import com.thesoftmax.aiclicker.feature.backup.ui.common.BackupListRowSpacing
import com.thesoftmax.aiclicker.feature.backup.ui.common.backupListRowShape

/**
 * A scenario found in the backup: `[type avatar] name, summary and note [rename] [checkbox]`.
 * Importable rows toggle their selection when clicked. The others are greyed, with a note telling why they can't be
 * imported, and no buttons.
 *
 * @param isFirst true for the first row of the list, its top corners are rounded.
 * @param isLast true for the last row of the list, its bottom corners are rounded.
 */
@Composable
internal fun ImportPreviewRow(
    item: ImportPreviewItem,
    isFirst: Boolean,
    isLast: Boolean,
    onClick: () -> Unit,
    onRenameClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val name = item.name ?: stringResource(R.string.backup_import_unnamed)

    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = backupListRowShape(isFirst, isLast),
        color = MaterialTheme.colorScheme.surfaceContainer,
    ) {
        val rowModifier =
            if (item.isImportable) {
                Modifier.toggleable(value = item.isSelected, role = Role.Checkbox, onValueChange = { onClick() })
            } else {
                Modifier.alpha(NOT_IMPORTABLE_ALPHA)
            }

        Row(
            modifier = rowModifier
                .heightIn(min = RowMinHeight)
                .padding(
                    start = AiClickerTheme.spacing.l,
                    end = if (item.isImportable) AiClickerTheme.spacing.xs else AiClickerTheme.spacing.l,
                ),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(AiClickerTheme.spacing.l),
        ) {
            ScenarioTypeAvatar(isSmart = item.isSmart, isEmpty = false)
            Column(
                modifier = Modifier
                    .weight(1f)
                    .padding(vertical = AiClickerTheme.spacing.m),
                verticalArrangement = Arrangement.spacedBy(2.dp),
            ) {
                Text(
                    text = name,
                    style = MaterialTheme.typography.bodyLarge,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
                item.summary?.let { summary ->
                    Text(
                        text = backupItemSummaryText(summary),
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                    )
                }
                ImportPreviewRowNote(item = item, modifier = Modifier.padding(top = 2.dp))
            }

            if (item.isImportable) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    ActionIconButton(
                        icon = R.drawable.backup_ic_edit,
                        contentDescription = stringResource(R.string.backup_import_rename_desc, name),
                        onClick = onRenameClick,
                    )
                    Checkbox(
                        checked = item.isSelected,
                        onCheckedChange = null,
                        modifier = Modifier.padding(AiClickerTheme.spacing.m),
                    )
                }
            }
        }
    }
}

/** The note under the summary: why the scenario can't be imported, or its screen size mismatch. */
@Composable
private fun ImportPreviewRowNote(item: ImportPreviewItem, modifier: Modifier = Modifier) {
    when (item.status) {
        BackupItemStatus.IMPORTABLE ->
            if (item.screenSizeMismatch) ScreenSizeMismatchLabel(modifier = modifier)

        BackupItemStatus.NEWER_VERSION -> ScenarioRowNote(
            icon = R.drawable.backup_ic_error,
            text = stringResource(R.string.backup_import_newer_version),
            color = MaterialTheme.colorScheme.error,
            modifier = modifier,
        )

        BackupItemStatus.DAMAGED -> ScenarioRowNote(
            icon = R.drawable.backup_ic_error,
            text = stringResource(R.string.backup_import_damaged),
            color = MaterialTheme.colorScheme.error,
            modifier = modifier,
        )
    }
}

@Composable
private fun backupItemSummaryText(summary: BackupItemSummary): String =
    when (summary) {
        is BackupItemSummary.Smart -> smartScenarioSummaryText(summary.eventCount, summary.groupCount)
        is BackupItemSummary.Dumb ->
            dumbScenarioSummaryText(summary.actionCount, summary.repeatCount.takeUnless { summary.isRepeatInfinite })
    }

private val RowMinHeight = 72.dp
private const val NOT_IMPORTABLE_ALPHA = 0.6f

@ComponentPreviews
@Composable
private fun ImportPreviewRowPreview() {
    AiClickerTheme(dynamicColor = false) {
        Surface {
            Column(
                modifier = Modifier.padding(AiClickerTheme.spacing.l),
                verticalArrangement = Arrangement.spacedBy(BackupListRowSpacing),
            ) {
                val items = previewImportItems()
                items.forEachIndexed { index, item ->
                    ImportPreviewRow(
                        item = item,
                        isFirst = index == 0,
                        isLast = index == items.lastIndex,
                        onClick = {},
                        onRenameClick = {},
                    )
                }
            }
        }
    }
}

internal fun previewImportItems(): List<ImportPreviewItem> = listOf(
    previewImportItem(1, "Auto quest", BackupItemSummary.Smart(4, 2), screenSizeMismatch = true),
    previewImportItem(2, "Farm loop", BackupItemSummary.Smart(9, 4), isSelected = false),
    previewImportItem(3, "Fishing", BackupItemSummary.Dumb(2, 20, false), isSmart = false),
    previewImportItem(4, "Raid helper", null, status = BackupItemStatus.NEWER_VERSION),
    previewImportItem(5, null, null, status = BackupItemStatus.DAMAGED),
)

private fun previewImportItem(
    id: Long,
    name: String?,
    summary: BackupItemSummary?,
    isSmart: Boolean = true,
    status: BackupItemStatus = BackupItemStatus.IMPORTABLE,
    isSelected: Boolean = status == BackupItemStatus.IMPORTABLE,
    screenSizeMismatch: Boolean = false,
): ImportPreviewItem =
    ImportPreviewItem(
        key = ScenarioKey(if (isSmart) ScenarioKey.Type.SMART else ScenarioKey.Type.DUMB, id),
        name = name,
        summary = summary,
        status = status,
        screenSizeMismatch = screenSizeMismatch,
        isSelected = isSelected,
        isRenamed = false,
    )
