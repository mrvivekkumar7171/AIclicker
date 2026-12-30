package com.thesoftmax.aiclicker.feature.tutorial.ui.slideshow

import androidx.lifecycle.ViewModel

import com.thesoftmax.aiclicker.core.common.overlays.di.OverlayViewModel
import com.thesoftmax.aiclicker.core.common.overlays.navigation.OverlayDestination

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

import javax.inject.Inject

/** ViewModel for the [TutorialSlideshowScreen]. */
@OverlayViewModel
internal class TutorialSlideshowViewModel @Inject constructor(
    destination: OverlayDestination,
) : ViewModel() {

    private val args = destination as TutorialSlideshowDestination

    val uiState: StateFlow<TutorialSlideshowUiState> =
        MutableStateFlow(args.slideshow.toUiState()).asStateFlow()
}
