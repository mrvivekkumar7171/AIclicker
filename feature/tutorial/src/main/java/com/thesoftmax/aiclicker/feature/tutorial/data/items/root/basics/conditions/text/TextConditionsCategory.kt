package com.thesoftmax.aiclicker.feature.tutorial.data.items.root.basics.conditions.text

import com.thesoftmax.aiclicker.feature.tutorial.R
import com.thesoftmax.aiclicker.feature.tutorial.domain.model.TutorialCategory
import com.thesoftmax.aiclicker.feature.tutorial.domain.model.TutorialItem
import com.thesoftmax.aiclicker.feature.tutorial.domain.model.TutorialSlideshow

internal fun getTextConditionsCategory() =
    TutorialCategory(
        type = TutorialCategory.Type.TEXT_CONDITION,
        nameRes = R.string.tutorial_category_text_condition_name,
        shortDescriptionRes = R.string.tutorial_category_text_condition_desc_short,
        longDescriptionRes = R.string.tutorial_category_text_condition_desc_long,
        iconRes = R.drawable.ic_condition_text,
        content = listOf(
            TutorialCategory.Content.Divider,
            TutorialCategory.Content.Tutorial(TutorialItem.Type.TEXT_CONDITION_STILL_TEXT),
            TutorialCategory.Content.Tutorial(TutorialItem.Type.TEXT_CONDITION_MOVING_TEXT),
            TutorialCategory.Content.Divider,
            TutorialCategory.Content.Slideshow(TutorialSlideshow.Type.TEXT_CONDITION_DETECTION_AREA),
        ),
    )