package com.thesoftmax.aiclicker.core.ui.model

import android.graphics.Bitmap
import android.graphics.PointF

import com.thesoftmax.aiclicker.core.base.identifier.Identifier

/**
 * A gesture to render, with all waypoint positions already resolved to screen coordinates.
 * Whatever its source (a live recording, a stored action, an edition in progress), a gesture must be
 * expressed with those types to be displayed.
 */
data class GestureDescription(
    val fingers: List<GestureFingerPath>,
    val totalDurationMs: Long,
)

data class GestureFingerPath(
    val waypoints: List<GestureWaypoint>,
    val startTimeMs: Long = 0L,
    val durationMs: Long = 0L,
    val animationSegments: List<GestureAnimationSegment> = emptyList(),
    /** True if the finger stays pressed on its last waypoint once the gesture is completed. */
    val isHeld: Boolean = false,
)

data class GestureWaypoint(
    val position: PointF,
    val isEditable: Boolean = true,
    /** Identifier of the gesture motion this waypoint originates from, if any. Used to map an edition back to it. */
    val motionId: Identifier? = null,
    /** The condition this waypoint position is taken from, if any. */
    val condition: GestureWaypointCondition? = null,
)

/** How the condition a waypoint position is taken from is displayed. */
data class GestureWaypointCondition(
    /** Drawn at its size behind the waypoint, centered on it. */
    val bitmap: Bitmap? = null,
    /** Drawn at the bottom of the waypoint outer circle, ellipsized if too long. */
    val label: String? = null,
)

sealed class GestureAnimationSegment {
    abstract val durationMs: Long
    data class Move(val fromWpIdx: Int, val toWpIdx: Int, override val durationMs: Long) : GestureAnimationSegment()
    data class Wait(val wpIdx: Int, override val durationMs: Long) : GestureAnimationSegment()
}
