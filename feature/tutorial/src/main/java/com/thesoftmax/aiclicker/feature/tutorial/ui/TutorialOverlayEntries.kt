package com.thesoftmax.aiclicker.feature.tutorial.ui

import com.thesoftmax.aiclicker.core.common.overlays.navigation.OverlayBackStack
import com.thesoftmax.aiclicker.core.common.overlays.navigation.OverlayEntries
import com.thesoftmax.aiclicker.core.common.overlays.navigation.OverlayEntriesBuilder
import com.thesoftmax.aiclicker.core.common.overlays.navigation.entry
import com.thesoftmax.aiclicker.core.common.tutorial.domain.TutorialRepository
import com.thesoftmax.aiclicker.core.common.tutorial.domain.model.Tip
import com.thesoftmax.aiclicker.feature.tutorial.ui.dialogs.StopWithVolumeDownTipDestination
import com.thesoftmax.aiclicker.feature.tutorial.ui.dialogs.StopWithVolumeDownTipScreen
import com.thesoftmax.aiclicker.feature.tutorial.ui.overlay.TutorialSpotlightDestination
import com.thesoftmax.aiclicker.feature.tutorial.ui.overlay.TutorialSpotlightScreen
import com.thesoftmax.aiclicker.feature.tutorial.ui.slideshow.TutorialSlideshowDestination
import com.thesoftmax.aiclicker.feature.tutorial.ui.slideshow.TutorialSlideshowScreen

import javax.inject.Inject

/** The UI of the overlay destinations of the tutorial. */
internal class TutorialOverlayEntries @Inject constructor(
    private val backStack: OverlayBackStack,
    private val tutorialRepository: TutorialRepository,
) : OverlayEntries {

    override fun OverlayEntriesBuilder.register() {
        entry<StopWithVolumeDownTipDestination> { destination ->
            StopWithVolumeDownTipScreen(
                onDismissed = { dontShowAgain ->
                    if (dontShowAgain) tutorialRepository.dontShowTipAgain(Tip.STOP_WITH_VOLUME_DOWN)
                    backStack.pop()
                    destination.onDismissed()
                },
            )
        }
        entry<TutorialSlideshowDestination> { destination ->
            TutorialSlideshowScreen(
                onDismissed = {
                    backStack.pop()
                    destination.onDismissed()
                },
            )
        }
        entry<TutorialSpotlightDestination> {
            TutorialSpotlightScreen()
        }
    }
}
