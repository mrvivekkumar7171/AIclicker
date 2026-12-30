package com.thesoftmax.aiclicker.core.processing.tests.processor

import android.graphics.Rect
import com.thesoftmax.aiclicker.core.detection.DetectionResult
import com.thesoftmax.aiclicker.core.detection.ImageDetector
import com.thesoftmax.aiclicker.core.domain.model.event.Event
import com.thesoftmax.aiclicker.core.processing.data.scaling.ScreenConditionScalingInfo
import com.thesoftmax.aiclicker.core.processing.data.scaling.ScalingManager
import com.thesoftmax.aiclicker.core.processing.tests.processor.ProcessingTests.BitmapSupplier
import com.thesoftmax.aiclicker.core.processing.utils.anyNotNull
import com.thesoftmax.aiclicker.core.processing.domain.SmartProcessingListener
import org.mockito.Mockito.times
import org.mockito.Mockito.`when`
import org.mockito.kotlin.any
import org.mockito.kotlin.doAnswer
import org.mockito.kotlin.eq
import org.mockito.kotlin.never
import org.mockito.kotlin.verify


internal fun ScalingManager.mockScaling(testCondition: TestImageCondition, detectionArea: Rect? = null) {
    `when`(getScreenConditionScalingInfo(testCondition.imageCondition)).thenReturn(
        ScreenConditionScalingInfo.Image(
            screenCondition = testCondition.imageCondition,
            imageArea = testCondition.imageCondition.area,
            detectionArea = detectionArea ?: testCondition.imageCondition.area,
        )
    )
}

internal suspend fun BitmapSupplier.mockBitmapProviding(testCondition: TestImageCondition) {
    `when`(getBitmap(
        testCondition.imageCondition.path,
        testCondition.imageCondition.area.width(),
        testCondition.imageCondition.area.height())
    ).thenReturn(testCondition.mockedBitmap)
}

internal fun ImageDetector.mockAllDetectionResult(testConditions: List<TestImageCondition>, areAllDetected: Boolean) {
    testConditions.forEach { testCondition ->
        mockDetectionResult(testCondition, areAllDetected)
    }
}

internal fun ImageDetector.mockDetectionResult(testCondition: TestImageCondition, isDetected: Boolean, detectionArea: Rect? = null) {
    `when`(
        detectImage(
            conditionBitmap = testCondition.mockedBitmap,
            conditionWidth = testCondition.imageCondition.area.width(),
            conditionHeight = testCondition.imageCondition.area.height(),
            detectionArea = detectionArea ?: testCondition.imageCondition.area,
            threshold = testCondition.imageCondition.threshold,
        )
    ).thenReturn(DetectionResult(isDetected))
}

internal fun ImageDetector.verifyConditionNeverProcessed(testCondition: TestImageCondition) {
    verify(this, never())
        .detectImage(
            conditionBitmap = eq(testCondition.mockedBitmap),
            conditionWidth = eq(testCondition.imageCondition.area.width()),
            conditionHeight = eq(testCondition.imageCondition.area.height()),
            detectionArea = any(),
            threshold = eq(testCondition.imageCondition.threshold),
        )
}

internal fun SmartProcessingListener.verifyImageConditionProcessed(
    condition: TestImageCondition,
    detected: Boolean,
    processedCount: Int = 1,
): Unit = verify(this, times(processedCount))
    .onScreenConditionProcessingCompleted(condition.expectedResult(detected))

internal fun SmartProcessingListener.monitorImageEventProcessing(
    events: List<Event>,
): Map<Long, Boolean> {

    val results = mutableMapOf<Long, Boolean>()
    events.forEach { event ->
        results.put(event.id.databaseId, false)
        `when`(onEventActionsExecuted(eq(event), anyNotNull())).doAnswer { invocationOnMock ->
            results.put(event.id.databaseId, true)
            Unit
        }
    }

    return results
}

internal fun SmartProcessingListener.verifyTriggerEventFulfilled(
    event: Event,
    expectedResult: Boolean,
    processedCount: Int = 1,
): Unit = verify(
    mock = this,
    mode = if (expectedResult) times(processedCount) else never()
).onEventProcessingCompleted(event, processedCount > 0, event.expectedTriggerResult(expectedResult))

internal fun SmartProcessingListener.verifyTriggerEventNotProcessed(event: Event) {
    verify(this, never()).onEventProcessingCompleted(event, true, event.expectedTriggerResult(true))
    verify(this, never()).onEventProcessingCompleted(event, false, event.expectedTriggerResult(false))
}

internal fun SmartProcessingListener.verifyScreenEventNotProcessed(event: Event) {
    verify(this, never()).onEventProcessingStarted(event)
}