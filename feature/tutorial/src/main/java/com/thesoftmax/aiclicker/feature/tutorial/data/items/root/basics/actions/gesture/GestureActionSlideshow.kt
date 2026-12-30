package com.thesoftmax.aiclicker.feature.tutorial.data.items.root.basics.actions.gesture

import android.os.Build
import com.thesoftmax.aiclicker.feature.tutorial.R
import com.thesoftmax.aiclicker.feature.tutorial.domain.model.TutorialSlideshow

internal fun getGestureActionSlideshow() =
    TutorialSlideshow(
        type = TutorialSlideshow.Type.GESTURE_ACTION,
        nameRes = R.string.tutorial_slideshow_gesture_action_title,
        shortDescriptionRes = R.string.tutorial_slideshow_gesture_action_desc,
        slideshowItems = buildList {
            add(
                TutorialSlideshow.SlideshowItem(
                    tutorialTextRes = R.string.tutorial_slideshow_gesture_action_step_1_text,
                    tutorialImage = R.drawable.tutorial_instructions_gesture,
                    tutorialImageFormat = TutorialSlideshow.ImageFormat.IMAGE_LARGE,
                )
            )

            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) add(
                TutorialSlideshow.SlideshowItem(
                    tutorialTextRes = R.string.tutorial_slideshow_gesture_action_step_2_text,
                    tutorialImage = R.drawable.ic_hold_touch,
                    tutorialImageFormat = TutorialSlideshow.ImageFormat.ICON,
                )
            )
        }
    )
