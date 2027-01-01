package com.thesoftmax.aiclicker.feature.overlay.config.smart.ui.action.brief

import android.content.res.Configuration

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp

import com.thesoftmax.aiclicker.core.base.identifier.Identifier
import com.thesoftmax.aiclicker.core.common.designsystem.components.badges.ErrorBadge
import com.thesoftmax.aiclicker.core.common.designsystem.preview.ComponentPreviews
import com.thesoftmax.aiclicker.core.common.designsystem.theme.AiClickerTheme
import com.thesoftmax.aiclicker.feature.overlay.config.smart.R
import com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.model.action.ActionUiItem
import com.thesoftmax.aiclicker.feature.overlay.config.smart.ui.common.brief.briefCardWidth

/**
 * An action in the brief panel, [briefCardWidth] wide and filling the height given to it, centered in its space. Its
 * details are on the side of its icon.
 */
@Composable
internal fun SmartActionBriefCard(
    item: ActionUiItem,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val isLandscape = LocalConfiguration.current.orientation == Configuration.ORIENTATION_LANDSCAPE
    val titleMaxLines = if (isLandscape) 2 else 1

    val cardModifier =
        if (isLandscape) modifier.width(briefCardWidth).fillMaxHeight()
        else modifier.fillMaxWidth().fillMaxHeight()

    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Card(onClick = onClick, modifier = cardModifier) {
            Box(modifier = Modifier.fillMaxSize()) {
                Row(
                    modifier = Modifier
                        .align(Alignment.Center)
                        .fillMaxWidth()
                        .height(IntrinsicSize.Min)
                        .padding(horizontal = AiClickerTheme.spacing.m),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Icon(
                        painter = painterResource(item.icon),
                        contentDescription = null,
                        modifier = Modifier
                            .padding(end = AiClickerTheme.spacing.m)
                            .size(AiClickerTheme.dimensions.dialogChoiceIconSize),
                    )
                    Column(
                        modifier = Modifier.weight(1f).padding(start = AiClickerTheme.spacing.xs),
                        verticalArrangement = Arrangement.spacedBy(AiClickerTheme.spacing.xs),
                    ) {
                        ActionName(name = item.name, maxLines = titleMaxLines)
                        ActionDescription(description = item.description, maxLines = 2)
                    }
                }

                if (item.isInError) {
                    ErrorBadge(modifier = Modifier.align(Alignment.TopEnd).padding(AiClickerTheme.spacing.s))
                }
            }
        }
    }
}

@Composable
private fun ActionName(name: String, maxLines: Int) {
    Text(
        text = name,
        modifier = Modifier.fillMaxWidth(),
        style = AiClickerTheme.typography.cardTitle,
        maxLines = maxLines,
        overflow = TextOverflow.Ellipsis,
    )
}

@Composable
private fun ActionDescription(description: String, maxLines: Int) {
    Text(
        text = description,
        modifier = Modifier.fillMaxWidth(),
        style = MaterialTheme.typography.bodyMedium,
        fontStyle = FontStyle.Italic,
        maxLines = maxLines,
        overflow = TextOverflow.Ellipsis,
    )
}

@ComponentPreviews
@Composable
private fun SmartActionBriefCardPreview() {
    AiClickerTheme(dynamicColor = false) {
        Column(
            modifier = Modifier.width(400.dp).padding(AiClickerTheme.spacing.l),
            verticalArrangement = Arrangement.spacedBy(AiClickerTheme.spacing.s),
        ) {
            PreviewSlot { SmartActionBriefCard(
                item = ActionUiItem(
                    id = Identifier(id = 1L),
                    icon = R.drawable.ic_action_click,
                    name = "Click on reward",
                    description = "Press during 50 ms at a position",
                    isInError = false,
                ),
                onClick = {},
            ) }
            PreviewSlot { SmartActionBriefCard(
                item = ActionUiItem(
                    id = Identifier(id = 2L),
                    icon = R.drawable.ic_action_pause,
                    name = "Wait",
                    description = "Invalid action",
                    isInError = true,
                ),
                onClick = {},
            ) }
        }
    }
}

@Composable
private fun PreviewSlot(content: @Composable () -> Unit) {
    Box(modifier = Modifier.fillMaxWidth().height(80.dp)) { content() }
}
