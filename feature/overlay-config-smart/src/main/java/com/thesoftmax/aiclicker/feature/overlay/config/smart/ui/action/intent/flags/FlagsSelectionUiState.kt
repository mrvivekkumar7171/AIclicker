package com.thesoftmax.aiclicker.feature.overlay.config.smart.ui.action.intent.flags

import android.net.Uri

/** State of the [FlagsSelectionDialog]. The flags are sorted by name. */
data class FlagsSelectionUiState(
    val items: List<FlagUiItem>,
)

/** @param helpUri the Android documentation of the flag. */
data class FlagUiItem(
    val value: Int,
    val name: String,
    val helpUri: Uri,
    val isSelected: Boolean,
)
