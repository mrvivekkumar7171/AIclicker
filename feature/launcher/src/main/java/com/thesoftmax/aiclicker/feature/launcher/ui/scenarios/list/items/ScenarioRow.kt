package com.thesoftmax.aiclicker.feature.launcher.ui.scenarios.list.items

import androidx.annotation.DrawableRes
import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp

import com.thesoftmax.aiclicker.core.common.designsystem.preview.ComponentPreviews
import com.thesoftmax.aiclicker.core.common.designsystem.theme.AiClickerTheme
import com.thesoftmax.aiclicker.core.common.designsystem.theme.colors.selectedRowContainer
import com.thesoftmax.aiclicker.feature.launcher.R
import com.thesoftmax.aiclicker.feature.launcher.ui.scenarios.list.model.ScenarioListUiState.Item.ScenarioItem

@OptIn(ExperimentalMaterial3Api::class)
@Composable
internal fun ScenarioRow(
    item: ScenarioItem,
    position: ScenarioRowPosition,
    onStartClick: () -> Unit,
    onRenameClick: () -> Unit,
    onCopyClick: () -> Unit,
    onTileClick: () -> Unit,
    onDeleteClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    var showOptionsSheet by remember { mutableStateOf(false) }

    val rowColor by animateColorAsState(
        when {
            item.highlighted -> MaterialTheme.colorScheme.selectedRowContainer
            else -> MaterialTheme.colorScheme.surfaceContainer
        }
    )

    Surface(
        modifier = modifier,
        shape = scenarioRowShape(position),
        color = rowColor,
        contentColor = MaterialTheme.colorScheme.onSurface,
    ) {
        ScenarioRowHeader(
            item = item,
            rowColor = rowColor,
            onClick = onStartClick,
            onClickLabel = stringResource(R.string.content_desc_start_scenario, item.displayName),
            onLongClick = { showOptionsSheet = true },
        )
    }

    if (showOptionsSheet) {
        ModalBottomSheet(onDismissRequest = { showOptionsSheet = false }) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = AiClickerTheme.spacing.l),
            ) {
                Text(
                    text = item.displayName,
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurface,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier.padding(
                        horizontal = AiClickerTheme.spacing.xl,
                        vertical = AiClickerTheme.spacing.s,
                    ),
                )
                ScenarioOptionSheetItem(
                    icon = R.drawable.ic_edit,
                    text = stringResource(R.string.button_scenario_rename),
                    onClick = {
                        showOptionsSheet = false
                        onRenameClick()
                    },
                )
                ScenarioOptionSheetItem(
                    icon = R.drawable.ds_ic_copy,
                    text = stringResource(R.string.button_scenario_copy),
                    onClick = {
                        showOptionsSheet = false
                        onCopyClick()
                    },
                )
                val isTileScenario = item.tileSlot != null
                ScenarioOptionSheetItem(
                    icon = if (isTileScenario) R.drawable.ic_toggle_on else R.drawable.ic_toggle_off,
                    text = stringResource(R.string.button_scenario_tile),
                    iconColor = if (isTileScenario) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurface,
                    onClick = {
                        showOptionsSheet = false
                        onTileClick()
                    },
                )
                ScenarioOptionSheetItem(
                    icon = R.drawable.ds_ic_delete,
                    text = stringResource(R.string.button_scenario_delete),
                    iconColor = MaterialTheme.colorScheme.error,
                    textColor = MaterialTheme.colorScheme.error,
                    onClick = {
                        showOptionsSheet = false
                        onDeleteClick()
                    },
                )
            }
        }
    }
}

@Composable
private fun ScenarioOptionSheetItem(
    @DrawableRes icon: Int,
    text: String,
    onClick: () -> Unit,
    iconColor: Color = MaterialTheme.colorScheme.onSurface,
    textColor: Color = MaterialTheme.colorScheme.onSurface,
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .padding(horizontal = AiClickerTheme.spacing.xl, vertical = AiClickerTheme.spacing.m),
        horizontalArrangement = Arrangement.spacedBy(AiClickerTheme.spacing.l),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Icon(
            painter = painterResource(icon),
            contentDescription = null,
            tint = iconColor,
            modifier = Modifier.size(OptionIconSize),
        )
        Text(
            text = text,
            style = MaterialTheme.typography.bodyLarge,
            color = textColor,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
        )
    }
}

private val OptionIconSize = 24.dp

@ComponentPreviews
@Composable
private fun ScenarioRowPreview() {
    AiClickerTheme(dynamicColor = false) {
        Surface {
            Column(
                modifier = Modifier.padding(AiClickerTheme.spacing.l),
                verticalArrangement = Arrangement.spacedBy(3.dp),
            ) {
                val items = listOf(
                    previewSmartScenarioItem(id = 1, tileSlot = 1),
                    previewDumbScenarioItem(id = 2, highlighted = true),
                    previewDumbScenarioItem(id = 3),
                    previewEmptySmartScenarioItem(id = 4),
                )
                items.forEachIndexed { index, item ->
                    ScenarioRow(
                        item = item,
                        position = ScenarioRowPosition(isFirst = index == 0, isLast = index == items.lastIndex),
                        onStartClick = {},
                        onRenameClick = {},
                        onCopyClick = {},
                        onTileClick = {},
                        onDeleteClick = {},
                        modifier = Modifier.fillMaxWidth(),
                    )
                }
            }
        }
    }
}
