package com.thesoftmax.aiclicker.feature.overlay.debugging.ui.dialog.live.uistate.mapping

import android.graphics.Rect
import com.thesoftmax.aiclicker.core.smart.debugging.domain.model.live.DebugLiveEventConditionResult
import com.thesoftmax.aiclicker.core.smart.debugging.utils.formatDebugConfidenceRate
import com.thesoftmax.aiclicker.feature.overlay.debugging.ui.dialog.live.uistate.ScreenConditionResultUiState

internal fun DebugLiveEventConditionResult.Screen.toConditionUiState(): ScreenConditionResultUiState =
    ScreenConditionResultUiState(
        positive = isFulfilled,
        coordinates = detectionArea ?: Rect(),
        confidenceRate = confidenceRate,
        resultText = confidenceRate.formatDebugConfidenceRate(),
    )