package com.thesoftmax.aiclicker.core.common.designsystem.components.dividers

import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Surface
import androidx.compose.material3.VerticalDivider
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

import com.thesoftmax.aiclicker.core.common.designsystem.components.cards.ContentCard
import com.thesoftmax.aiclicker.core.common.designsystem.components.fields.SliderField
import com.thesoftmax.aiclicker.core.common.designsystem.preview.ComponentPreviews
import com.thesoftmax.aiclicker.core.common.designsystem.theme.AiClickerTheme


/**
 * Horizontal divider between two stacked fields.
 * It has no horizontal inset: the padding of the [ContentCard] already aligns it with the fields.
 */
@Composable
fun HorizontalFieldDivider(modifier: Modifier = Modifier) {
    HorizontalDivider(modifier = modifier.padding(top = AiClickerTheme.spacing.m, bottom = AiClickerTheme.spacing.s))
}

/**
 * Vertical divider between two fields side by side.
 * It fills the height of its parent, so the parent [Row] must have a bounded height, such as [IntrinsicSize.Min].
 */
@Composable
fun VerticalFieldDivider(modifier: Modifier = Modifier) {
    VerticalDivider(
        modifier = modifier.padding(vertical = AiClickerTheme.spacing.s, horizontal = AiClickerTheme.spacing.l),
    )
}

@ComponentPreviews
@Composable
private fun FieldDividerPreview() {
    AiClickerTheme(dynamicColor = false) {
        Surface {
            ContentCard(modifier = Modifier.padding(AiClickerTheme.spacing.l)) {
                SliderField(title = "First field", value = 4f, onValueChange = {}, valueRange = 0f..20f)
                HorizontalFieldDivider()
                Row(modifier = Modifier.fillMaxWidth().height(IntrinsicSize.Min)) {
                    SliderField(
                        title = "Left",
                        value = 4f,
                        onValueChange = {},
                        valueRange = 0f..20f,
                        modifier = Modifier.weight(1f),
                    )
                    VerticalFieldDivider()
                    SliderField(
                        title = "Right",
                        value = 10f,
                        onValueChange = {},
                        valueRange = 0f..20f,
                        modifier = Modifier.weight(1f),
                    )
                }
            }
        }
    }
}
