package com.thesoftmax.aiclicker.core.common.actions.internal.gesture.ktx

import android.graphics.Point
import com.thesoftmax.aiclicker.core.base.extensions.nextIntInOffset
import com.thesoftmax.aiclicker.core.base.extensions.nextLongInOffset
import com.thesoftmax.aiclicker.core.base.extensions.safeMoveTo
import com.thesoftmax.aiclicker.core.common.actions.internal.utils.RANDOMIZATION_DURATION_MAX_OFFSET_MS
import com.thesoftmax.aiclicker.core.common.actions.internal.utils.RANDOMIZATION_POSITION_MAX_OFFSET_PX
import kotlin.math.max
import kotlin.random.Random

/**
 * Randomization must be applied once, when a position is resolved, and never again when the paths are built: a
 * continued stroke is rejected by the system unless its first point is exactly the last point of the stroke it
 * continues. Clamping is applied here for the same reason, [safeMoveTo] would otherwise silently move the point.
 */
internal fun Random?.randomizedPosition(position: Point): Point =
    if (this == null) Point(max(0, position.x), max(0, position.y))
    else Point(
        max(0, nextIntInOffset(position.x, RANDOMIZATION_POSITION_MAX_OFFSET_PX)),
        max(0, nextIntInOffset(position.y, RANDOMIZATION_POSITION_MAX_OFFSET_PX)),
    )

/** Same as [randomizedPosition], durations are randomized once when the gesture timeline is resolved. */
internal fun Random?.randomizedDurationMs(durationMs: Long): Long =
    (this?.nextLongInOffset(durationMs, RANDOMIZATION_DURATION_MAX_OFFSET_MS) ?: durationMs)
        .coerceAtLeast(MINIMUM_MOTION_DURATION_MS)

/** A motion can't be shorter than that, a stroke duration must be strictly positive. */
private const val MINIMUM_MOTION_DURATION_MS = 1L