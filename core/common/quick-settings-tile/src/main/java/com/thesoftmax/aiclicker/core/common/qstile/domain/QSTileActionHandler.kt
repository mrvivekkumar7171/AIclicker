package com.thesoftmax.aiclicker.core.common.qstile.domain

import android.content.Intent

import com.thesoftmax.aiclicker.core.common.accessibility.domain.ScenarioStartOptions
import com.thesoftmax.aiclicker.core.domain.model.scenario.Scenario
import com.thesoftmax.aiclicker.core.dumb.domain.model.DumbScenario

interface QSTileActionHandler {
    fun isRunning(): Boolean
    fun startDumbScenario(dumbScenario: DumbScenario, options: ScenarioStartOptions)
    fun startSmartScenario(resultCode: Int, data: Intent, scenario: Scenario, options: ScenarioStartOptions)
    fun stop()
}
