package com.thesoftmax.aiclicker.feature.overlay.config.smart.ui.event

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

import com.thesoftmax.aiclicker.core.common.designsystem.preview.ComponentPreviews
import com.thesoftmax.aiclicker.core.common.designsystem.theme.KlickrTheme

/** A section of the event dialog, outlined with [color] and with a header of the same color. */
@Composable
internal fun EventSectionCard(
    title: String,
    color: Color,
    modifier: Modifier = Modifier,
    content: @Composable ColumnScope.() -> Unit,
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        colors = CardDefaults.elevatedCardColors(),
        elevation = CardDefaults.elevatedCardElevation(),
        border = BorderStroke(EventSectionBorderWidth, color),
    ) {
        Text(
            text = title,
            modifier = Modifier
                .fillMaxWidth()
                .background(color)
                .padding(vertical = KlickrTheme.spacing.xs),
            color = EventSectionTitleColor,
            style = KlickrTheme.typography.eventCardTitle,
        )

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = KlickrTheme.spacing.l, vertical = KlickrTheme.spacing.s),
            content = content,
        )
    }
}

private val EventSectionBorderWidth = 2.dp
private val EventSectionTitleColor = Color.White

@ComponentPreviews
@Composable
private fun EventSectionCardPreview() {
    KlickrTheme(dynamicColor = false) {
        Surface {
            Column(
                modifier = Modifier.padding(KlickrTheme.spacing.l),
                verticalArrangement = Arrangement.spacedBy(KlickrTheme.spacing.l),
            ) {
                EventSectionCard(title = "Conditions", color = KlickrTheme.colors.eventConditions) {
                    Text("Conditions content")
                }
                EventSectionCard(title = "Actions", color = KlickrTheme.colors.eventActions) {
                    Text("Actions content")
                }
                EventSectionCard(title = "State", color = KlickrTheme.colors.eventState) {
                    Text("State content")
                }
            }
        }
    }
}
