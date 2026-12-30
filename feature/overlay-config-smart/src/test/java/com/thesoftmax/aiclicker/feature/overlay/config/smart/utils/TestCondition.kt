package com.thesoftmax.aiclicker.feature.overlay.config.smart.utils

import com.thesoftmax.aiclicker.core.base.identifier.Identifier
import com.thesoftmax.aiclicker.core.domain.model.AND
import com.thesoftmax.aiclicker.core.domain.model.ConditionOperator
import com.thesoftmax.aiclicker.core.domain.model.condition.ConditionLink
import com.thesoftmax.aiclicker.core.domain.model.condition.TriggerCondition

internal val TEST_CONDITION_EVENT_ID = Identifier(databaseId = 2_000L)

/** A complete condition with a [link], its name being "C" followed by its [id]. */
internal fun testLinkedCondition(
    id: Long,
    @ConditionOperator operator: Int = AND,
    opening: Int = 0,
    closing: Int = 0,
): TriggerCondition.OnTimerReached =
    TriggerCondition.OnTimerReached(
        id = Identifier(databaseId = id),
        eventId = TEST_CONDITION_EVENT_ID,
        name = "C$id",
        priority = 0,
        durationMs = 1_000L,
        restartWhenReached = false,
        link = ConditionLink(operator = operator, openingParentheses = opening, closingParentheses = closing),
    )
