package com.thesoftmax.aiclicker.core.detection

import android.graphics.Point

/**
 * The results of a condition detection.
 * @param isDetected true if the condition have been detected. false if not.
 * @param confidenceRate confidence rate of the algorithm for this result
 * @param position contains the center of the detected condition in screen coordinates.
 * @param size size of the detected condition.
 * @param numberDetected defined only for a positive number capture request, null for others.
 */
data class DetectionResult(
    val isDetected: Boolean = false,
    val confidenceRate: Double = 0.0,
    val position: Point = Point(),
    val size: Point = Point(),
    val numberDetected: Double? = null,
)

/** Build the detection result object from a native call returned value. */
internal fun DoubleArray?.toDetectionResult(): DetectionResult {
    if (this == null || size < 7) return DetectionResult()

    val numberDetected = this[6]
    return DetectionResult(
        isDetected = this[0] > 0.5,
        position = Point(this[1].toInt(), this[2].toInt()),
        size = Point(this[3].toInt(), this[4].toInt()),
        confidenceRate = this[5],
        numberDetected = if(numberDetected == -Double.MAX_VALUE) null else numberDetected,
    )
}
