package com.thesoftmax.aiclicker.feature.overlay.config.smart.ui.counter.reference

import androidx.annotation.DrawableRes
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextOverflow

import com.thesoftmax.aiclicker.core.common.designsystem.components.cards.ContentCard
import com.thesoftmax.aiclicker.core.common.designsystem.preview.ComponentPreviews
import com.thesoftmax.aiclicker.core.common.designsystem.theme.AiClickerTheme
import com.thesoftmax.aiclicker.feature.overlay.config.smart.R

/** A reference of the [CounterReferenceDialog]: the event, the action or condition in it, and its effect. */
@Composable
internal fun CounterReferenceListItem(
    item: CounterReferenceUiItem,
    modifier: Modifier = Modifier,
) {
    ContentCard(modifier = modifier.fillMaxWidth()) {
        Column(verticalArrangement = Arrangement.spacedBy(AiClickerTheme.spacing.s)) {
            IconText(
                icon = item.eventIconRes,
                text = item.eventName,
                style = AiClickerTheme.typography.listItemTitle,
            )
            IconText(
                icon = item.elementIconRes,
                text = item.elementName,
                style = AiClickerTheme.typography.listItemDescription,
            )
            Text(
                text = item.referenceDesc,
                style = AiClickerTheme.typography.listItemDescription,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
    }
}

@Composable
private fun IconText(@DrawableRes icon: Int, text: String, style: TextStyle) {
    Row(
        horizontalArrangement = Arrangement.spacedBy(AiClickerTheme.spacing.s),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Icon(painter = painterResource(icon), contentDescription = null)
        Text(text = text, style = style, maxLines = 1, overflow = TextOverflow.Ellipsis)
    }
}

@ComponentPreviews
@Composable
private fun CounterReferenceListItemPreview() {
    AiClickerTheme(dynamicColor = false) {
        Surface {
            CounterReferenceListItem(
                item = previewCounterReferenceItem(),
                modifier = Modifier.padding(AiClickerTheme.spacing.l),
            )
        }
    }
}

internal fun previewCounterReferenceItem(
    eventName: String = "First step event",
    elementName: String = "Click on item",
): CounterReferenceUiItem =
    CounterReferenceUiItem(
        elementIconRes = R.drawable.ic_action_click,
        elementName = elementName,
        eventIconRes = R.drawable.ic_screen_event,
        eventName = eventName,
        referenceDesc = "Set to 42",
    )
