package com.thesoftmax.aiclicker.core.processing.tests.processor

import android.graphics.Bitmap
import android.graphics.Point

import com.thesoftmax.aiclicker.core.base.identifier.Identifier
import com.thesoftmax.aiclicker.core.domain.model.action.ToggleEvent
import com.thesoftmax.aiclicker.core.domain.model.action.toggleevent.ToggleTarget
import com.thesoftmax.aiclicker.core.domain.model.condition.ScreenCondition
import com.thesoftmax.aiclicker.core.domain.model.condition.TriggerCondition
import com.thesoftmax.aiclicker.core.domain.model.counter.Counter
import com.thesoftmax.aiclicker.core.domain.model.event.Event
import com.thesoftmax.aiclicker.core.domain.model.scenario.Scenario
import com.thesoftmax.aiclicker.core.processing.data.processor.ConditionsResults
import com.thesoftmax.aiclicker.core.processing.domain.model.ProcessedConditionResult


internal data class TestScenario(
    val scenario: Scenario,
    val screenEvents: List<Event>,
    val triggerEvents: List<Event>,
    val counters: List<Counter> = emptyList(),
) {
    val events: List<Event>
        get() = triggerEvents + screenEvents
}

internal data class TestImageCondition(
    val imageCondition: ScreenCondition.Image,
    val mockedBitmap: Bitmap,
)

internal data class TestEventToggle(
    val targetId: Identifier,
    val toggleType: ToggleEvent.ToggleType,
    val toggleTarget: ToggleTarget = ToggleTarget.EVENT,
)

internal fun TestImageCondition.expectedResult(detected: Boolean) = ProcessedConditionResult.Screen(
    isFulfilled = detected == imageCondition.shouldBeDetected,
    haveBeenDetected = detected,
    condition = imageCondition,
    position = Point(0, 0),
    confidenceRate = 0.0,
    size = Point(0, 0),
)

internal fun Event.expectedTriggerResult(detected: Boolean): List<ProcessedConditionResult> =
    ConditionsResults().apply {
        addResult(
            conditionId = id,
            result = ProcessedConditionResult.Trigger(
                isFulfilled = detected,
                condition = conditions.filterIsInstance<TriggerCondition>().first(),
            ),
        )
    }.getAllConditionsResults()