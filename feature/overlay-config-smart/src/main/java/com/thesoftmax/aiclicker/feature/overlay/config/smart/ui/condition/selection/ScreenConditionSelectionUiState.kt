package com.thesoftmax.aiclicker.feature.overlay.config.smart.ui.condition.selection

import com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.model.condition.ScreenConditionUiItem

/**
 * State of the [ScreenConditionSelectionDialog].
 *
 * @param conditions the selectable conditions, in the order given by the caller.
 * @param isFirstDetectedSelectable true to offer the "first detected condition" choice before the conditions.
 */
data class ScreenConditionSelectionUiState(
    val conditions: List<ScreenConditionUiItem>,
    val isFirstDetectedSelectable: Boolean = false,
)
