package com.thesoftmax.aiclicker.core.database.mapper

import com.thesoftmax.aiclicker.core.base.identifier.Identifier

internal fun Long.asIdentifier() = Identifier(
    databaseId = this,
    tempId = if (this == 0L) 1L else null,
)