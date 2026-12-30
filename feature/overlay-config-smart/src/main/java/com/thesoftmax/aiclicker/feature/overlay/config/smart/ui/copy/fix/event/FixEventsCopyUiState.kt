package com.thesoftmax.aiclicker.feature.overlay.config.smart.ui.copy.fix.event

import com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.model.event.UiEvent

data class FixEventsCopyUiState(
    val items: List<FixEventCopyItem>,
    val canBeCopied: Boolean,
)

/**
 * An event being copied.
 * @param isValidForCopy false when the event is incomplete, or references items that can't be reached after the copy.
 */
data class FixEventCopyItem(
    val uiEvent: UiEvent,
    val isValidForCopy: Boolean,
)
