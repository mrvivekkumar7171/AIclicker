package com.thesoftmax.aiclicker.feature.launcher.navigation

import com.thesoftmax.aiclicker.core.base.ScenarioRef
import com.thesoftmax.aiclicker.core.common.navigation.navigator.ScenarioPickerNavigator
import com.thesoftmax.aiclicker.core.common.overlays.navigation.OverlayBackStack
import com.thesoftmax.aiclicker.feature.launcher.ui.overlay.picker.ScenarioPickerDestination

import javax.inject.Inject
import javax.inject.Singleton

@Singleton
internal class ScenarioPickerNavigatorImpl @Inject constructor(
    private val backStack: OverlayBackStack,
) : ScenarioPickerNavigator {

    override fun show(currentScenario: ScenarioRef, onPicked: (ScenarioRef) -> Unit, onDismissed: () -> Unit) {
        backStack.push(ScenarioPickerDestination(currentScenario, onPicked, onDismissed))
    }

    override fun isShown(): Boolean =
        backStack.topDestination.value is ScenarioPickerDestination
}
