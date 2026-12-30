package com.thesoftmax.aiclicker.core.common.actions.model

import com.thesoftmax.aiclicker.core.common.actions.AndroidActionExecutor
import com.thesoftmax.aiclicker.core.common.actions.gesture.builder.AndroidGestureBuilder

/**
 * A pointer left down on the screen by a gesture holding its first finger.
 *
 * It is an opaque handle on what the system currently has down: only [AndroidGestureBuilder] can create one, and it
 * must be given back to [AndroidGestureBuilder.build] for every gesture executed while it is held, as returned by
 * [AndroidActionExecutor.getHeldPointer]. The system only honours a continuation when the first step of the dispatched
 * gesture holds exactly one stroke for each pointer currently down, so a gesture ignoring the held pointer would have
 * the hold cancelled.
 */
interface HeldPointer {

    /**
     * What the gesture holding the pointer was executed for, as given to [AndroidGestureBuilder.build]. The gestures
     * carrying the pointer along keep it, only a gesture taking the hold over replaces it: it always tells who the
     * pointer currently down belongs to.
     */
    val owner: Any?
}
