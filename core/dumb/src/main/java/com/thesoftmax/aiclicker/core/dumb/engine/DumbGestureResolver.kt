package com.thesoftmax.aiclicker.core.dumb.engine

import android.util.Log

import com.thesoftmax.aiclicker.core.common.actions.gesture.builder.AndroidGestureBuilder
import com.thesoftmax.aiclicker.core.common.actions.model.FIRST_FINGER_INDEX
import com.thesoftmax.aiclicker.core.common.actions.model.ResolvedFinger
import com.thesoftmax.aiclicker.core.dumb.domain.model.DumbAction
import com.thesoftmax.aiclicker.core.dumb.domain.model.DumbGestureFinger
import com.thesoftmax.aiclicker.core.dumb.domain.model.DumbGestureFingerMotion


/** Place the single finger of a click on the timeline of [gestureBuilder]. */
internal fun DumbAction.DumbClick.toResolvedFinger(gestureBuilder: AndroidGestureBuilder): ResolvedFinger? =
    gestureBuilder
        .newFinger(index = FIRST_FINGER_INDEX, startTimeMs = 0L)
        .press(position = position, holdMs = pressDurationMs)
        .release()
        .build()

/** Place the fingers of a gesture on the timeline of [gestureBuilder]. A finger that can't be resolved is skipped. */
internal fun DumbAction.DumbGesture.toResolvedFingers(gestureBuilder: AndroidGestureBuilder): List<ResolvedFinger> =
    fingers.mapIndexedNotNull { index, finger -> finger.toResolvedFinger(index, gestureBuilder) }

private fun DumbGestureFinger.toResolvedFinger(index: Int, gestureBuilder: AndroidGestureBuilder): ResolvedFinger? {
    if (!isValid()) {
        Log.i(TAG, "Can't resolve finger $index, finger is invalid")
        return null
    }

    val fingerBuilder = gestureBuilder.newFinger(index, startTimeMs)
    motions.forEach { motion ->
        when (motion) {
            is DumbGestureFingerMotion.Press -> fingerBuilder.press(motion.position)
            is DumbGestureFingerMotion.Move -> fingerBuilder.move(motion.position, motion.durationMs)
            is DumbGestureFingerMotion.Wait -> fingerBuilder.wait(motion.durationMs)
            is DumbGestureFingerMotion.Release -> fingerBuilder.release()
        }
    }

    return fingerBuilder.build()
}

private const val TAG = "DumbGestureResolver"
