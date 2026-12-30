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
    AiClickerTheme(dynamicColor = false) {
        Surface {
            Column(
                modifier = Modifier.padding(AiClickerTheme.spacing.l),
                verticalArrangement = Arrangement.spacedBy(AiClickerTheme.spacing.s),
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
                    AiClickerTheme.colors.eventConditions,
                    AiClickerTheme.colors.eventActions,
                    AiClickerTheme.colors.eventState,
                    AiClickerTheme.colors.eventTest,
                ))

                Text("Typography", style = MaterialTheme.typography.titleMedium)
                Text("Top bar title", style = AiClickerTheme.typography.topBarTitle)
                Text("Card title", style = AiClickerTheme.typography.cardTitle)
                Text("List item title", style = AiClickerTheme.typography.listItemTitle)
                Text("List item description", style = AiClickerTheme.typography.listItemDescription)
                Text("Field title", style = AiClickerTheme.typography.fieldTitle)
                Text("Field description", style = AiClickerTheme.typography.fieldDescription)
                Text("Empty title", style = AiClickerTheme.typography.emptyTitle)
                Text("Empty description", style = AiClickerTheme.typography.emptyDescription)

                Text("Overlay", style = MaterialTheme.typography.titleMedium)
                Row(
                    modifier = Modifier
                        .background(AiClickerTheme.overlay.menuBackground, AiClickerTheme.overlay.menuShape)
                        .padding(AiClickerTheme.spacing.s),
                ) {
                    Text("Overlay text", style = AiClickerTheme.overlay.text)
                }
            }
        }
    }
}

@Composable
private fun Swatches(colors: List<Color>) {
    Row(horizontalArrangement = Arrangement.spacedBy(AiClickerTheme.spacing.xs)) {
        colors.forEach { color ->
            Box(Modifier.size(AiClickerTheme.dimensions.minTouchTarget).background(color, CircleShape))
        }
    }
}
