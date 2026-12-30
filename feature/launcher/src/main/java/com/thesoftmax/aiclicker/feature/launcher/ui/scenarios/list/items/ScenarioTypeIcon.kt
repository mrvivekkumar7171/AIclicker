package com.thesoftmax.aiclicker.feature.launcher.ui.scenarios.list.items

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.unit.dp

import com.thesoftmax.aiclicker.core.common.designsystem.components.scenario.ScenarioTypeAvatar
import com.thesoftmax.aiclicker.core.common.designsystem.preview.ComponentPreviews
import com.thesoftmax.aiclicker.core.common.designsystem.theme.AiClickerTheme
import com.thesoftmax.aiclicker.feature.launcher.R
import com.thesoftmax.aiclicker.feature.launcher.ui.scenarios.list.model.ScenarioListUiState.Item.ScenarioItem

/**
 * Icon for the type of a scenario, dashed when it is empty.
 *
 * @param rowColor the color behind the icon, used for the ring around the badge.
 * @param tileSlot the Quick Settings tile slot shown in a badge, null for no badge.
 */
@Composable
internal fun ScenarioTypeIcon(
    item: ScenarioItem,
    rowColor: Color,
    tileSlot: Int?,
    modifier: Modifier = Modifier,
) {
    ScenarioTypeAvatar(
        isSmart = item is ScenarioItem.Smart,
        isEmpty = item.isEmpty,
        modifier = modifier,
        badge = tileSlot?.let { slot -> { TileBadge(slot = slot, rowColor = rowColor) } },
    )
}

@Composable
private fun TileBadge(slot: Int, rowColor: Color, modifier: Modifier = Modifier) {
    val contentDescription = stringResource(R.string.content_desc_tile_slot, slot)

    Box(
        modifier = modifier
            .background(rowColor, CircleShape)
            .padding(BadgeRingWidth)
            .size(BadgeSize)
            .background(MaterialTheme.colorScheme.primary, CircleShape)
            .clearAndSetSemantics { this.contentDescription = contentDescription },
        contentAlignment = Alignment.Center,
    ) {
        Text(
            text = slot.toString(),
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onPrimary,
            maxLines = 1,
        )
    }
}

private val BadgeSize = 20.dp
private val BadgeRingWidth = 2.dp

@ComponentPreviews
@Composable
private fun ScenarioTypeIconPreview() {
    AiClickerTheme(dynamicColor = false) {
        Surface {
            Row(
                modifier = Modifier.padding(AiClickerTheme.spacing.l),
                horizontalArrangement = Arrangement.spacedBy(AiClickerTheme.spacing.l),
            ) {
                val items = listOf(
                    previewSmartScenarioItem(id = 1),
                    previewDumbScenarioItem(id = 2),
                    previewEmptySmartScenarioItem(id = 3),
                    previewEmptyDumbScenarioItem(id = 4),
                )
                items.forEachIndexed { index, item ->
                    ScenarioTypeIcon(
                        item = item,
                        rowColor = MaterialTheme.colorScheme.surface,
                        tileSlot = if (index % 2 == 0) index + 1 else null,
                    )
                }
            }
        }
    }
}
