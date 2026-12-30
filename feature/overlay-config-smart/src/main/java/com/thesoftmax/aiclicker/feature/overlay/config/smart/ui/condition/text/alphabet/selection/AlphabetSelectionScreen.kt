package com.thesoftmax.aiclicker.feature.overlay.config.smart.ui.condition.text.alphabet.selection

import android.util.Log

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.compose.dropUnlessResumed
import androidx.lifecycle.viewmodel.compose.viewModel

import com.thesoftmax.aiclicker.code.smart.detectionmodels.text.domain.OCRAlphabet
import com.thesoftmax.aiclicker.core.common.designsystem.components.dialogs.DialogScaffold
import com.thesoftmax.aiclicker.core.common.designsystem.preview.ScreenPreviews
import com.thesoftmax.aiclicker.core.common.designsystem.theme.AiClickerTheme
import com.thesoftmax.aiclicker.feature.overlay.config.smart.R
import com.thesoftmax.aiclicker.feature.overlay.config.smart.ui.condition.text.alphabet.AlphabetList
import com.thesoftmax.aiclicker.feature.overlay.config.smart.ui.condition.text.alphabet.AlphabetModelState
import com.thesoftmax.aiclicker.feature.overlay.config.smart.ui.condition.text.alphabet.AlphabetModelUiState

/** Selection of the alphabet of the edited text condition. Closed if there is no condition edited. */
@Composable
internal fun AlphabetSelectionScreen(
    onDismiss: () -> Unit,
    viewModel: AlphabetSelectionViewModel = viewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val currentOnDismiss by rememberUpdatedState(onDismiss)

    LaunchedEffect(viewModel) {
        viewModel.isEditingCondition.collect { isEditingCondition ->
            if (isEditingCondition) return@collect

            Log.e(TAG, "Closing AlphabetSelectionScreen because there is no condition edited")
            currentOnDismiss()
        }
    }

    AlphabetSelectionSheet(
        uiState = uiState,
        onDismissClicked = dropUnlessResumed(block = onDismiss),
        onAlphabetClicked = viewModel::onAlphabetClicked,
    )
}

/** @param uiState the state of the sheet, null while it is loading. */
@Composable
internal fun AlphabetSelectionSheet(
    uiState: AlphabetSelectionUiState?,
    onDismissClicked: () -> Unit,
    onAlphabetClicked: (OCRAlphabet) -> Unit,
    modifier: Modifier = Modifier,
) {
    DialogScaffold(
        title = stringResource(R.string.field_text_detection_alphabet_title),
        onDismissClick = onDismissClicked,
        modifier = modifier,
    ) {
        AlphabetList(
            header = stringResource(R.string.item_alphabet_selection_header),
            alphabets = uiState?.alphabets,
            onAlphabetClicked = onAlphabetClicked,
        )
    }
}

private const val TAG = "AlphabetSelectionScreen"

@ScreenPreviews
@Composable
private fun AlphabetSelectionSheetPreview() {
    AiClickerTheme(dynamicColor = false) {
        AlphabetSelectionSheet(
            uiState = AlphabetSelectionUiState(
                alphabets = listOf(
                    AlphabetModelUiState(
                        alphabet = OCRAlphabet.LATIN,
                        name = R.string.item_alphabet_name_latin,
                        description = R.string.item_alphabet_name_latin_desc,
                        state = AlphabetModelState.Selectable(selected = true),
                    ),
                    AlphabetModelUiState(
                        alphabet = OCRAlphabet.CYRILLIC,
                        name = R.string.item_alphabet_name_cyrillic,
                        description = R.string.item_alphabet_name_cyrillic_desc,
                        state = AlphabetModelState.Selectable(selected = false),
                    ),
                    AlphabetModelUiState(
                        alphabet = OCRAlphabet.JAPANESE,
                        name = R.string.item_alphabet_name_japanese,
                        description = R.string.item_alphabet_name_japanese_desc,
                        state = AlphabetModelState.Downloading(progress = 42),
                    ),
                    AlphabetModelUiState(
                        alphabet = OCRAlphabet.KOREAN,
                        name = R.string.item_alphabet_name_korean,
                        description = R.string.item_alphabet_name_korean_desc,
                        state = AlphabetModelState.Downloadable,
                    ),
                ),
            ),
            onDismissClicked = {},
            onAlphabetClicked = {},
        )
    }
}
