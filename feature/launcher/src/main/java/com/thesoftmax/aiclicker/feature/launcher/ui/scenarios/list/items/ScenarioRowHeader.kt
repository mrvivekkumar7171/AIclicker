package com.thesoftmax.aiclicker.feature.launcher.ui.scenarios.list.items

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp

import com.thesoftmax.aiclicker.core.common.designsystem.preview.ComponentPreviews
import com.thesoftmax.aiclicker.core.common.designsystem.theme.AiClickerTheme
import com.thesoftmax.aiclicker.feature.launcher.domain.formatters.scenarioSummaryText
import com.thesoftmax.aiclicker.feature.launcher.ui.scenarios.list.model.ScenarioListUiState.Item.ScenarioItem

@OptIn(ExperimentalFoundationApi::class)
@Composable
internal fun ScenarioRowHeader(
    item: ScenarioItem,
    rowColor: Color,
    onClick: () -> Unit,
    onClickLabel: String,
    modifier: Modifier = Modifier,
    onLongClick: (() -> Unit)? = null,
    trailingContent: (@Composable () -> Unit)? = null,
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .combinedClickable(
                onClickLabel = onClickLabel,
                role = Role.Button,
                onClick = onClick,
                onLongClick = onLongClick,
            )
            .heightIn(min = HeaderMinHeight)
            .padding(
                start = AiClickerTheme.spacing.l,
                end = if (trailingContent != null) AiClickerTheme.spacing.s else AiClickerTheme.spacing.l,
                top = AiClickerTheme.spacing.s,
                bottom = AiClickerTheme.spacing.s,
            ),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        ScenarioTypeIcon(
            item = item,
            rowColor = rowColor,
            tileSlot = item.tileSlot,
        )
        Spacer(Modifier.width(14.dp))
        ScenarioTexts(item = item, modifier = Modifier.weight(1f))
        if (trailingContent != null) {
            Spacer(Modifier.width(AiClickerTheme.spacing.s))
            trailingContent()
        }
    }
}

@Composable
private fun ScenarioTexts(item: ScenarioItem, modifier: Modifier = Modifier) {
    val nameColor = MaterialTheme.colorScheme.onSurface
    val detailsColor = MaterialTheme.colorScheme.onSurfaceVariant

    Column(modifier = modifier, verticalArrangement = Arrangement.spacedBy(1.dp)) {
        SingleLineText(
            text = item.displayName,
            style = MaterialTheme.typography.titleMedium,
            color = nameColor,
        )
        SingleLineText(
            text = scenarioSummaryText(item),
            style = MaterialTheme.typography.bodyMedium,
            color = detailsColor,
        )
    }
}

@Composable
private fun SingleLineText(
    text: String,
    style: TextStyle,
    color: Color,
    modifier: Modifier = Modifier,
) {
    Text(
        text = text,
        modifier = modifier,
        style = style,
        color = color,
        maxLines = 1,
        overflow = TextOverflow.Ellipsis,
    )
}

private val HeaderMinHeight = 64.dp

@ComponentPreviews
@Composable
private fun ScenarioRowHeaderPreview() {
    AiClickerTheme(dynamicColor = false) {
        Surface(color = MaterialTheme.colorScheme.surfaceContainer) {
            Column {
                val items = listOf(
                    previewSmartScenarioItem(id = 1, tileSlot = 1),
                    previewDumbScenarioItem(id = 2),
                    previewEmptySmartScenarioItem(id = 3),
                    previewEmptyDumbScenarioItem(id = 4),
                )
                items.forEach { item ->
                    ScenarioRowHeader(
                        item = item,
                        rowColor = MaterialTheme.colorScheme.surfaceContainer,
                        onClick = {},
                        onClickLabel = "",
                    )
                }
            }
        }
    }
}
