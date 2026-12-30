package com.thesoftmax.aiclicker.core.common.navigation.navigator

import android.content.Context
import androidx.annotation.MainThread
import com.thesoftmax.aiclicker.core.common.navigation.NavigationEntryPoint
import com.thesoftmax.aiclicker.core.common.overlays.navigation.OverlayBackStack
import com.thesoftmax.aiclicker.core.domain.model.condition.ScreenCondition
import com.thesoftmax.aiclicker.core.domain.model.event.Event
import com.thesoftmax.aiclicker.core.domain.model.scenario.Scenario
import dagger.hilt.EntryPoints

interface DebuggingNavigator {

    /** Push the dialog displaying the last debug report. */
    @MainThread
    fun pushDebugReportDialog(backStack: OverlayBackStack)

    /** Push the menu trying [triedElement] on the current screen, until it is closed. */
    @MainThread
    fun pushTryEventMenu(backStack: OverlayBackStack, scenario: Scenario, triedElement: Event)

    /**
     * Push the menu trying [condition] on the current screen, until it is closed.
     *
     * @param onNewThresholdSelected called with the threshold selected by the user once the menu is closed, after it
     *                               is popped.
     */
    @MainThread
    fun pushTryConditionMenu(
        backStack: OverlayBackStack,
        scenario: Scenario,
        condition: ScreenCondition,
        onNewThresholdSelected: (Int) -> Unit,
    )
}

fun Context.getDebuggingNavigator(): DebuggingNavigator =
    EntryPoints
        .get(applicationContext, NavigationEntryPoint::class.java)
        .debuggingNavigator()
