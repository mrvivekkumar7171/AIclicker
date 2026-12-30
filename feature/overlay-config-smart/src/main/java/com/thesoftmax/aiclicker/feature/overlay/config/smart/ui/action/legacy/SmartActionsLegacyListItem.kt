package com.thesoftmax.aiclicker.feature.overlay.config.smart.ui.action.legacy

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow

import com.thesoftmax.aiclicker.core.base.identifier.Identifier
import com.thesoftmax.aiclicker.core.common.designsystem.preview.ComponentPreviews
import com.thesoftmax.aiclicker.core.common.designsystem.theme.AiClickerTheme
import com.thesoftmax.aiclicker.feature.overlay.config.smart.R
import com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.model.action.ActionUiItem

/**
 * An action of the [SmartActionsLegacyDialog]: the drag and drop icon, its name, its description and its type icon.
 */
@Composable
internal fun SmartActionsLegacyListItem(
    item: ActionUiItem,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .heightIn(min = AiClickerTheme.dimensions.itemHeightBig)
            .clickable(onClick = onClick)
            .padding(end = AiClickerTheme.spacing.l),
        horizontalArrangement = Arrangement.spacedBy(AiClickerTheme.spacing.s),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Icon(
            painter = painterResource(R.drawable.ds_ic_drag_handle),
            contentDescription = stringResource(R.string.content_desc_drag_and_drop),
            tint = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.size(AiClickerTheme.dimensions.minTouchTarget).padding(AiClickerTheme.spacing.m),
        )

        Column(
            modifier = Modifier
                .weight(1f)
                .padding(vertical = AiClickerTheme.spacing.s),
            verticalArrangement = Arrangement.spacedBy(AiClickerTheme.spacing.xxs),
        ) {
            Text(
                text = item.name,
                style = AiClickerTheme.typography.listItemTitle,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
            Text(
                text = item.description,
                style = AiClickerTheme.typography.listItemDescription,
                color =
                    if (item.isInError) MaterialTheme.colorScheme.error
                    else MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
            )
        }

        Icon(
            painter = painterResource(item.icon),
            contentDescription = null,
            tint = if (item.isInError) MaterialTheme.colorScheme.error else LocalContentColor.current,
        )
    }
}

@ComponentPreviews
@Composable
private fun SmartActionsLegacyListItemPreview() {
    AiClickerTheme(dynamicColor = false) {
        Surface {
            Column {
                SmartActionsLegacyListItem(
                    item = previewActionItem(id = 1, name = "Wait for the popup", isInError = false),
                    onClick = {},
                )
                HorizontalDivider()
                SmartActionsLegacyListItem(
                    item = previewActionItem(id = 2, name = "Click on the button", isInError = true),
                    onClick = {},
                )
            }
        }
    }
}

internal fun previewActionItem(id: Long, name: String, isInError: Boolean): ActionUiItem =
    ActionUiItem(
        id = Identifier(id = id),
        icon = if (isInError) R.drawable.ic_action_click else R.drawable.ic_action_pause,
        name = name,
        description = if (isInError) "Invalid action" else "Wait for 1.5 s",
        isInError = isInError,
    )
