package com.thesoftmax.aiclicker.core.database.mapper

import android.util.Log

import com.thesoftmax.aiclicker.core.base.identifier.Identifier
import com.thesoftmax.aiclicker.core.database.entity.ConditionTargetType
import com.thesoftmax.aiclicker.core.database.entity.CoordinatesType
import com.thesoftmax.aiclicker.core.database.entity.GestureFingerMotionEntity
import com.thesoftmax.aiclicker.core.domain.model.action.position.ConditionTarget
import com.thesoftmax.aiclicker.core.domain.model.action.position.Position
import com.thesoftmax.aiclicker.core.domain.model.action.position.literal
import com.thesoftmax.aiclicker.core.domain.model.action.position.counter


internal fun Position.xCoordinatesType(): CoordinatesType = when (this) {
    is Position.Condition -> CoordinatesType.CONDITION
    is Position.Coordinates -> x.toCoordinatesType()
}

internal fun Position.yCoordinatesType(): CoordinatesType = when (this) {
    is Position.Condition -> CoordinatesType.CONDITION
    is Position.Coordinates -> y.toCoordinatesType()
}

internal fun Position.xLiteral(): Int? =
    (this as? Position.Coordinates)?.x?.literal()

internal fun Position.xCounter(): String? =
    (this as? Position.Coordinates)?.x?.counter()

internal fun Position.yLiteral(): Int? =
    (this as? Position.Coordinates)?.y?.literal()

internal fun Position.yCounter(): String? =
    (this as? Position.Coordinates)?.y?.counter()

internal fun Position.conditionTargetType(): ConditionTargetType? =
    (this as? Position.Condition)?.target?.toConditionTargetType()

internal fun ConditionTarget.toConditionTargetType(): ConditionTargetType =
    when (this) {
        ConditionTarget.FirstDetected -> ConditionTargetType.FIRST_DETECTED
        is ConditionTarget.Specific -> ConditionTargetType.SPECIFIC
    }

/** @return the identifier of the condition targeted by this position, if it is a [ConditionTarget.Specific]. */
internal fun Position.targetedConditionId(): Identifier? =
    ((this as? Position.Condition)?.target as? ConditionTarget.Specific)?.conditionId

internal fun GestureFingerMotionEntity.isOnCondition(): Boolean =
    xCoordinateType == CoordinatesType.CONDITION && yCoordinateType == CoordinatesType.CONDITION

internal fun GestureFingerMotionEntity.toDomainConditionPosition(cleanIds: Boolean): Position.Condition {
    val specificId = conditionId
    val target = when {
        conditionTargetType == ConditionTargetType.SPECIFIC && specificId != null ->
            ConditionTarget.Specific(Identifier(id = specificId, asTemporary = cleanIds))
        conditionTargetType == ConditionTargetType.SPECIFIC -> {
            Log.w(TAG, "Specific condition target without condition id for motion $id, using first detected")
            ConditionTarget.FirstDetected
        }
        else -> ConditionTarget.FirstDetected
    }

    return Position.Condition(target = target)
}

private const val TAG = "PositionMapper"
