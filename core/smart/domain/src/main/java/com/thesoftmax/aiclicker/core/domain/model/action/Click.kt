package com.thesoftmax.aiclicker.core.domain.model.action

import android.graphics.Point
import com.thesoftmax.aiclicker.core.base.identifier.Identifier
import com.thesoftmax.aiclicker.core.domain.model.action.position.ConditionTarget
import com.thesoftmax.aiclicker.core.domain.model.action.position.Position
import com.thesoftmax.aiclicker.core.domain.model.action.position.isConditionTargetValidIn
import com.thesoftmax.aiclicker.core.domain.model.action.position.literal
import com.thesoftmax.aiclicker.core.domain.model.condition.Condition

/**
 * Click action.
 *
 * @param id the unique identifier for the action.
 * @param eventId the identifier of the event for this action.
 * @param name the name of the action.
 * @param pressDuration the duration between the click down and up in milliseconds.
 * @param position the position to click on, null if the user haven't selected it yet.
 * @param offset the offset in px from the [position] to apply when clicking.
 */
data class Click(
    override val id: Identifier,
    override val eventId: Identifier,
    override val name: String? = null,
    override var priority: Int,
    val pressDuration: Long? = null,
    val position: Position? = null,
    val offset: Position? = null,
) : Action() {

    override fun isComplete(): Boolean =
        super.isComplete() && pressDuration != null && position != null

    override fun hashCodeNoIds(): Int =
        name.hashCode() + pressDuration.hashCode() + position.hashCode() + offset.hashCode()

    /** The click position, or null if it is not a pair of literal coordinates. */
    fun getLiteralPosition(): Point? {
        val coordinates = position as? Position.Coordinates ?: return null
        val literalX = coordinates.x.literal() ?: return null
        val literalY = coordinates.y.literal() ?: return null
        return Point(literalX, literalY)
    }

    /**
     * The identifier of the condition to click on, or null if the click is not on a specific condition
     * (coordinates or [ConditionTarget.FirstDetected]).
     */
    fun getClickOnConditionId(): Identifier? =
        ((position as? Position.Condition)?.target as? ConditionTarget.Specific)?.conditionId

    /** @return true if the condition targets of the position and the offset are valid in [conditions]. */
    fun isClickOnConditionValid(conditions: List<Condition>): Boolean =
        position.isConditionTargetValidIn(conditions) && offset.isConditionTargetValidIn(conditions)
}
