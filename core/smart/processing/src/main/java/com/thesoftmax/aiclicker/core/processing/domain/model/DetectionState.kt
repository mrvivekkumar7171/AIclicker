package com.thesoftmax.aiclicker.core.processing.domain.model

import com.thesoftmax.aiclicker.core.processing.data.DetectorState

/** The different states of the detection. */
enum class DetectionState {
    /** The detection is inactive. */
    INACTIVE,
    /** The screen is being recorded. */
    RECORDING,
    /** The screen is being recorded and the detection is running. */
    DETECTING,
    /** The native lib is not found and the detector can't work. */
    ERROR_NO_NATIVE_LIB,
    /** The OCR models required by the scenario can't be found. */
    ERROR_OCR_MODEL_NOT_FOUND,
    /** The device's GPU driver can't expose screen capture buffers for CPU access. */
    ERROR_SCREEN_IMAGE_CAPTURE_FAILED,
}

internal fun DetectorState.toDetectionState(): DetectionState? = when (this) {
    DetectorState.CREATED -> DetectionState.INACTIVE
    DetectorState.RECORDING -> DetectionState.RECORDING
    DetectorState.DETECTING -> DetectionState.DETECTING
    DetectorState.TRANSITIONING -> null // Return null to avoid notifying state change when transitioning
    DetectorState.ERROR_NATIVE_DETECTOR_LIB_NOT_FOUND -> DetectionState.ERROR_NO_NATIVE_LIB
    DetectorState.ERROR_OCR_MODEL_NOT_FOUND -> DetectionState.ERROR_OCR_MODEL_NOT_FOUND
    DetectorState.ERROR_SCREEN_IMAGE_CAPTURE_FAILED -> DetectionState.ERROR_SCREEN_IMAGE_CAPTURE_FAILED
}