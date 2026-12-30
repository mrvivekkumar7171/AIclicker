package com.thesoftmax.aiclicker.core.processing.data.processor.state

import com.thesoftmax.aiclicker.core.base.identifier.Identifier
import com.thesoftmax.aiclicker.core.domain.model.event.Event
import kotlin.math.max

interface ICooldownsState {

    /**
     * Start the cooldown of the event, if it has one.
     *
     * @param event the event to start the cooldown of. Only a [Event] has a cooldown of its own.
     * @param startTimeMs the timestamp the cooldown starts from. Can be in the past, the cooldown duration is then
     * reduced by the elapsed time.
     * @param minDurationMs the minimum duration of the cooldown, applied even if the event has no cooldown of its own.
     */
    fun startCooldownIfNeeded(event: Event, startTimeMs: Long, minDurationMs: Long = 0L)
    fun removeCooldown(event: Event)
    fun isCooldownRunning(event: Event): Boolean
}

internal class CooldownsState : ICooldownsState {

    /** Map of event ids to their cooldown end timestamps in ms. */
    private val activeCooldowns: MutableMap<Identifier, Long> = mutableMapOf()

    override fun startCooldownIfNeeded(event: Event, startTimeMs: Long, minDurationMs: Long) {
        val durationMs = max(event.cooldownMs, minDurationMs)
        activeCooldowns[event.id] = max(1, startTimeMs + durationMs)
    }

    override fun removeCooldown(event: Event) {
        activeCooldowns.remove(event.id)
    }

    override fun isCooldownRunning(event: Event): Boolean {
        val activeCooldownEnd = activeCooldowns[event.id] ?: return false // No cooldown found
        if (System.currentTimeMillis() < activeCooldownEnd) return true // Cooldown is running

        activeCooldowns.remove(event.id)
        return false // Cooldown has ended
    }

}
