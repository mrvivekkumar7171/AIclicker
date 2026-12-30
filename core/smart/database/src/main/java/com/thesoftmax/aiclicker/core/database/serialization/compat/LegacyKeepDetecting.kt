package com.thesoftmax.aiclicker.core.database.serialization.compat

import com.thesoftmax.aiclicker.core.database.entity.CompleteScenario
import com.thesoftmax.aiclicker.core.database.entity.EventExecutionFlowType

/**
 * Converts a scenario serialized before the event execution flow, the same way the database migration from v28 to v29
 * does it.
 *
 * @param keepDetectingEvents the identifiers of the events with `keepDetecting` set to true.
 */
internal fun CompleteScenario.withLegacyKeepDetecting(keepDetectingEvents: Set<Long>): CompleteScenario =
    copy(
        eventGroups = eventGroups.map { completeGroup ->
            completeGroup.copy(
                events = completeGroup.events.map { completeEvent ->
                    completeEvent.copy(
                        event = completeEvent.event.copy(
                            executionFlow = getLegacyExecutionFlow(completeEvent.event.id in keepDetectingEvents),
                        ),
                    )
                },
            )
        },
    )

internal fun getLegacyExecutionFlow(keepDetecting: Boolean?): EventExecutionFlowType =
    if (keepDetecting == true) EventExecutionFlowType.CONTINUE
    else EventExecutionFlowType.BREAK_FRAME
