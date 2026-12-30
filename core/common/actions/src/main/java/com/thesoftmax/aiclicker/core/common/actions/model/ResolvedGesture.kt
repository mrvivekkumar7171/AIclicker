package com.thesoftmax.aiclicker.core.common.actions.model

import android.graphics.Point

import com.thesoftmax.aiclicker.core.common.actions.gesture.builder.ResolvedFingerBuilder

import kotlin.math.roundToInt


/** Index of the first finger of a gesture, the only one that can be held once the gesture is over. */
const val FIRST_FINGER_INDEX: Int = 0

/**
 * A finger with all its positions and durations resolved into the gesture timeline.
 *
 * Randomization is already applied, those values are final. Instances should be obtained from a
 * [ResolvedFingerBuilder], which guarantees that consecutive segments share their junction point: a continued stroke
 * is refused by the system unless it starts exactly where the previous one ended.
 *
 * @param index the position of the finger in its gesture, for logging and slicing purposes.
 * @param segments the ordered motions of the finger, from its press to its release.
 * @param heldAfterRelease true when the finger keeps its pointer down on the screen once the gesture is over, instead
 * of leaving it at [upMs]. Only the first finger of a gesture can be held.
 */
data class ResolvedFinger(
    val index: Int,
    val segments: List<ResolvedSegment>,
    val heldAfterRelease: Boolean = false,
) {
    /** Time at which the finger touches the screen, relative to the gesture start. */
    val downMs: Long get() = segments.first().startMs
    /** Time at which the finger leaves the screen, relative to the gesture start. */
    val upMs: Long get() = segments.last().endMs

    /** The segment being played at [timeMs], or null if the finger isn't touching the screen at that time. */
    fun segmentAt(timeMs: Long): ResolvedSegment? =
        segments.firstOrNull { segment -> timeMs >= segment.startMs && timeMs < segment.endMs }
}

/**
 * A single move or wait of a finger, placed on the gesture timeline. A wait has the same [from] and [to].
 *
 * @param startMs the time at which the motion starts, relative to the gesture start.
 * @param endMs the time at which the motion ends, relative to the gesture start.
 * @param from the position of the finger when the motion starts.
 * @param to the position of the finger when the motion ends.
 */
data class ResolvedSegment(
    val startMs: Long,
    val endMs: Long,
    val from: Point,
    val to: Point,
) {

    /** Position of the finger at [timeMs], the motion being played at a constant speed. */
    fun positionAt(timeMs: Long): Point {
        if (from == to || timeMs >= endMs) return to
        if (timeMs <= startMs) return from

        val progress = (timeMs - startMs).toDouble() / (endMs - startMs)
        return Point(
            from.x + ((to.x - from.x) * progress).roundToInt(),
            from.y + ((to.y - from.y) * progress).roundToInt(),
        )
    }
}
