package com.thesoftmax.aiclicker.feature.overlay.config.smart.ui.condition.text.alphabet.required


import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.compose.dropUnlessResumed
import androidx.lifecycle.viewmodel.compose.viewModel

import com.thesoftmax.aiclicker.code.smart.detectionmodels.text.domain.OCRAlphabet
import com.thesoftmax.aiclicker.core.common.designsystem.components.buttons.ActionIconButton
import com.thesoftmax.aiclicker.core.common.designsystem.components.buttons.IconButtonStyle
import com.thesoftmax.aiclicker.core.common.designsystem.components.dialogs.DialogScaffold
import com.thesoftmax.aiclicker.core.common.designsystem.preview.ScreenPreviews
import com.thesoftmax.aiclicker.core.common.designsystem.theme.AiClickerTheme
import com.thesoftmax.aiclicker.feature.overlay.config.smart.R
import com.thesoftmax.aiclicker.feature.overlay.config.smart.ui.condition.text.alphabet.AlphabetList
import com.thesoftmax.aiclicker.feature.overlay.config.smart.ui.condition.text.alphabet.AlphabetModelState
import com.thesoftmax.aiclicker.feature.overlay.config.smart.ui.condition.text.alphabet.AlphabetModelUiState

/** The alphabets that must be downloaded before running the scenario. */
@Composable
internal fun RequiredAlphabetScreen(
    onDismiss: () -> Unit,
    viewModel: RequiredAlphabetViewModel = viewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    RequiredAlphabetSheet(
        uiState = uiState,
        onContinueClicked = dropUnlessResumed(block = onDismiss),
        onDismissClicked = dropUnlessResumed(block = onDismiss),
        onAlphabetClicked = viewModel::onAlphabetClicked,
    )
}

/** @param uiState the state of the sheet, null while it is loading. */
@Composable
internal fun RequiredAlphabetSheet(
    uiState: RequiredAlphabetUiState?,
    onContinueClicked: () -> Unit,
    onDismissClicked: () -> Unit,
    onAlphabetClicked: (OCRAlphabet) -> Unit,
    modifier: Modifier = Modifier,
) {
    DialogScaffold(
        title = stringResource(R.string.field_text_detection_alphabet_title),
        onDismissClick = onDismissClicked,
        modifier = modifier,
        actions = {
            ActionIconButton(
                icon = R.drawable.ds_ic_save_filled,
                contentDescription = null,
                onClick = onContinueClicked,
                style = IconButtonStyle.Filled,
                enabled = uiState?.canContinue == true,
            )
        },
    ) {
        AlphabetList(
            header = stringResource(R.string.item_alphabet_required_header),
            alphabets = uiState?.alphabets,
            onAlphabetClicked = onAlphabetClicked,
        )
    }
}

@ScreenPreviews
@Composable
private fun RequiredAlphabetSheetPreview() {
    AiClickerTheme(dynamicColor = false) {
        RequiredAlphabetSheet(
            uiState = RequiredAlphabetUiState(
                alphabets = listOf(
                    AlphabetModelUiState(
                        alphabet = OCRAlphabet.LATIN,
                        name = R.string.item_alphabet_name_latin,
                        description = R.string.item_alphabet_name_latin_desc,
                        state = AlphabetModelState.Installed,
                    ),
                    AlphabetModelUiState(
                        alphabet = OCRAlphabet.ARABIC,
                        name = R.string.item_alphabet_name_arabic,
                        description = R.string.item_alphabet_name_arabic_desc,
                        state = AlphabetModelState.Downloading(progress = 42),
                    ),
                    AlphabetModelUiState(
                        alphabet = OCRAlphabet.KOREAN,
                        name = R.string.item_alphabet_name_korean,
                        description = R.string.item_alphabet_name_korean_desc,
                        state = AlphabetModelState.Downloadable,
                    ),
                ),
                canContinue = false,
            ),
            onContinueClicked = {},
            onDismissClicked = {},
            onAlphabetClicked = {},
        )
    }
}
