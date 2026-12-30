package com.thesoftmax.aiclicker.feature.tutorial.data.items.root.combineconditions

import com.thesoftmax.aiclicker.feature.tutorial.R
import com.thesoftmax.aiclicker.feature.tutorial.domain.model.TutorialCategory
import com.thesoftmax.aiclicker.feature.tutorial.domain.model.TutorialItem
import com.thesoftmax.aiclicker.feature.tutorial.domain.model.TutorialSlideshow


internal fun getCombineConditionsCategory() =
    TutorialCategory(
        type = TutorialCategory.Type.COMBINE_CONDITIONS,
        nameRes = R.string.tutorial_category_combine_conditions_name,
        shortDescriptionRes = R.string.tutorial_category_combine_conditions_desc_short,
        longDescriptionRes = R.string.tutorial_category_combine_conditions_desc_long,
        iconRes = R.drawable.ic_condition,
        content = listOf(
            TutorialCategory.Content.Divider,
            TutorialCategory.Content.Tutorial(TutorialItem.Type.COMBINE_CONDITIONS_OPERATOR_AND),
            TutorialCategory.Content.Tutorial(TutorialItem.Type.COMBINE_CONDITIONS_OPERATOR_OR),
            TutorialCategory.Content.Tutorial(TutorialItem.Type.COMBINE_CONDITIONS_NOT_VISIBLE),
            TutorialCategory.Content.Divider,
            TutorialCategory.Content.Slideshow(TutorialSlideshow.Type.COMBINE_CONDITIONS_ORDERING),
        ),
    )