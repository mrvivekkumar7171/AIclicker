package com.thesoftmax.aiclicker.core.dumb.engine

import com.thesoftmax.aiclicker.core.base.identifier.Identifier
import com.thesoftmax.aiclicker.core.dumb.domain.model.DumbAction
import com.thesoftmax.aiclicker.core.dumb.domain.model.DumbAction.DumbClick
import com.thesoftmax.aiclicker.core.dumb.domain.model.DumbAction.DumbGesture
import com.thesoftmax.aiclicker.core.dumb.domain.model.DumbAction.DumbPause
import com.thesoftmax.aiclicker.core.dumb.domain.model.DumbScenario

internal fun DumbAction.toDumbScenarioTry(): DumbScenario {
    val scenarioId = Identifier(databaseId = 1L)

    return DumbScenario(
        id = scenarioId,
        name = "Try",
        repeatCount = 1,
        isRepeatInfinite = false,
        maxDurationMin = 1,
        isDurationInfinite = false,
        randomize = false,
        dumbActions = listOf(toFiniteDumbAction(scenarioId))
    )
}

private fun DumbAction.toFiniteDumbAction(scenarioId: Identifier): DumbAction =
    when (this) {
        is DumbClick -> copy(
            scenarioId = scenarioId,
            isRepeatInfinite = false,
        )
        is DumbGesture -> copy(
            scenarioId = scenarioId,
            isRepeatInfinite = false,
        )
        is DumbPause -> copy(
            scenarioId = scenarioId
        )
    }