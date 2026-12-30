package com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.formatters.action

import com.thesoftmax.aiclicker.core.ui.model.RecordedGesture
import com.thesoftmax.aiclicker.core.ui.model.toGestureDescription
import com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.model.action.ActionBriefVisualization


internal fun RecordedGesture.toBriefVisualization(): ActionBriefVisualization =
    when (this) {
        is RecordedGesture.Click -> ActionBriefVisualization.Click(position = position, pressDurationMs = durationMs)
        is RecordedGesture.Gesture -> ActionBriefVisualization.Gesture(fingers.toGestureDescription())
    }