package com.thesoftmax.aiclicker.feature.tutorial.data.items.root.basics.conditions.number

import com.thesoftmax.aiclicker.feature.tutorial.R
import com.thesoftmax.aiclicker.feature.tutorial.domain.model.TutorialCategory
import com.thesoftmax.aiclicker.feature.tutorial.domain.model.TutorialItem
import com.thesoftmax.aiclicker.feature.tutorial.domain.model.TutorialSlideshow

internal fun getNumberConditionsCategory() =
    TutorialCategory(
        type = TutorialCategory.Type.NUMBER_CONDITION,
        nameRes = R.string.tutorial_category_number_condition_name,
        shortDescriptionRes = R.string.tutorial_category_number_condition_desc_short,
        longDescriptionRes = R.string.tutorial_category_number_condition_desc_long,
        iconRes = R.drawable.ic_condition_number,
        content = listOf(
            TutorialCategory.Content.Divider,
            TutorialCategory.Content.Tutorial(TutorialItem.Type.NUMBER_CONDITION_STATIC_VALUE),
            TutorialCategory.Content.Divider,
            TutorialCategory.Content.Slideshow(TutorialSlideshow.Type.NUMBER_CONDITION_DETECTION_AREA),
        ),
    )