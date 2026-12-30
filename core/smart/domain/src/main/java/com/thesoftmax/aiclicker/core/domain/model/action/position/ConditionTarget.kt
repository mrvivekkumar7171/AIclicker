package com.thesoftmax.aiclicker.core.domain.model.action.position

import com.thesoftmax.aiclicker.core.base.identifier.Identifier
import com.thesoftmax.aiclicker.core.domain.model.condition.Condition
import com.thesoftmax.aiclicker.core.domain.model.condition.ScreenCondition

/** The condition whose detected position is used by a [Position.Condition]. */
sealed interface ConditionTarget {

    /** The first screen condition, in list order, evaluated and detected during the event evaluation. */
    data object FirstDetected : ConditionTarget

    /** @param conditionId the identifier of the targeted condition. */
    data class Specific(val conditionId: Identifier) : ConditionTarget
}

/** @return true if this condition has a position when fulfilled, and thus can be the target of a position. */
fun Condition.canBeTargeted(): Boolean =
    this is ScreenCondition && shouldBeDetected

/**
 * @param conditions the conditions of the event owning the target.
 * @return true if this target is [ConditionTarget.FirstDetected], or targets a condition of [conditions] that
 * [canBeTargeted].
 */
fun ConditionTarget.isValidIn(conditions: List<Condition>): Boolean =
    when (this) {
        ConditionTarget.FirstDetected -> true
        is ConditionTarget.Specific -> conditions.any { it.id == conditionId && it.canBeTargeted() }
    }

/** @return true if this position is not on a condition, or if its target [isValidIn] [conditions]. */
fun Position?.isConditionTargetValidIn(conditions: List<Condition>): Boolean =
    this !is Position.Condition || target.isValidIn(conditions)
