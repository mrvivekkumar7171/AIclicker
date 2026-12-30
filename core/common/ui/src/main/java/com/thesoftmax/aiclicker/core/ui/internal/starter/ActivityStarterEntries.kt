package com.thesoftmax.aiclicker.core.ui.internal.starter

import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.compose.dropUnlessResumed
import androidx.lifecycle.viewmodel.compose.viewModel

import com.thesoftmax.aiclicker.core.common.overlays.navigation.OverlayBackStack
import com.thesoftmax.aiclicker.core.common.overlays.navigation.OverlayEntries
import com.thesoftmax.aiclicker.core.common.overlays.navigation.OverlayEntriesBuilder
import com.thesoftmax.aiclicker.core.common.overlays.navigation.entry
import com.thesoftmax.aiclicker.core.ui.navigation.ActivityStarterDestination

import javax.inject.Inject

internal class ActivityStarterEntries @Inject constructor(
    private val backStack: OverlayBackStack,
) : OverlayEntries {

    override fun OverlayEntriesBuilder.register() {
        entry<ActivityStarterDestination> { destination ->
            val context = LocalContext.current
            val viewModel: ActivityStarterViewModel = viewModel()

            LaunchedEffect(viewModel, destination) {
                viewModel.startActivityOnce(context, destination)
            }

            // Only clickable while RESUMED: this entry is the top of the back stack
            ActivityStarterMenu(onBackClicked = dropUnlessResumed { backStack.pop() })
        }
    }
}
