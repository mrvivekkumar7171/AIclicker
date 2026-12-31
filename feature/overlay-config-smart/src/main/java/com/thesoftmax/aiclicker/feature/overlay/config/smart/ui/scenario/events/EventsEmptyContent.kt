package com.thesoftmax.aiclicker.feature.overlay.config.smart.ui.scenario.events

import androidx.annotation.DrawableRes
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp

import com.thesoftmax.aiclicker.core.common.designsystem.preview.ComponentPreviews
import com.thesoftmax.aiclicker.core.common.designsystem.theme.AiClickerTheme
import com.thesoftmax.aiclicker.core.common.designsystem.theme.LocalShowDescriptions
import com.thesoftmax.aiclicker.feature.overlay.config.smart.R

/**
 * Displayed instead of the groups or the events lists when they are empty: an icon in a circle, a title and a
 * description, stacked or side by side.
 *
 * @param isHorizontal true to display the icon next to the texts, when there is not enough height to stack them.
 */
@Composable
internal fun EventsEmptyContent(
    @DrawableRes icon: Int,
    title: String,
    description: String,
    modifier: Modifier = Modifier,
    isHorizontal: Boolean = false,
) {
    val textAlign = if (isHorizontal) TextAlign.Start else TextAlign.Center
    val texts: @Composable () -> Unit = {
        Text(
            text = title,
            style = AiClickerTheme.typography.emptyTitle,
            color = MaterialTheme.colorScheme.onSurface,
            textAlign = textAlign,
        )
        if (LocalShowDescriptions.current) {
            Text(
                text = description,
                modifier = Modifier.padding(top = AiClickerTheme.spacing.s),
                style = AiClickerTheme.typography.emptyDescription,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                textAlign = textAlign,
            )
        }
    }

    if (isHorizontal) {
        Row(
            modifier = modifier.padding(AiClickerTheme.spacing.xl),
            horizontalArrangement = Arrangement.spacedBy(AiClickerTheme.spacing.xl),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            EmptyIcon(icon)
            Column { texts() }
        }
    } else {
        Column(
            modifier = modifier.padding(horizontal = AiClickerTheme.spacing.xl, vertical = AiClickerTheme.spacing.xxl),
            verticalArrangement = Arrangement.spacedBy(AiClickerTheme.spacing.l),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            EmptyIcon(icon)
            Column(horizontalAlignment = Alignment.CenterHorizontally) { texts() }
        }
    }
}

@Composable
private fun EmptyIcon(@DrawableRes icon: Int) {
    Box(
        modifier = Modifier
            .size(EmptyIconContainerSize)
            .background(color = MaterialTheme.colorScheme.surfaceContainerHigh, shape = CircleShape),
        contentAlignment = Alignment.Center,
    ) {
        Icon(
            painter = painterResource(icon),
            contentDescription = null,
            modifier = Modifier.size(EmptyIconSize),
            tint = MaterialTheme.colorScheme.primary,
        )
    }
}

private val EmptyIconContainerSize = 80.dp
private val EmptyIconSize = 32.dp

@ComponentPreviews
@Composable
private fun EventsEmptyContentPreview() {
    AiClickerTheme(dynamicColor = false) {
        Surface {
            Column {
                EventsEmptyContent(
                    icon = R.drawable.ic_event_group_add,
                    title = "No event groups",
                    description = "Create a group with the + button to start adding events to this scenario.",
                )
                HorizontalDivider()
                EventsEmptyContent(
                    icon = R.drawable.ic_folder_open,
                    title = "No events in this scenario",
                    description = "A scenario needs at least one event to be executed.",
                    isHorizontal = true,
                )
            }
        }
    }
}
