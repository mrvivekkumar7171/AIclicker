package com.thesoftmax.aiclicker.feature.overlay.config.smart.ui.condition.text.alphabet


import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource

import com.thesoftmax.aiclicker.code.smart.detectionmodels.text.domain.OCRAlphabet
import com.thesoftmax.aiclicker.core.common.designsystem.components.buttons.ActionIconButton
import com.thesoftmax.aiclicker.core.common.designsystem.components.buttons.IconButtonStyle
import com.thesoftmax.aiclicker.core.common.designsystem.components.cards.ContentCard
import com.thesoftmax.aiclicker.core.common.designsystem.preview.ComponentPreviews
import com.thesoftmax.aiclicker.core.common.designsystem.theme.AiClickerTheme
import com.thesoftmax.aiclicker.feature.overlay.config.smart.R

/** An alphabet in the lists of the [AlphabetActivity]. Clicking it downloads or selects it, depending on its state. */
@Composable
internal fun AlphabetListItem(
    item: AlphabetModelUiState,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val isClickable = item.state is AlphabetModelState.Downloadable || item.state is AlphabetModelState.Selectable

    ContentCard(modifier = modifier.fillMaxWidth(), onClick = if (isClickable) onClick else null) {
        Row(
            horizontalArrangement = Arrangement.spacedBy(AiClickerTheme.spacing.m),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(AiClickerTheme.spacing.xxs),
            ) {
                Text(text = stringResource(item.name), style = AiClickerTheme.typography.listItemTitle)
                Text(
                    text = stringResource(item.description),
                    style = AiClickerTheme.typography.listItemDescription,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }

            Box(
                modifier = Modifier.size(AiClickerTheme.dimensions.minTouchTarget),
                contentAlignment = Alignment.Center,
            ) {
                AlphabetModelStateIndicator(state = item.state, onClick = onClick)
            }
        }
    }
}

@Composable
private fun AlphabetModelStateIndicator(state: AlphabetModelState, onClick: () -> Unit) {
    when (state) {
        AlphabetModelState.Downloadable ->
            ActionIconButton(
                icon = R.drawable.ds_ic_download,
                contentDescription = null,
                onClick = onClick,
                style = IconButtonStyle.FilledTonal,
            )

        is AlphabetModelState.Downloading ->
            Text(text = "${state.progress}%", style = AiClickerTheme.typography.listItemTitle)

        AlphabetModelState.Installed ->
            Icon(painter = painterResource(R.drawable.ds_ic_confirm), contentDescription = null)

        is AlphabetModelState.Selectable ->
            RadioButton(selected = state.selected, onClick = onClick)
    }
}

@ComponentPreviews
@Composable
private fun AlphabetListItemPreview() {
    AiClickerTheme(dynamicColor = false) {
        Surface {
            Column(
                modifier = Modifier.padding(AiClickerTheme.spacing.l),
                verticalArrangement = Arrangement.spacedBy(AiClickerTheme.spacing.m),
            ) {
                listOf(
                    AlphabetModelState.Selectable(selected = true),
                    AlphabetModelState.Selectable(selected = false),
                    AlphabetModelState.Installed,
                    AlphabetModelState.Downloading(progress = 42),
                    AlphabetModelState.Downloadable,
                ).forEach { state ->
                    AlphabetListItem(
                        item = AlphabetModelUiState(
                            alphabet = OCRAlphabet.LATIN,
                            name = R.string.item_alphabet_name_latin,
                            description = R.string.item_alphabet_name_latin_desc,
                            state = state,
                        ),
                        onClick = {},
                    )
                }
            }
        }
    }
}
