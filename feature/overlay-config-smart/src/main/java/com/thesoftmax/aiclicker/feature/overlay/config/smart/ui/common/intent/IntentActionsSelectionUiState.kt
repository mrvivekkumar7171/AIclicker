package com.thesoftmax.aiclicker.feature.overlay.config.smart.ui.common.intent

import android.net.Uri

/** State of the [IntentActionsSelectionDialog]. The actions are sorted by name. */
data class IntentActionsSelectionUiState(
    val items: List<IntentActionUiItem>,
)

/** @param helpUri the Android documentation of the action. */
data class IntentActionUiItem(
    val value: String,
    val name: String,
    val helpUri: Uri,
    val isSelected: Boolean,
)
