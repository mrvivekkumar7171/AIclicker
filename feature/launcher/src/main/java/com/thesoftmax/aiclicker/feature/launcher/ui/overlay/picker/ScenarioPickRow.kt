package com.thesoftmax.aiclicker.feature.launcher.ui.overlay.picker

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.selected
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp

import com.thesoftmax.aiclicker.core.common.designsystem.preview.ComponentPreviews
import com.thesoftmax.aiclicker.core.common.designsystem.theme.AiClickerTheme
import com.thesoftmax.aiclicker.core.common.designsystem.theme.colors.selectedRowContainer
import com.thesoftmax.aiclicker.feature.launcher.R
import com.thesoftmax.aiclicker.feature.launcher.ui.scenarios.list.items.ScenarioRowHeader
import com.thesoftmax.aiclicker.feature.launcher.ui.scenarios.list.items.ScenarioRowPosition
import com.thesoftmax.aiclicker.feature.launcher.ui.scenarios.list.items.previewDumbScenarioItem
import com.thesoftmax.aiclicker.feature.launcher.ui.scenarios.list.items.previewSmartScenarioItem
import com.thesoftmax.aiclicker.feature.launcher.ui.scenarios.list.items.scenarioRowShape
import com.thesoftmax.aiclicker.feature.launcher.ui.scenarios.list.model.ScenarioListUiState.Item.ScenarioItem

/**
 * Row of a scenario in the overlay scenario picker: the header of the launcher row, without details.
 * The current scenario is highlighted, with a check mark.
 *
 * @param position the position of the row in its column.
 */
@Composable
internal fun ScenarioPickRow(
    item: ScenarioItem,
    position: ScenarioRowPosition,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val rowColor =
        if (item.highlighted) MaterialTheme.colorScheme.selectedRowContainer
        else MaterialTheme.colorScheme.surfaceContainer

    Surface(
        modifier = modifier.semantics { selected = item.highlighted },
        shape = scenarioRowShape(position),
        color = rowColor,
        contentColor = MaterialTheme.colorScheme.onSurface,
    ) {
        ScenarioRowHeader(
            item = item,
            rowColor = rowColor,
            onClick = onClick,
            onClickLabel = stringResource(R.string.content_desc_pick_scenario, item.displayName),
        ) {
            if (item.highlighted) {
                Icon(
                    painter = painterResource(R.drawable.ds_ic_confirm),
                    contentDescription = stringResource(R.string.content_desc_current_scenario),
                    modifier = Modifier
                        .size(AiClickerTheme.dimensions.minTouchTarget)
                        .wrapContentSize(),
                    tint = MaterialTheme.colorScheme.primary,
                )
            }
        }
    }
}

@ComponentPreviews
@Composable
private fun ScenarioPickRowPreview() {
    AiClickerTheme(dynamicColor = false) {
        Surface {
            Column(
                modifier = Modifier.padding(AiClickerTheme.spacing.l),
                verticalArrangement = Arrangement.spacedBy(3.dp),
            ) {
                val items = listOf(
                    previewSmartScenarioItem(id = 1, tileSlot = 1, highlighted = true),
                    previewDumbScenarioItem(id = 2),
                    previewSmartScenarioItem(id = 3, name = "Auto-collect farm", lastStart = null, startCount = 0),
                )
                items.forEachIndexed { index, item ->
                    ScenarioPickRow(
                        item = item,
                        position = ScenarioRowPosition(isFirst = index == 0, isLast = index == items.lastIndex),
                        onClick = {},
                        modifier = Modifier.fillMaxWidth(),
                    )
                }
            }
        }
    }
}
