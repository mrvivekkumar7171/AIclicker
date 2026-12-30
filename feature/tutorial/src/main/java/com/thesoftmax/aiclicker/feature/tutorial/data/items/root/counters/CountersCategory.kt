package com.thesoftmax.aiclicker.feature.tutorial.data.items.root.counters

import com.thesoftmax.aiclicker.feature.tutorial.R
import com.thesoftmax.aiclicker.feature.tutorial.domain.model.TutorialCategory
import com.thesoftmax.aiclicker.feature.tutorial.domain.model.TutorialItem
import com.thesoftmax.aiclicker.feature.tutorial.domain.model.TutorialSlideshow


internal fun getCountersCategory() =
    TutorialCategory(
        type = TutorialCategory.Type.COUNTERS,
        nameRes = R.string.tutorial_category_counters_name,
        shortDescriptionRes = R.string.tutorial_category_counters_desc_short,
        longDescriptionRes = R.string.tutorial_category_counters_desc_long,
        iconRes = R.drawable.ic_condition_counter_reached,
        content = listOf(
            TutorialCategory.Content.Divider,
            TutorialCategory.Content.Tutorial(TutorialItem.Type.COUNTERS_BASICS),
            TutorialCategory.Content.Slideshow(TutorialSlideshow.Type.COUNTERS_VALUE_USAGES),
        ),
    )