package com.thesoftmax.aiclicker.core.database.mapper

import com.thesoftmax.aiclicker.core.database.entity.CoordinatesType
import com.thesoftmax.aiclicker.core.domain.model.action.position.CoordinatesValue


internal fun CoordinatesValue.toCoordinatesType(): CoordinatesType = when (this) {
    is CoordinatesValue.Literal -> CoordinatesType.LITERAL
    is CoordinatesValue.Counter -> CoordinatesType.COUNTER
}
