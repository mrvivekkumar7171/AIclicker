package com.thesoftmax.aiclicker.feature.overlay.config.smart.ui.condition.text.alphabet

import androidx.annotation.StringRes

import com.thesoftmax.aiclicker.code.smart.detectionmodels.text.domain.OCRAlphabet
import com.thesoftmax.aiclicker.code.smart.detectionmodels.text.domain.OCRModel
import com.thesoftmax.aiclicker.code.smart.detectionmodels.text.domain.OCRModelState
import com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.formatters.getDescriptionResId
import com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.formatters.getDisplayNameResId

/** State of an alphabet in the lists of the [AlphabetActivity]. */
data class AlphabetModelUiState(
    val alphabet: OCRAlphabet,
    @field:StringRes val name: Int,
    @field:StringRes val description: Int,
    val state: AlphabetModelState,
)

sealed interface AlphabetModelState {
    data object Downloadable : AlphabetModelState
    data class Downloading(val progress: Int) : AlphabetModelState
    /** Installed, in a list where the alphabet can't be selected. */
    data object Installed : AlphabetModelState
    /** Installed, in a list where the alphabet can be selected. */
    data class Selectable(val selected: Boolean) : AlphabetModelState
}

/** @param selectedAlphabet the alphabet selected by the user, null if the alphabets can't be selected. */
internal fun OCRModel.Recognition.toUiState(selectedAlphabet: OCRAlphabet? = null): AlphabetModelUiState =
    AlphabetModelUiState(
        alphabet = alphabet,
        name = alphabet.getDisplayNameResId(),
        description = alphabet.getDescriptionResId(),
        state = when (val modelState = state) {
            OCRModelState.Downloadable -> AlphabetModelState.Downloadable
            is OCRModelState.Downloading -> AlphabetModelState.Downloading(modelState.progress)
            is OCRModelState.Installed ->
                if (selectedAlphabet == null) AlphabetModelState.Installed
                else AlphabetModelState.Selectable(selected = alphabet == selectedAlphabet)
        },
    )
