package com.thesoftmax.aiclicker.feature.overlay.config.smart.ui.counter.selection

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextOverflow

import com.thesoftmax.aiclicker.core.common.designsystem.components.cards.ContentCard
import com.thesoftmax.aiclicker.core.common.designsystem.components.fields.Chevron
import com.thesoftmax.aiclicker.core.common.designsystem.preview.ComponentPreviews
import com.thesoftmax.aiclicker.core.common.designsystem.theme.AiClickerTheme

/** A counter of the [CounterSelectionDialog]: its name and its starting value. */
@Composable
internal fun CounterSelectionListItem(
    item: CounterSelectionUiItem,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    ContentCard(modifier = modifier.fillMaxWidth(), onClick = onClick) {
        Row(
            horizontalArrangement = Arrangement.spacedBy(AiClickerTheme.spacing.m),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(AiClickerTheme.spacing.xxs),
            ) {
                Text(
                    text = item.counterName,
                    style = AiClickerTheme.typography.listItemTitle,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
                Text(
                    text = item.counterStartingValueDesc,
                    style = AiClickerTheme.typography.listItemDescription,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                )
            }

            Chevron()
        }
    }
}

@ComponentPreviews
@Composable
private fun CounterSelectionListItemPreview() {
    AiClickerTheme(dynamicColor = false) {
        Surface {
            CounterSelectionListItem(
                item = CounterSelectionUiItem(counterName = "Score", counterStartingValueDesc = "Starting value: 0"),
                onClick = {},
                modifier = Modifier.padding(AiClickerTheme.spacing.l),
            )
        }
    }
}
