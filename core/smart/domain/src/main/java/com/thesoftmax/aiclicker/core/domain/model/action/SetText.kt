package com.thesoftmax.aiclicker.core.domain.model.action

import com.thesoftmax.aiclicker.core.base.identifier.Identifier

data class SetText(
    override val id: Identifier,
    override val eventId: Identifier,
    override val name: String? = null,
    override var priority: Int,
    val text: String,
    val validateInput: Boolean,
) : Action() {


    override fun hashCodeNoIds(): Int =
        name.hashCode() + text.hashCode() + validateInput.hashCode()
}