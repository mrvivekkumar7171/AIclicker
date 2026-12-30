package com.thesoftmax.aiclicker.core.common.actions.model

import android.accessibilityservice.GestureDescription

import com.thesoftmax.aiclicker.core.common.actions.AndroidActionExecutor
import com.thesoftmax.aiclicker.core.common.actions.gesture.builder.AndroidGestureBuilder

/**
 * A gesture resolved into what has to be dispatched to the system.
 *
 * Only [AndroidGestureBuilder.build] creates one, and it is meant to be given to
 * [AndroidActionExecutor.dispatchBuiltGesture].
 */
interface BuiltGesture {

    /** The gestures to dispatch, in order. The gestures of a same chain must be dispatched in one go. */
    val chains: List<List<GestureDescription>>

    /** The pointer left down on the screen once the whole gesture is played, or null when it leaves nothing behind. */
    val heldPointer: HeldPointer?
}
