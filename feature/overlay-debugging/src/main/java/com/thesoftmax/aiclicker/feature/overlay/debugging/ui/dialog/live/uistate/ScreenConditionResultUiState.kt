package com.thesoftmax.aiclicker.feature.overlay.debugging.ui.dialog.live.uistate

import android.graphics.Rect

data class ScreenConditionResultUiState(
    val positive: Boolean,
    val coordinates: Rect,
    val confidenceRate: Double,
    val resultText: String? = null,
)