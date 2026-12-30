package com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.model.copy

import com.thesoftmax.aiclicker.core.base.identifier.Identifier
import com.thesoftmax.aiclicker.core.domain.model.action.toggleevent.ToggleTarget

/** Indicates an item reference that is not present in the results of a copy.*/
sealed class MissingCopyReference {

    abstract val name: String

    /** An Event or EventGroup referenced by an EventToggle from a ToggleEvent can't be found in the current scenario. */
    data class EventToggleReference(
        override val name: String,
        val toggleTarget: ToggleTarget = ToggleTarget.EVENT,
    ): MissingCopyReference()

    /** A ScreenCondition referenced by a click can't be found in the currently edited event. */
    data class ScreenConditionReference(
        override val name: String,
        val conditionId: Identifier,
    ): MissingCopyReference()

    /** A Counter referenced by an item can't be found in the current scenario. */
    data class CounterReference(
        override val name: String,
    ) : MissingCopyReference()
}