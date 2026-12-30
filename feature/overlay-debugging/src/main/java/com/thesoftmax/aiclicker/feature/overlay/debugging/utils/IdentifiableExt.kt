package com.thesoftmax.aiclicker.feature.overlay.debugging.utils

import com.thesoftmax.aiclicker.core.base.interfaces.Identifiable

internal fun <T : Identifiable> List<T>.findWithId(dbId: Long) : T? =
    find { item -> item.id.databaseId == dbId }