package com.thesoftmax.aiclicker.feature.tutorial.navigation

import android.util.Log

import com.thesoftmax.aiclicker.core.common.navigation.navigator.TutorialNavigator
import com.thesoftmax.aiclicker.core.common.overlays.navigation.OverlayBackStack
import com.thesoftmax.aiclicker.core.common.tutorial.domain.model.Tip
import com.thesoftmax.aiclicker.feature.tutorial.domain.GetTutorialSlideshowUseCase
import com.thesoftmax.aiclicker.feature.tutorial.domain.model.TutorialSlideshow
import com.thesoftmax.aiclicker.feature.tutorial.ui.dialogs.StopWithVolumeDownTipDestination
import com.thesoftmax.aiclicker.feature.tutorial.ui.slideshow.TutorialSlideshowDestination

import javax.inject.Inject

internal class TutorialNavigatorImpl @Inject constructor(
    private val getTutorialSlideshow: GetTutorialSlideshowUseCase,
) : TutorialNavigator {

    override fun pushTip(backStack: OverlayBackStack, tip: Tip, onDismissed: () -> Unit) {
        when (tip) {
            Tip.STOP_WITH_VOLUME_DOWN -> backStack.push(StopWithVolumeDownTipDestination(onDismissed))
            Tip.IMAGE_CAPTURE ->
                backStack.pushSlideshow(TutorialSlideshow.Type.IMAGE_CONDITION_CAPTURE, onDismissed = onDismissed)
            Tip.IMAGE_DETECTION_AREA ->
                backStack.pushSlideshow(TutorialSlideshow.Type.IMAGE_CONDITION_DETECTION_AREA, 1..1, onDismissed)
            Tip.NUMBER_DETECTION_AREA ->
                backStack.pushSlideshow(TutorialSlideshow.Type.NUMBER_CONDITION_DETECTION_AREA, onDismissed = onDismissed)
            Tip.TEXT_DETECTION_AREA ->
                backStack.pushSlideshow(TutorialSlideshow.Type.TEXT_CONDITION_DETECTION_AREA, onDismissed = onDismissed)
            Tip.ACTIONS_BRIEF ->
                backStack.pushSlideshow(TutorialSlideshow.Type.ACTIONS_LIST, onDismissed = onDismissed)
            Tip.SCREEN_CONDITION_BRIEF ->
                backStack.pushSlideshow(TutorialSlideshow.Type.SCREEN_CONDITIONS_LIST, onDismissed = onDismissed)
            Tip.EVENTS_PRIORITY ->
                backStack.pushSlideshow(TutorialSlideshow.Type.EVENTS_PRIORITY_BASICS, onDismissed = onDismissed)
        }
    }

    private fun OverlayBackStack.pushSlideshow(
        type: TutorialSlideshow.Type,
        pageRange: IntRange? = null,
        onDismissed: () -> Unit,
    ) {
        val slideshow = getTutorialSlideshow(type, pageRange)
        if (slideshow == null) {
            Log.e(TAG, "Can't show slideshow $type, page range is invalid: $pageRange")
            return
        }

        push(TutorialSlideshowDestination(slideshow, onDismissed))
    }
}

private const val TAG = "TutorialNavigator"
