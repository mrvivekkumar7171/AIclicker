package com.thesoftmax.aiclicker.feature.overlay.config.smart.ui.condition.areaselector

import android.graphics.Rect

/**
 * @param initialArea the area selected when the selector is displayed, in screen positions.
 * @param minimalArea its size is the minimal size of the selected area.
 */
data class ConditionAreaSelectorUiState(
    val initialArea: Rect,
    val minimalArea: Rect,
)
