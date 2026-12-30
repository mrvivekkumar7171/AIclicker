package com.thesoftmax.aiclicker.feature.backup.ui.export

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarScrollBehavior
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow

import com.thesoftmax.aiclicker.core.common.designsystem.components.buttons.ActionIconButton
import com.thesoftmax.aiclicker.core.common.designsystem.components.text.countText
import com.thesoftmax.aiclicker.core.common.designsystem.preview.ComponentPreviews
import com.thesoftmax.aiclicker.core.common.designsystem.theme.AiClickerTheme
import com.thesoftmax.aiclicker.feature.backup.R

/**
 * Top bar of the export screen.
 * While selecting: `[cancel] N selected [select all]`. Once started: `[close] Export`, close disabled while exporting.
 *
 * @param selection the selection state, null once the export has started.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
internal fun ExportTopBar(
    selection: ExportUiState.Selecting?,
    isCloseEnabled: Boolean,
    onCloseClick: () -> Unit,
    onSelectAllClick: () -> Unit,
    modifier: Modifier = Modifier,
    scrollBehavior: TopAppBarScrollBehavior? = null,
) {
    TopAppBar(
        title = {
            val selectedCount = selection?.selectedCount?.toLong()
            Text(
                text =
                    if (selectedCount != null) countText(R.plurals.backup_export_selected_count, selectedCount)
                    else stringResource(R.string.backup_export_title),
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
        },
        modifier = modifier,
        navigationIcon = {
            ActionIconButton(
                icon = R.drawable.ds_ic_cancel,
                contentDescription = stringResource(
                    if (selection != null) R.string.backup_export_cancel_selection else R.string.backup_close
                ),
                onClick = onCloseClick,
                enabled = isCloseEnabled,
            )
        },
        actions = {
            if (selection != null && selection.items.isNotEmpty()) {
                TextButton(onClick = onSelectAllClick) {
                    Text(
                        text = stringResource(
                            if (selection.isAllSelected) R.string.backup_export_deselect_all
                            else R.string.backup_export_select_all
                        ),
                    )
                }
            }
        },
        scrollBehavior = scrollBehavior,
    )
}

@ComponentPreviews
@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun ExportTopBarPreview() {
    AiClickerTheme(dynamicColor = false) {
        Surface {
            Column(
                modifier = Modifier.padding(vertical = AiClickerTheme.spacing.l),
                verticalArrangement = Arrangement.spacedBy(AiClickerTheme.spacing.l),
            ) {
                ExportTopBar(
                    selection = ExportUiState.Selecting(
                        sortSettings = null,
                        items = listOf(previewSmartExportItem(id = 1, name = "Auto quest", isSelected = true)),
                        hasExportableScenarios = true,
                        selectedCount = 1,
                        sizeEstimateBytes = null,
                    ),
                    isCloseEnabled = true,
                    onCloseClick = {},
                    onSelectAllClick = {},
                )
                ExportTopBar(selection = null, isCloseEnabled = false, onCloseClick = {}, onSelectAllClick = {})
            }
        }
    }
}
