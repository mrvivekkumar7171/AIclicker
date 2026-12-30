/*
 * Copyright (C) 2025 Kevin Buzeau
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License
 * along with this program.  If not, see <http://www.gnu.org/licenses/>.
 */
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
