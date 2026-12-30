package com.thesoftmax.aiclicker.feature.overlay.config.smart.ui.action.gesture.editor

import com.thesoftmax.aiclicker.core.ui.composable.gesture.GestureEditorTarget
import com.thesoftmax.aiclicker.core.ui.model.GestureDescription

/**
 * @param gesture the edited gesture, with its positions resolved on the screen. Null while it is loading.
 * @param target the part of the [gesture] the user can edit.
 * @param isRecordAvailable true if the displayed finger can be replaced by recording a new one.
 * @param isRecording true while the user is recording a new finger on the screen.
 * @param isGestureVisible false when the gesture is hidden to let the touches reach the application below.
 */
data class GestureEditorUiState(
    val gesture: GestureDescription?,
    val target: GestureEditorTarget,
    val isRecordAvailable: Boolean,
    val isRecording: Boolean = false,
    val isGestureVisible: Boolean = true,
)
