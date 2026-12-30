package com.thesoftmax.aiclicker.core.base.interfaces

import com.thesoftmax.aiclicker.core.base.identifier.Identifier

interface Identifiable {
    val id: Identifier

    fun getDatabaseId(): Long = id.databaseId
    fun getDomainId(): Long? = id.tempId
}