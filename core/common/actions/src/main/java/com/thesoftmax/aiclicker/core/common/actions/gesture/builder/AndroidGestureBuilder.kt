package com.thesoftmax.aiclicker.core.common.actions.gesture.builder

import android.accessibilityservice.GestureDescription
import android.os.Build

import com.thesoftmax.aiclicker.core.common.actions.AndroidActionExecutor
import com.thesoftmax.aiclicker.core.common.actions.internal.gesture.builder.AndroidGestureBuilderCompat24
import com.thesoftmax.aiclicker.core.common.actions.internal.gesture.builder.AndroidGestureBuilderCurrent
import com.thesoftmax.aiclicker.core.common.actions.model.BuiltGesture
import com.thesoftmax.aiclicker.core.common.actions.model.HeldPointer
import com.thesoftmax.aiclicker.core.common.actions.model.ResolvedFinger

import kotlin.random.Random

/**
 * Describes a multitouch gesture as the [GestureDescription] to dispatch to Android.
 *
 * The gesture is built from its [ResolvedFinger], obtained by feeding the motions of each finger to a builder from
 * [newFinger]. This is the only entry point for the randomization: the same [Random] is applied to all the fingers,
 * and the fingers alone know nothing about it. The result is then given to [AndroidActionExecutor.dispatchBuiltGesture].
 *
 * Implementations keep their working buffers between two builds to avoid allocating them for every gesture: an
 * instance must only be used from one thread at a time.
 *
 * Create one with the [AndroidGestureBuilder] function, which picks the implementation matching the Android version.
 */
interface AndroidGestureBuilder {

    /**
     * Start the resolution of a finger of the gesture.
     *
     * @param index the position of the finger in the gesture.
     * @param startTimeMs the delay between the start of the gesture and the press of this finger.
     */
    fun newFinger(index: Int, startTimeMs: Long): ResolvedFingerBuilder

    /**
     * Build the gesture as the chains of [GestureDescription] to dispatch, in order, or null if it can't be executed.
     *
     * The gestures of a same chain can be dispatched in one go, the system appends them to what it has already
     * scheduled. Dispatching the first gesture of a chain cancels whatever is still pending: the previous chain must
     * have been fully played before.
     *
     * @param fingers the resolved fingers of the gesture.
     * @param gestureName the name of the gesture, for logging purposes.
     * @param heldPointer the pointer a previous gesture left down on the screen, if any, as given by
     * [AndroidActionExecutor.getHeldPointer]. It is carried along by this gesture, or lifted when one of the [fingers]
     * takes the hold over.
     * @param owner what this gesture is executed for. It becomes the owner of the pointer this gesture holds, if any.
     */
    fun build(
        fingers: List<ResolvedFinger>,
        gestureName: String?,
        heldPointer: HeldPointer? = null,
        owner: Any? = null,
    ): BuiltGesture?
}

/**
 * Creates a new [AndroidGestureBuilder] for the Android version of the device.
 *
 * @param random the source for the randomization of positions and durations, or null for exact values.
 */
fun AndroidGestureBuilder(random: Random?): AndroidGestureBuilder =
    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) AndroidGestureBuilderCurrent(random)
    else AndroidGestureBuilderCompat24(random)
