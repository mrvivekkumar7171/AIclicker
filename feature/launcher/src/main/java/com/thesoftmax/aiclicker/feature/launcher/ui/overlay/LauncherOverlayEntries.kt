package com.thesoftmax.aiclicker.feature.launcher.ui.overlay

import com.thesoftmax.aiclicker.core.common.overlays.navigation.OverlayBackStack
import com.thesoftmax.aiclicker.core.common.overlays.navigation.OverlayEntries
import com.thesoftmax.aiclicker.core.common.overlays.navigation.OverlayEntriesBuilder
import com.thesoftmax.aiclicker.core.common.overlays.navigation.entry
import com.thesoftmax.aiclicker.feature.launcher.ui.overlay.picker.ScenarioPickerDestination
import com.thesoftmax.aiclicker.feature.launcher.ui.overlay.picker.ScenarioPickerScreen

import javax.inject.Inject

/** The UI of the overlay destinations of the launcher. */
internal class LauncherOverlayEntries @Inject constructor(
    private val backStack: OverlayBackStack,
) : OverlayEntries {

    override fun OverlayEntriesBuilder.register() {
        entry<ScenarioPickerDestination> { destination ->
            ScenarioPickerScreen(backStack = backStack, destination = destination)
        }
    }
}
