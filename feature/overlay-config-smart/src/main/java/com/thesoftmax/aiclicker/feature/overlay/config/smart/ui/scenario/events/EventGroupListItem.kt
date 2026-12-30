package com.thesoftmax.aiclicker.feature.overlay.config.smart.ui.scenario.events

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.pluralStringResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow

import com.thesoftmax.aiclicker.core.common.designsystem.preview.ComponentPreviews
import com.thesoftmax.aiclicker.core.common.designsystem.theme.AiClickerTheme
import com.thesoftmax.aiclicker.feature.overlay.config.smart.R

/**
 * An event group of the scenario: its name and a summary of its events.
 *
 * @param description the summary of the group events, see [eventGroupDescription].
 * @param isSelected true to highlight the group, when its events are displayed next to the list.
 * @param showChevron true to display a chevron at the end, when clicking opens the group events in place of the list.
 * @param isReorderable true to display the drag and drop icon at the start.
 * @param trailingContent displayed at the end of the item, after the chevron.
 */
@Composable
internal fun EventGroupListItem(
    name: String,
    description: String,
    haveError: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    isSelected: Boolean = false,
    showChevron: Boolean = false,
    isReorderable: Boolean = true,
    trailingContent: (@Composable () -> Unit)? = null,
) {
    val selectionModifier =
        if (isSelected) Modifier
            .clip(MaterialTheme.shapes.large)
            .background(MaterialTheme.colorScheme.secondaryContainer)
        else Modifier
    val contentColor =
        if (isSelected) MaterialTheme.colorScheme.onSecondaryContainer
        else LocalContentColor.current
    val secondaryContentColor =
        if (isSelected) MaterialTheme.colorScheme.onSecondaryContainer
        else MaterialTheme.colorScheme.onSurfaceVariant

    CompositionLocalProvider(LocalContentColor provides contentColor) {
        Row(
            modifier = modifier
                .fillMaxWidth()
                .heightIn(min = AiClickerTheme.dimensions.itemHeightBig)
                .then(selectionModifier)
                .clickable(onClick = onClick)
                .padding(vertical = AiClickerTheme.spacing.s)
                .padding(end = AiClickerTheme.spacing.l),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            if (isReorderable) {
                Icon(
                    painter = painterResource(R.drawable.ds_ic_drag_handle),
                    contentDescription = stringResource(R.string.content_desc_drag_and_drop),
                    tint = secondaryContentColor,
                    modifier = Modifier.size(AiClickerTheme.dimensions.minTouchTarget).padding(AiClickerTheme.spacing.m),
                )
            } else {
                Spacer(modifier = Modifier.width(AiClickerTheme.spacing.l))
            }

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = name,
                    style = AiClickerTheme.typography.listItemTitle,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
                Text(
                    text = description,
                    style = AiClickerTheme.typography.listItemDescription,
                    color = if (haveError) MaterialTheme.colorScheme.error else secondaryContentColor,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
            }

            if (showChevron) {
                Icon(
                    painter = painterResource(R.drawable.ds_ic_chevron_right),
                    contentDescription = null,
                    tint = secondaryContentColor,
                )
            }

            trailingContent?.invoke()
        }
    }
}

/** The summary of a group: its events count, and if it is enabled on start. */
@Composable
internal fun eventGroupDescription(eventsCount: Int, isEnabledOnStart: Boolean): String {
    val count = pluralStringResource(R.plurals.item_event_group_events_count, eventsCount, eventsCount)
    return stringResource(
        if (isEnabledOnStart) R.string.item_event_group_desc_enabled_on_start
        else R.string.item_event_group_desc_disabled_on_start,
        count,
    )
}

@ComponentPreviews
@Composable
private fun EventGroupListItemPreview() {
    AiClickerTheme(dynamicColor = false) {
        Surface {
            Column {
                EventGroupListItem(
                    name = "Login flow",
                    description = eventGroupDescription(eventsCount = 3, isEnabledOnStart = true),
                    haveError = false,
                    onClick = {},
                    showChevron = true,
                )
                HorizontalDivider()
                EventGroupListItem(
                    name = "Battle loop",
                    description = eventGroupDescription(eventsCount = 6, isEnabledOnStart = false),
                    haveError = false,
                    onClick = {},
                    modifier = Modifier.padding(horizontal = AiClickerTheme.spacing.s),
                    isSelected = true,
                )
                EventGroupListItem(
                    name = "Shop refresh",
                    description = eventGroupDescription(eventsCount = 0, isEnabledOnStart = true),
                    haveError = true,
                    onClick = {},
                )
            }
        }
    }
}
