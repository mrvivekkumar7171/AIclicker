package com.thesoftmax.aiclicker.feature.overlay.config.smart.ui.condition.text.alphabet.selection

import com.thesoftmax.aiclicker.feature.overlay.config.smart.ui.condition.text.alphabet.AlphabetModelUiState

/** State of the [AlphabetSelectionSheet]. */
data class AlphabetSelectionUiState(
    /** Installed alphabets first, then sorted by name. */
    val alphabets: List<AlphabetModelUiState>,
)
