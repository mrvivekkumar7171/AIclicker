package com.thesoftmax.aiclicker.feature.overlay.debugging.navigation

import com.thesoftmax.aiclicker.core.common.navigation.navigator.DebuggingNavigator
import com.thesoftmax.aiclicker.core.common.overlays.navigation.OverlayBackStack
import com.thesoftmax.aiclicker.core.domain.model.condition.ScreenCondition
import com.thesoftmax.aiclicker.core.domain.model.event.Event
import com.thesoftmax.aiclicker.core.domain.model.scenario.Scenario
import com.thesoftmax.aiclicker.feature.overlay.debugging.ui.dialog.live.conditiontry.TryImageConditionDestination
import com.thesoftmax.aiclicker.feature.overlay.debugging.ui.dialog.live.eventtry.TryEventDestination
import com.thesoftmax.aiclicker.feature.overlay.debugging.ui.dialog.report.DebugReportDestination
import javax.inject.Inject


internal class DebuggingNavigatorImpl @Inject constructor() : DebuggingNavigator {

    override fun pushDebugReportDialog(backStack: OverlayBackStack) {
        backStack.push(DebugReportDestination)
    }

    override fun pushTryEventMenu(backStack: OverlayBackStack, scenario: Scenario, triedElement: Event) {
        backStack.push(TryEventDestination(scenario, triedElement))
    }

    override fun pushTryConditionMenu(
        backStack: OverlayBackStack,
        scenario: Scenario,
        condition: ScreenCondition,
        onNewThresholdSelected: (Int) -> Unit,
    ) {
        backStack.push(TryImageConditionDestination(scenario, condition, onNewThresholdSelected))
    }
}
