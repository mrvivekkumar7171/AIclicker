package com.thesoftmax.aiclicker.core.domain.model.action.toggleevent

import com.thesoftmax.aiclicker.core.base.identifier.Identifier
import com.thesoftmax.aiclicker.core.base.interfaces.Completable
import com.thesoftmax.aiclicker.core.base.interfaces.Identifiable
import com.thesoftmax.aiclicker.core.domain.model.action.ToggleEvent

/**
 * Toggle applied by a [ToggleEvent] action.
 *
 * @param toggleTarget the kind of item targeted by this toggle.
 * @param toggleTargetId the identifier of the targeted item: an event or an event group, depending on [toggleTarget].
 */
data class EventToggle(
    override val id: Identifier,
    val actionId: Identifier,
    val toggleTarget: ToggleTarget,
    val toggleTargetId: Identifier?,
    val toggleType: ToggleEvent.ToggleType,
): Identifiable, Completable {

    override fun isComplete(): Boolean = true
}