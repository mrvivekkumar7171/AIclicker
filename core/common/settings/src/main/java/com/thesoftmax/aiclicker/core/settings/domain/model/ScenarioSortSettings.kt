package com.thesoftmax.aiclicker.core.settings.domain.model

data class ScenarioSortSettings(
    val type: ScenarioSortType,
    val inverted: Boolean,
    val showSmartScenario: Boolean,
    val showDumbScenario: Boolean,
)