package com.thesoftmax.aiclicker.feature.overlay.config.smart.ui.common.counter


import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource

import com.thesoftmax.aiclicker.core.base.identifier.Identifier
import com.thesoftmax.aiclicker.core.common.designsystem.components.dividers.HorizontalFieldDivider
import com.thesoftmax.aiclicker.core.common.designsystem.components.fields.SelectorField
import com.thesoftmax.aiclicker.core.common.designsystem.components.text.FieldDescription
import com.thesoftmax.aiclicker.core.common.designsystem.preview.ComponentPreviews
import com.thesoftmax.aiclicker.core.common.designsystem.theme.AiClickerTheme
import com.thesoftmax.aiclicker.core.domain.model.counter.Counter
import com.thesoftmax.aiclicker.feature.overlay.config.smart.R
import com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.formatters.toNaturalDisplayString

/** The selected [counter], in error if there is none, selecting another one when clicked. */
@Composable
internal fun CounterSelectorField(
    counter: Counter?,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    if (counter == null) {
        SelectorField(
            title = stringResource(R.string.field_counter_selection_title_empty),
            onClick = onClick,
            modifier = modifier,
            description = FieldDescription.Single(stringResource(R.string.field_counter_selection_desc_empty)),
            isError = true,
        )
    } else {
        SelectorField(
            title = counter.counterName,
            onClick = onClick,
            modifier = modifier,
            description = FieldDescription.Single(
                stringResource(
                    R.string.field_counter_selection_desc,
                    counter.defaultValue.toNaturalDisplayString(maxFractionDigits = 2),
                )
            ),
        )
    }
}

@ComponentPreviews
@Composable
private fun CounterSelectorFieldPreview() {
    AiClickerTheme(dynamicColor = false) {
        Surface {
            Column(modifier = Modifier.padding(AiClickerTheme.spacing.l)) {
                CounterSelectorField(
                    counter = Counter(counterName = "Score", defaultValue = 10.0, scenarioId = Identifier(id = 1L)),
                    onClick = {},
                )
                HorizontalFieldDivider()
                CounterSelectorField(counter = null, onClick = {})
            }
        }
    }
}
