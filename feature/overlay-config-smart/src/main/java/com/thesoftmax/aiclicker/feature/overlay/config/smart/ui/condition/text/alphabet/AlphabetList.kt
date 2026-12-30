package com.thesoftmax.aiclicker.feature.overlay.config.smart.ui.condition.text.alphabet


import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp

import com.thesoftmax.aiclicker.code.smart.detectionmodels.text.domain.OCRAlphabet
import com.thesoftmax.aiclicker.core.common.designsystem.components.cards.ContentCard
import com.thesoftmax.aiclicker.core.common.designsystem.components.lists.BoundedSizeGridCells
import com.thesoftmax.aiclicker.core.common.designsystem.preview.ComponentPreviews
import com.thesoftmax.aiclicker.core.common.designsystem.theme.AiClickerTheme
import com.thesoftmax.aiclicker.feature.overlay.config.smart.R

/**
 * The alphabets of the [AlphabetActivity] sheets, below a card explaining why they should be downloaded.
 *
 * @param alphabets the alphabets to display, null while they are loading. The header isn't shown when empty.
 */
@Composable
internal fun AlphabetList(
    header: String,
    alphabets: List<AlphabetModelUiState>?,
    onAlphabetClicked: (OCRAlphabet) -> Unit,
    modifier: Modifier = Modifier,
) {
    if (alphabets == null) {
        Box(modifier = modifier.fillMaxWidth().padding(AiClickerTheme.spacing.xxl)) {
            CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
        }
        return
    }

    LazyVerticalGrid(
        columns = BoundedSizeGridCells(minSize = AlphabetItemMinWidth, maxSize = AlphabetItemMaxWidth),
        modifier = modifier.fillMaxWidth(),
        contentPadding = PaddingValues(AiClickerTheme.spacing.l),
        verticalArrangement = Arrangement.spacedBy(AiClickerTheme.spacing.m),
        horizontalArrangement = Arrangement.spacedBy(AiClickerTheme.spacing.m),
    ) {
        if (alphabets.isNotEmpty()) {
            item(key = HEADER_KEY, span = { GridItemSpan(maxLineSpan) }) {
                ContentCard(modifier = Modifier.fillMaxWidth()) {
                    Text(
                        text = header,
                        modifier = Modifier.fillMaxWidth().padding(vertical = AiClickerTheme.spacing.s),
                        style = MaterialTheme.typography.bodyLarge,
                        textAlign = TextAlign.Center,
                    )
                }
            }
        }

        items(items = alphabets, key = { it.alphabet }) { item ->
            AlphabetListItem(
                item = item,
                onClick = { onAlphabetClicked(item.alphabet) },
                modifier = Modifier.animateItem(),
            )
        }
    }
}

private const val HEADER_KEY = "header"

private val AlphabetItemMinWidth = 240.dp
private val AlphabetItemMaxWidth = 360.dp

@ComponentPreviews
@Composable
private fun AlphabetListPreview() {
    AiClickerTheme(dynamicColor = false) {
        Surface {
            AlphabetList(
                header = "In order to run this scenario, you need to download the following alphabet models.",
                alphabets = listOf(
                    AlphabetModelUiState(
                        alphabet = OCRAlphabet.LATIN,
                        name = R.string.item_alphabet_name_latin,
                        description = R.string.item_alphabet_name_latin_desc,
                        state = AlphabetModelState.Installed,
                    ),
                    AlphabetModelUiState(
                        alphabet = OCRAlphabet.KOREAN,
                        name = R.string.item_alphabet_name_korean,
                        description = R.string.item_alphabet_name_korean_desc,
                        state = AlphabetModelState.Downloadable,
                    ),
                ),
                onAlphabetClicked = {},
            )
        }
    }
}
