package com.thesoftmax.aiclicker.core.common.designsystem.components.fields

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderState
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.thesoftmax.aiclicker.core.common.designsystem.components.dividers.HorizontalFieldDivider

import com.thesoftmax.aiclicker.core.common.designsystem.preview.ComponentPreviews
import com.thesoftmax.aiclicker.core.common.designsystem.theme.AiClickerTheme

import kotlin.math.roundToInt


/**
 * Field with a slider selecting an integer value.
 *
 * @param valueLabel formats the value displayed at the end of the title. Null to hide it.
 */
@Composable
fun SliderField(
    title: String,
    value: Float,
    onValueChange: (Float) -> Unit,
    valueRange: ClosedFloatingPointRange<Float>,
    modifier: Modifier = Modifier,
    valueLabel: ((Int) -> String)? = null,
    enabled: Boolean = true,
) {
    Column(modifier = modifier.fillMaxWidth()) {
        Row(
            horizontalArrangement = Arrangement.spacedBy(AiClickerTheme.spacing.xl),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Text(
                text = title,
                modifier = Modifier.weight(1f),
                style = AiClickerTheme.typography.fieldTitle,
                color = MaterialTheme.colorScheme.onSurface,
            )

            if (valueLabel != null) {
                Text(
                    text = valueLabel(value.roundToInt()),
                    style = AiClickerTheme.typography.fieldTitle,
                    color = MaterialTheme.colorScheme.onSurface,
                )
            }
        }

        // No steps to avoid drawing a tick per value on large ranges, the value is rounded instead.
        // Not rememberSliderState: it ignores later value/range changes, but this field is controlled by the caller.
        val sliderState = remember(valueRange) { SliderState(value = value, trackRange = valueRange) }
        sliderState.value = value

        Slider(
            state = sliderState,
            onValueChange = { onValueChange(it.roundToInt().toFloat()) },
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = AiClickerTheme.spacing.s),
            enabled = enabled,
        )
    }
}

@ComponentPreviews
@Composable
private fun SliderFieldPreview() {
    AiClickerTheme(dynamicColor = false) {
        Surface {
            Column(modifier = Modifier.padding(AiClickerTheme.spacing.l)) {
                var threshold by remember { mutableFloatStateOf(4f) }
                SliderField(
                    title = "Slider field",
                    value = threshold,
                    onValueChange = { threshold = it },
                    valueRange = 0f..20f,
                    valueLabel = { "$it %" },
                )
                HorizontalFieldDivider()
                SliderField(
                    title = "Slider field without label",
                    value = 10f,
                    onValueChange = {},
                    valueRange = 0f..20f,
                )
            }
        }
    }
}
