package com.thesoftmax.aiclicker.core.common.actions.internal.gesture.builder

import android.accessibilityservice.GestureDescription
import android.accessibilityservice.GestureDescription.StrokeDescription
import android.graphics.Path
import com.thesoftmax.aiclicker.core.common.actions.internal.gesture.ktx.buildStroke
import com.thesoftmax.aiclicker.core.common.actions.internal.gesture.ktx.lineTo
import com.thesoftmax.aiclicker.core.common.actions.internal.gesture.ktx.moveTo
import com.thesoftmax.aiclicker.core.common.actions.model.ResolvedFinger

import kotlin.random.Random


/**
 * Stroke continuation is only available from Android O, so a finger can only be described by a single stroke here.
 *
 * A stroke is played at a constant speed along its path, which means the time spent on a part of the path is its
 * share of the total path length, and not the duration configured for the matching motion. The overall gesture
 * duration is correct, the timing of each motion is not: this is why waits are not offered on those versions.
 */
internal class AndroidGestureBuilderCompat24(
    random: Random?,
) : AndroidGestureBuilderImpl(random) {

    override val supportsStrokeContinuation: Boolean = false

    /** The path of the stroke being built. A [StrokeDescription] keeps its own copy, so it can be reused right away. */
    private val strokePath: Path = Path()

    /** Without stroke continuation there is nothing to continue and nothing can be left down. */
    override fun buildSlices(
        fingers: List<ResolvedFinger>,
        carriedStroke: StrokeDescription?,
    ): AndroidGestureSlices {
        val builder = GestureDescription.Builder()

        fingers.forEach { finger ->
            strokePath.reset()
            strokePath.moveTo(finger.segments.first().from)
            finger.segments.forEach { segment ->
                if (segment.from != segment.to) strokePath.lineTo(segment.to)
            }

            builder.addStroke(
                buildStroke(
                    path = strokePath,
                    startTimeMs = finger.downMs,
                    durationMs = finger.upMs - finger.downMs,
                    willContinue = false,
                )
            )
        }

        return AndroidGestureSlices(listOf(AndroidGestureSlice(builder.build(), continuesPreviousSlice = false)))
    }
}
