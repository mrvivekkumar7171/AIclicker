package com.thesoftmax.aiclicker.feature.overlay.config.dumb.ui

import com.thesoftmax.aiclicker.core.common.overlays.navigation.OverlayBackStack
import com.thesoftmax.aiclicker.core.common.overlays.navigation.OverlayEntries
import com.thesoftmax.aiclicker.core.common.overlays.navigation.OverlayEntriesBuilder
import com.thesoftmax.aiclicker.core.common.overlays.navigation.entry
import com.thesoftmax.aiclicker.feature.overlay.config.dumb.ui.actions.click.DumbClickDestination
import com.thesoftmax.aiclicker.feature.overlay.config.dumb.ui.actions.click.DumbClickScreen
import com.thesoftmax.aiclicker.feature.overlay.config.dumb.ui.actions.click.position.DumbClickPositionSelectorDestination
import com.thesoftmax.aiclicker.feature.overlay.config.dumb.ui.actions.click.position.DumbClickPositionSelectorScreen
import com.thesoftmax.aiclicker.feature.overlay.config.dumb.ui.actions.copy.DumbActionCopyDestination
import com.thesoftmax.aiclicker.feature.overlay.config.dumb.ui.actions.copy.DumbActionCopyScreen
import com.thesoftmax.aiclicker.feature.overlay.config.dumb.ui.actions.gesture.DumbGestureDestination
import com.thesoftmax.aiclicker.feature.overlay.config.dumb.ui.actions.gesture.DumbGestureScreen
import com.thesoftmax.aiclicker.feature.overlay.config.dumb.ui.actions.gesture.editor.DumbGestureEditorDestination
import com.thesoftmax.aiclicker.feature.overlay.config.dumb.ui.actions.gesture.editor.DumbGestureEditorScreen
import com.thesoftmax.aiclicker.feature.overlay.config.dumb.ui.actions.pause.DumbPauseDestination
import com.thesoftmax.aiclicker.feature.overlay.config.dumb.ui.actions.pause.DumbPauseScreen
import com.thesoftmax.aiclicker.feature.overlay.config.dumb.ui.actions.selection.DumbActionTypeSelectionDestination
import com.thesoftmax.aiclicker.feature.overlay.config.dumb.ui.actions.selection.DumbActionTypeSelectionScreen
import com.thesoftmax.aiclicker.feature.overlay.config.dumb.ui.brief.DumbScenarioBriefDestination
import com.thesoftmax.aiclicker.feature.overlay.config.dumb.ui.brief.DumbScenarioBriefScreen
import com.thesoftmax.aiclicker.feature.overlay.config.dumb.ui.mainmenu.DumbMainMenuDestination
import com.thesoftmax.aiclicker.feature.overlay.config.dumb.ui.mainmenu.DumbMainMenuScreen
import com.thesoftmax.aiclicker.feature.overlay.config.dumb.ui.scenario.DumbScenarioDestination
import com.thesoftmax.aiclicker.feature.overlay.config.dumb.ui.scenario.DumbScenarioScreen

import javax.inject.Inject

/** The UI of the overlay destinations of the dumb scenario configuration. */
internal class DumbConfigOverlayEntries @Inject constructor(
    private val backStack: OverlayBackStack,
) : OverlayEntries {

    override fun OverlayEntriesBuilder.register() {
        entry<DumbMainMenuDestination> { destination ->
            DumbMainMenuScreen(backStack = backStack, onStopClicked = destination.onStopClicked)
        }
        entry<DumbScenarioBriefDestination> { destination ->
            DumbScenarioBriefScreen(backStack = backStack, destination = destination)
        }
        entry<DumbScenarioDestination> { destination ->
            DumbScenarioScreen(backStack = backStack, destination = destination)
        }
        entry<DumbClickDestination> { destination ->
            DumbClickScreen(backStack = backStack, destination = destination)
        }
        entry<DumbClickPositionSelectorDestination> { destination ->
            DumbClickPositionSelectorScreen(backStack = backStack, destination = destination)
        }
        entry<DumbGestureDestination> { destination ->
            DumbGestureScreen(backStack = backStack, destination = destination)
        }
        entry<DumbGestureEditorDestination> { destination ->
            DumbGestureEditorScreen(backStack = backStack, destination = destination)
        }
        entry<DumbPauseDestination> { destination ->
            DumbPauseScreen(backStack = backStack, destination = destination)
        }
        entry<DumbActionCopyDestination> { destination ->
            DumbActionCopyScreen(backStack = backStack, destination = destination)
        }
        entry<DumbActionTypeSelectionDestination> { destination ->
            DumbActionTypeSelectionScreen(backStack = backStack, destination = destination)
        }
    }
}
