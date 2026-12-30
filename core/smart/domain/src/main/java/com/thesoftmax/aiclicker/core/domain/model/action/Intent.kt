package com.thesoftmax.aiclicker.core.domain.model.action

import android.content.ComponentName
import com.thesoftmax.aiclicker.core.base.identifier.Identifier
import com.thesoftmax.aiclicker.core.domain.model.action.intent.IntentExtra
import com.thesoftmax.aiclicker.core.domain.model.action.intent.IntentTarget

/**
 * Intent action.
 *
 * @param id the unique identifier for the action.
 * @param eventId the identifier of the event for this action.
 * @param name the name of the action.
 * @param target what this intent interacts with.
 * @param isBroadcast true if this intent should be a broadcast, false for a startActivity. Not used for a third party
 *                    app.
 * @param intentAction the action of the intent. Not used for a third party app.
 * @param componentName the component name for the intent. Can be null for a broadcast. Not used for a third party app.
 * @param flags the flags for the intent. Not used for a third party app.
 * @param extras the list of extras to sent with the intent.
 * @param appMessage third party apps only: the message to send, such as the Tasker task name or the event name.
 */
data class Intent(
    override val id: Identifier,
    override val eventId: Identifier,
    override val name: String? = null,
    override var priority: Int,
    val target: IntentTarget,
    val isBroadcast: Boolean,
    val intentAction: String? = null,
    val componentName: ComponentName? = null,
    val flags: Int? = null,
    val extras: List<IntentExtra<out Any>>? = null,
    val appMessage: String? = null,
) : Action() {

    override fun isComplete(): Boolean {
        if (!super.isComplete()) return false

        if (extras?.all { extra -> extra.isComplete() } == false) return false

        return if (target.app != null) !appMessage.isNullOrEmpty()
        else intentAction != null && flags != null
    }

    override fun hashCodeNoIds(): Int =
        name.hashCode() + target.hashCode() + isBroadcast.hashCode() + intentAction.hashCode() +
                componentName.hashCode() + flags.hashCode() + extras.hashCode() + appMessage.hashCode()
}