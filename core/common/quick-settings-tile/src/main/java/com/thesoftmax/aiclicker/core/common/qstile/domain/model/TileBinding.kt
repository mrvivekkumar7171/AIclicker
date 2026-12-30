package com.thesoftmax.aiclicker.core.common.qstile.domain.model

/**
 * The binding of a scenario to a Quick Settings tile.
 *
 * @param slot the tile slot, from 1 to [com.thesoftmax.aiclicker.core.common.qstile.domain.QSTileRepository.slotCount].
 * @param scenarioId the database identifier of the scenario, in the database selected by [isSmart].
 * @param isSmart true for a smart scenario, false for a dumb one.
 * @param autoStart true to start playing the scenario as soon as it is loaded by the tile.
 * @param hideOverlay true to hide the overlay once the scenario is auto-started. Always false when [autoStart] is false.
 */
data class TileBinding(
    val slot: Int,
    val scenarioId: Long,
    val isSmart: Boolean,
    val autoStart: Boolean,
    val hideOverlay: Boolean,
)
