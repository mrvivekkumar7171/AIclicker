package com.thesoftmax.aiclicker.core.database.mapper

import com.thesoftmax.aiclicker.core.base.ScenarioStats
import com.thesoftmax.aiclicker.core.database.entity.ScenarioEntity
import com.thesoftmax.aiclicker.core.domain.model.event.EventGroupSummary
import com.thesoftmax.aiclicker.core.domain.model.scenario.Scenario

internal object ScenarioTestsData {

    /* ------- Scenario Data ------- */

    const val SCENARIO_ID = 42L
    const val SCENARIO_NAME = "ClickScenario"
    const val SCENARIO_DETECTION_QUALITY = 500
    const val SCENARIO_RANDOMIZE = false

    fun getNewScenarioEntity(
        id: Long = SCENARIO_ID,
        name: String = SCENARIO_NAME,
        detectionQuality: Int = SCENARIO_DETECTION_QUALITY,
        randomize: Boolean = SCENARIO_RANDOMIZE,
    ) = ScenarioEntity(id, name, detectionQuality, 0.0, randomize)

    fun getNewScenario(
        id: Long = SCENARIO_ID,
        name: String = SCENARIO_NAME,
        detectionQuality: Int = SCENARIO_DETECTION_QUALITY,
        randomize: Boolean = SCENARIO_RANDOMIZE,
        keepScreenOn: Boolean = false,
        eventCount: Int = 0,
        stats: ScenarioStats? = null,
        eventGroups: List<EventGroupSummary> = emptyList(),
    ) = Scenario(id.asIdentifier(), name, detectionQuality, randomize, keepScreenOn, 0.0, eventCount, stats, eventGroups)

    fun defaultStats(): ScenarioStats =
        ScenarioStats(lastStartTimestampMs=0, startCount=0)
}