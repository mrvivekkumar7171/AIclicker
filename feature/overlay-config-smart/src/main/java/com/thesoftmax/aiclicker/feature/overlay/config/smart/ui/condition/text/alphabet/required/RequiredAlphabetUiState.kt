package com.thesoftmax.aiclicker.feature.overlay.config.smart.ui.condition.text.alphabet.required

import com.thesoftmax.aiclicker.feature.overlay.config.smart.ui.condition.text.alphabet.AlphabetModelUiState

/** State of the [RequiredAlphabetSheet]. */
data class RequiredAlphabetUiState(
    val alphabets: List<AlphabetModelUiState>,
    /** True once all required alphabets are installed. */
    val canContinue: Boolean,
)
