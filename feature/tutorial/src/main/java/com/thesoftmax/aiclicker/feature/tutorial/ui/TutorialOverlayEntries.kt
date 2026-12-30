/*
 * Copyright (C) 2026 Kevin Buzeau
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
