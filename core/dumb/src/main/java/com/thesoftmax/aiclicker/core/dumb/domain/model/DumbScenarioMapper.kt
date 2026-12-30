package com.thesoftmax.aiclicker.core.dumb.domain.model

import com.thesoftmax.aiclicker.core.base.ScenarioStats
import com.thesoftmax.aiclicker.core.base.identifier.Identifier
import com.thesoftmax.aiclicker.core.dumb.data.database.DumbScenarioEntity
import com.thesoftmax.aiclicker.core.dumb.data.database.DumbScenarioStatsEntity
import com.thesoftmax.aiclicker.core.dumb.data.database.DumbScenarioWithActions

internal fun DumbScenarioWithActions.toDomain(asDomain: Boolean = false): DumbScenario =
    DumbScenario(
        id = Identifier(id = scenario.id, asTemporary = asDomain),
        name = scenario.name,
        repeatCount = scenario.repeatCount,
        isRepeatInfinite = scenario.isRepeatInfinite,
        maxDurationMin = scenario.maxDurationMin,
        isDurationInfinite = scenario.isDurationInfinite,
        randomize = scenario.randomize,
        dumbActions = dumbActions
            .sortedBy { it.action.priority }
            .map { dumbAction -> dumbAction.toDomain(asDomain) },
        stats = stats.toDomain(),
    )

internal fun DumbScenario.toEntity(): DumbScenarioEntity =
    DumbScenarioEntity(
        id = id.databaseId,
        name = name,
        repeatCount = repeatCount,
        isRepeatInfinite = isRepeatInfinite,
        maxDurationMin = maxDurationMin,
        isDurationInfinite = isDurationInfinite,
        randomize = randomize,
    )


private fun DumbScenarioStatsEntity?.toDomain() =
    if (this == null) ScenarioStats(
        lastStartTimestampMs = 0,
        startCount = 0,
    ) else ScenarioStats(
        lastStartTimestampMs = lastStartTimestampMs,
        startCount = startCount,
    )