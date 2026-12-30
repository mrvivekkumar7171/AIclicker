package com.thesoftmax.aiclicker.feature.tutorial.domain.model

import androidx.annotation.DrawableRes
import androidx.annotation.Keep
import androidx.annotation.StringRes

data class TutorialCategory(
    val type: Type,
    @field:StringRes val nameRes: Int,
    @field:StringRes val shortDescriptionRes: Int,
    @field:StringRes val longDescriptionRes: Int,
    @field:DrawableRes val iconRes: Int,
    val content: List<Content>,
) {

    sealed interface Content {
        data object Divider : Content
        data class Category(val type: Type) : Content
        data class Tutorial(val type: TutorialItem.Type) : Content
        data class Slideshow(val type: TutorialSlideshow.Type) : Content
    }

    /** Used as a navigation route argument: Navigation resolves it by class name, so R8 must keep it. */
    @Keep
    enum class Type {
        ACTIONS,
        BASICS,
        CHANGE_COUNTER_ACTION,
        CLICK_ACTION,
        COLOR_CONDITION,
        COMBINE_CONDITIONS,
        COUNTERS,
        COMBINE_EVENTS,
        EVENTS_PRIORITY,
        EVENTS_STATE,
        IMAGE_CONDITION,
        INTENT_ACTION,
        NOTIFICATION_ACTION,
        NUMBER_CONDITION,
        PAUSE_ACTION,
        ROOT,
        CONDITIONS,
        GESTURE_ACTION,
        SYSTEM_ACTION,
        TEXT_CONDITION,
        TOGGLE_EVENT_ACTION,
        WRITE_TEXT_ACTION,
    }
}
