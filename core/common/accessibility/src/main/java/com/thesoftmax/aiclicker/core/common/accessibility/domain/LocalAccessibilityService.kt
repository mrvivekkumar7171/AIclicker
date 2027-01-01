package com.thesoftmax.aiclicker.core.common.accessibility.domain

import android.content.Intent
import com.thesoftmax.aiclicker.core.domain.model.scenario.Scenario
import com.thesoftmax.aiclicker.core.dumb.domain.model.DumbScenario

interface LocalAccessibilityService {

    fun startDumbScenario(dumbScenario: DumbScenario, options: ScenarioStartOptions = ScenarioStartOptions())
    fun startSmartScenario(
        resultCode: Int,
        data: Intent,
        scenario: Scenario,
        options: ScenarioStartOptions = ScenarioStartOptions(),
    )
    fun isScenarioStarted(): Boolean = false
    fun stopScenario()
    fun release()

}