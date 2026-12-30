package com.thesoftmax.aiclicker.core.domain.model.action

import com.thesoftmax.aiclicker.core.base.identifier.Identifier

data class Notification(
    override val id: Identifier,
    override val eventId: Identifier,
    override val name: String? = null,
    override var priority: Int,
    val messageText: String,
    val channelImportance: Int,
) : Action() {

    override fun hashCodeNoIds(): Int =
        name.hashCode() + channelImportance.hashCode() + messageText.hashCode()

    override fun isComplete(): Boolean =
        super.isComplete() && isMessageValid()

    private fun isMessageValid(): Boolean = messageText.isNotEmpty()
}