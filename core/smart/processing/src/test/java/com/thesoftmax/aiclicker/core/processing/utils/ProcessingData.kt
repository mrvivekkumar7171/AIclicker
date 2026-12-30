package com.thesoftmax.aiclicker.core.processing.utils

import android.graphics.Rect

import com.thesoftmax.aiclicker.core.domain.model.AND
import com.thesoftmax.aiclicker.core.domain.model.ConditionOperator
import com.thesoftmax.aiclicker.core.domain.model.DetectionType
import com.thesoftmax.aiclicker.core.base.identifier.Identifier
import com.thesoftmax.aiclicker.core.domain.model.action.Action
import com.thesoftmax.aiclicker.core.domain.model.condition.BroadcastSource
import com.thesoftmax.aiclicker.core.domain.model.condition.ConditionLink
import com.thesoftmax.aiclicker.core.domain.model.condition.ScreenCondition
import com.thesoftmax.aiclicker.core.domain.model.condition.TriggerCondition
import com.thesoftmax.aiclicker.core.domain.model.event.Event
import com.thesoftmax.aiclicker.core.domain.model.event.EventExecutionFlow

/** Test data and helpers for the detection tests. */
internal object ProcessingData {

    /**
     * Instantiates a new event with only the useful values for the tests.
     * @param operator the operator between each condition, set on their links.
     */
    fun newEvent(
        id: Long = 1L,
        @ConditionOperator operator: Int = AND,
        actions: List<Action> = emptyList(),
        conditions: List< ScreenCondition.Image> = emptyList(),
        enableOnStart: Boolean = true,
    ) = Event(
        id = Identifier(databaseId = id),
        groupId = Identifier(databaseId = 1L),
        name = "TOTO",
        priority = 0,
        actions = actions.toMutableList(),
        conditions = conditions.map { condition -> condition.copy(link = ConditionLink(operator = operator)) },
        enabledOnStart = enableOnStart,
        executionFlow = EventExecutionFlow.BREAK_FRAME,
        cooldownMs = 0,
    )

    /** Instantiates a new condition with only the useful values for the tests. */
    fun newCondition(
        path: String,
        area: Rect,
        threshold: Int,
        @DetectionType detectionType: Int,
        shouldBeDetected: Boolean = true,
    ) =  ScreenCondition.Image(
        Identifier(databaseId = 1L),
        Identifier(databaseId = 1L),
        "TOTO",
        threshold,
        shouldBeDetected,
        0,
        path,
        area,
        detectionType,
        null
    )

    /** Instantiates a new broadcast received condition with only the useful values for the tests. */
    fun newBroadcastCondition(
        id: Long,
        action: String,
        source: BroadcastSource = BroadcastSource.RAW,
        clearWhenVerified: Boolean = true,
        @ConditionOperator operator: Int = AND,
        appMessage: String? = if (source.app != null) "event" else null,
    ) = TriggerCondition.OnBroadcastReceived(
        id = Identifier(databaseId = id),
        eventId = Identifier(databaseId = 1L),
        name = "Broadcast $id",
        priority = 0,
        source = source,
        intentAction = action,
        appMessage = appMessage,
        clearWhenVerified = clearWhenVerified,
        link = ConditionLink(operator = operator),
    )
}