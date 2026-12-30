package com.thesoftmax.aiclicker.feature.tutorial.data.items.root.basics.conditions.image

import com.thesoftmax.aiclicker.feature.tutorial.R
import com.thesoftmax.aiclicker.feature.tutorial.domain.model.TutorialCategory
import com.thesoftmax.aiclicker.feature.tutorial.domain.model.TutorialItem
import com.thesoftmax.aiclicker.feature.tutorial.domain.model.TutorialSlideshow

internal fun getImageConditionsCategory() =
    TutorialCategory(
        type = TutorialCategory.Type.IMAGE_CONDITION,
        nameRes = R.string.tutorial_category_image_condition_name,
        shortDescriptionRes = R.string.tutorial_category_image_condition_desc_short,
        longDescriptionRes = R.string.tutorial_category_image_condition_desc_long,
        iconRes = R.drawable.ic_condition,
        content = listOf(
            TutorialCategory.Content.Divider,
            TutorialCategory.Content.Tutorial(TutorialItem.Type.IMAGE_DETECTION_STILL_TARGET),
            TutorialCategory.Content.Tutorial(TutorialItem.Type.IMAGE_DETECTION_MOVING_TARGET),
            TutorialCategory.Content.Divider,
            TutorialCategory.Content.Slideshow(TutorialSlideshow.Type.IMAGE_CONDITION_CAPTURE),
            TutorialCategory.Content.Slideshow(TutorialSlideshow.Type.IMAGE_CONDITION_DETECTION_AREA),
        ),
    )