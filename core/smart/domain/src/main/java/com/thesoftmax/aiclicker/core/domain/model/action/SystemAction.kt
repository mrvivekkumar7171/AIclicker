package com.thesoftmax.aiclicker.core.domain.model.action

import com.thesoftmax.aiclicker.core.base.identifier.Identifier

data class SystemAction(
    override val id: Identifier,
    override val eventId: Identifier,
    override val name: String?,
    override var priority: Int,
    val type: Type,
) : Action() {


    /**
     * Types of toggle of a [SystemAction].
     * Keep the same names as the db ones.
     */
    enum class Type {
        /** Execute the Android back action. */
        BACK,
        /** Return to home launcher. */
        HOME,
        /** Open recent apps screen. */
        RECENT_APPS
    }

    override fun hashCodeNoIds(): Int =
        name.hashCode() + type.hashCode()
}