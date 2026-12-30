package com.thesoftmax.aiclicker.core.common.actions.internal.model

import android.accessibilityservice.GestureDescription.StrokeDescription
import android.graphics.Point

import com.thesoftmax.aiclicker.core.common.actions.model.HeldPointer

/**
 * @param stroke the last stroke dispatched for the pointer, the one to continue to keep it down.
 * @param position the position at which the pointer rests on the screen. A continued stroke is refused unless it
 * starts exactly where the stroke it continues ended.
 */
internal class HeldPointerImpl(
    val stroke: StrokeDescription,
    val position: Point,
    override val owner: Any?,
) : HeldPointer

/**
 * Index given to a [HeldPointer] carried along by a new gesture.
 *
 * It is above the maximum finger count of a gesture: a carried pointer is an extra finger, it never takes the place
 * of one of the fingers of the gesture being built. A gesture using all its fingers while a pointer is held therefore
 * puts six of them down at the same time.
 */
internal const val HELD_POINTER_FINGER_INDEX: Int = 5

/** Duration of the stroke lifting a held pointer off the screen. */
internal const val HELD_POINTER_RELEASE_DURATION_MS: Long = 1L
