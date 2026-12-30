package com.thesoftmax.aiclicker.core.common.designsystem.theme

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import com.thesoftmax.aiclicker.core.common.designsystem.preview.ComponentPreviews

@ComponentPreviews
@Composable
private fun ThemePreview() {
    KlickrTheme(dynamicColor = false) {
        Surface {
            Column(
                modifier = Modifier.padding(KlickrTheme.spacing.l),
                verticalArrangement = Arrangement.spacedBy(KlickrTheme.spacing.s),
            ) {
                Text("Material", style = MaterialTheme.typography.titleMedium)
                Swatches(listOf(
                    MaterialTheme.colorScheme.primary,
                    MaterialTheme.colorScheme.secondary,
                    MaterialTheme.colorScheme.tertiary,
                    MaterialTheme.colorScheme.error,
                    MaterialTheme.colorScheme.surfaceContainerLow,
                ))

                Text("Events", style = MaterialTheme.typography.titleMedium)
                Swatches(listOf(
                    KlickrTheme.colors.eventConditions,
                    KlickrTheme.colors.eventActions,
                    KlickrTheme.colors.eventState,
                    KlickrTheme.colors.eventTest,
                ))

                Text("Typography", style = MaterialTheme.typography.titleMedium)
                Text("Top bar title", style = KlickrTheme.typography.topBarTitle)
                Text("Card title", style = KlickrTheme.typography.cardTitle)
                Text("List item title", style = KlickrTheme.typography.listItemTitle)
                Text("List item description", style = KlickrTheme.typography.listItemDescription)
                Text("Field title", style = KlickrTheme.typography.fieldTitle)
                Text("Field description", style = KlickrTheme.typography.fieldDescription)
                Text("Empty title", style = KlickrTheme.typography.emptyTitle)
                Text("Empty description", style = KlickrTheme.typography.emptyDescription)

                Text("Overlay", style = MaterialTheme.typography.titleMedium)
                Row(
                    modifier = Modifier
                        .background(KlickrTheme.overlay.menuBackground, KlickrTheme.overlay.menuShape)
                        .padding(KlickrTheme.spacing.s),
                ) {
                    Text("Overlay text", style = KlickrTheme.overlay.text)
                }
            }
        }
    }
}

@Composable
private fun Swatches(colors: List<Color>) {
    Row(horizontalArrangement = Arrangement.spacedBy(KlickrTheme.spacing.xs)) {
        colors.forEach { color ->
            Box(Modifier.size(KlickrTheme.dimensions.minTouchTarget).background(color, CircleShape))
        }
    }
}
