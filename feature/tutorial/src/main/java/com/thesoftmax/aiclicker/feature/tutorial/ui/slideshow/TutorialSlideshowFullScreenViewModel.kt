package com.thesoftmax.aiclicker.feature.tutorial.ui.slideshow

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.navigation.toRoute

import com.thesoftmax.aiclicker.feature.tutorial.domain.GetTutorialSlideshowUseCase
import com.thesoftmax.aiclicker.feature.tutorial.navigation.TutorialSlideshowRoute

import dagger.hilt.android.lifecycle.HiltViewModel

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

import javax.inject.Inject

/** ViewModel for the [TutorialSlideshowFullScreen]. */
@HiltViewModel
internal class TutorialSlideshowFullScreenViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    getTutorialSlideshow: GetTutorialSlideshowUseCase,
) : ViewModel() {

    private val slideshowType = savedStateHandle.toRoute<TutorialSlideshowRoute>().slideshowType

    val uiState: StateFlow<TutorialSlideshowUiState> =
        MutableStateFlow(checkNotNull(getTutorialSlideshow(slideshowType)).toUiState()).asStateFlow()
}
