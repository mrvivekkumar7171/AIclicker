package com.thesoftmax.aiclicker.core.ui.internal.moveto

import com.thesoftmax.aiclicker.core.common.overlays.navigation.OverlayBackStack
import com.thesoftmax.aiclicker.core.common.overlays.navigation.OverlayEntries
import com.thesoftmax.aiclicker.core.common.overlays.navigation.OverlayEntriesBuilder
import com.thesoftmax.aiclicker.core.common.overlays.navigation.entry
import com.thesoftmax.aiclicker.core.ui.navigation.MoveToDialogDestination

import javax.inject.Inject

internal class MoveToDialogEntries @Inject constructor(
    private val backStack: OverlayBackStack,
) : OverlayEntries {

    override fun OverlayEntriesBuilder.register() {
        entry<MoveToDialogDestination> { destination ->
            MoveToScreen(destination = destination, backStack = backStack)
        }
    }
}
