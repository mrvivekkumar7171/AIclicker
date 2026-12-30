package com.thesoftmax.aiclicker.core.database.mapper

import com.thesoftmax.aiclicker.core.base.ScenarioStats
import com.thesoftmax.aiclicker.core.base.identifier.Identifier
import com.thesoftmax.aiclicker.core.database.entity.CompleteScenario
import com.thesoftmax.aiclicker.core.database.entity.EventGroupWithEvents
import com.thesoftmax.aiclicker.core.database.entity.ScenarioEntity
import com.thesoftmax.aiclicker.core.database.entity.ScenarioStatsEntity
import com.thesoftmax.aiclicker.core.database.entity.ScenarioWithEvents
import com.thesoftmax.aiclicker.core.domain.model.event.EventGroupSummary
import com.thesoftmax.aiclicker.core.domain.model.scenario.Scenario
import com.thesoftmax.aiclicker.core.domain.model.scenario.ScenarioContent

/** @return the entity equivalent of this scenario. */
internal fun Scenario.toEntity() = ScenarioEntity(
    id = id.databaseId,
    name = name,
    detectionQuality = detectionQuality,
    randomize = randomize,
    keepScreenOn = keepScreenOn,
    computeRate = computeRate,
)

/** @return the scenario for this entity. */
internal fun ScenarioWithEvents.toDomain(asDomain: Boolean = false) = Scenario(
    id = Identifier(id = scenario.id, asTemporary = asDomain),
    name = scenario.name,
    detectionQuality = scenario.detectionQuality,
    computeRate = scenario.computeRate,
    randomize = scenario.randomize,
    keepScreenOn = scenario.keepScreenOn,
    eventCount = eventGroups.sumOf { group -> group.events.size },
    stats = stats.toDomain(),
    eventGroups = eventGroups
        .sortedBy { groupWithEvents -> groupWithEvents.group.priority }
        .map { groupWithEvents -> groupWithEvents.toSummary(asDomain) },
)

/** @return the scenario for this entity. */
internal fun CompleteScenario.toDomain(cleanIds: Boolean = false): ScenarioContent =
    ScenarioContent(
        scenario = scenario.toDomain(cleanIds),
        eventGroups = eventGroups
            .map { completeGroup -> completeGroup.toDomain(cleanIds) }
            .sortedBy { group -> group.priority },
        counters = counters.map { counter -> counter.toDomain() },
    )

/** @return the scenario for this entity. */
private fun ScenarioEntity.toDomain(cleanIds: Boolean = false) = Scenario(
    id = Identifier(id = id, asTemporary = cleanIds),
    name = name,
    detectionQuality = detectionQuality,
    randomize = randomize,
    keepScreenOn = keepScreenOn,
    computeRate = computeRate,
)

private fun EventGroupWithEvents.toSummary(asDomain: Boolean) = EventGroupSummary(
    id = Identifier(id = group.id, asTemporary = asDomain),
    name = group.name,
    eventCount = events.size,
)

private fun ScenarioStatsEntity?.toDomain() =
    if (this == null) ScenarioStats(
        lastStartTimestampMs = 0,
        startCount = 0,
    ) else ScenarioStats(
        lastStartTimestampMs = lastStartTimestampMs,
        startCount = startCount,
    )