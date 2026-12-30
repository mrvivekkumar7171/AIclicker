package com.thesoftmax.aiclicker.core.domain.model.scenario

import com.thesoftmax.aiclicker.core.base.ScenarioStats
import com.thesoftmax.aiclicker.core.base.interfaces.Identifiable
import com.thesoftmax.aiclicker.core.base.identifier.Identifier
import com.thesoftmax.aiclicker.core.domain.model.event.EventGroupSummary

/**
 * Scenario of events.
 *
 * @param id the unique identifier for the scenario.
 * @param name the name of the scenario.
 * @param detectionQuality the quality of the detection algorithm. Lower value means faster detection but poorer
 *                         quality, while higher values means better and slower detection.
 * @param randomize tells if the actions values should be randomized a bit.
 * @param computeRate the maximum amount of event loop per seconds. If 0.0, limit is disabled.
 * @param eventCount the number of events in this scenario. Default value is 0.
 * @param eventGroups the summaries of the event groups in this scenario, ordered by priority. Default value is empty.
 */
data class Scenario(
    override val id: Identifier,
    val name: String,
    val detectionQuality: Int,
    val randomize: Boolean = false,
    val keepScreenOn: Boolean = false,
    val computeRate: Double = 0.0,
    val eventCount: Int = 0,
    val stats: ScenarioStats? = null,
    val eventGroups: List<EventGroupSummary> = emptyList(),
): Identifiable
