package com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.model

import com.thesoftmax.aiclicker.core.domain.model.event.EventGroup
import com.thesoftmax.aiclicker.core.domain.model.scenario.Scenario

data class EditedScenarioState(
    val scenario: Scenario,
    val eventGroups: List<EventGroup>,
)