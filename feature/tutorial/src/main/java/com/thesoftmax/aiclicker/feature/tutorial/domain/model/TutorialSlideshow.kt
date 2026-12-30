package com.thesoftmax.aiclicker.feature.tutorial.domain.model

import androidx.annotation.DrawableRes
import androidx.annotation.Keep
import androidx.annotation.StringRes


data class TutorialSlideshow(
    val type: Type,
    @field:StringRes val nameRes: Int,
    @field:StringRes val shortDescriptionRes: Int,
    val slideshowItems: List<SlideshowItem>,
) {

    data class SlideshowItem(
        @field:StringRes val tutorialTextRes: Int,
        @field:DrawableRes val tutorialImage: Int,
        val tutorialImageFormat: ImageFormat,
    )

    enum class ImageFormat(val widthDp: Int, val heightDp: Int, val marginDp: Int = 0) {
        ICON(48, 48, 16),
        IMAGE_SQUARE(128, 128),
        IMAGE_LARGE(256, 128),
        IMAGE_PORTRAIT(128, 256),
    }

    /** Used as a navigation route argument: Navigation resolves it by class name, so R8 must keep it. */
    @Keep
    enum class Type {
        ACTIONS_LIST,
        BROADCAST_RECEIVED_CONDITION,
        CHANGE_COUNTER_ACTION,
        CLICK_ACTION_OFFSET,
        CLICK_ACTION_TARGET,
        COMBINE_CONDITIONS_ORDERING,
        COUNTER_REACHED_CONDITION,
        COUNTERS_VALUE_USAGES,
        EVENTS_STATE_BASICS,
        EVENTS_PRIORITY_BASICS,
        EVENTS_RELOADING,
        IMAGE_CONDITION_CAPTURE,
        IMAGE_CONDITION_DETECTION_AREA,
        INTENT_ACTION,
        NOTIFICATION_ACTION,
        NUMBER_CONDITION_DETECTION_AREA,
        PAUSE_ACTION,
        SCREEN_CONDITIONS_LIST,
        SCREEN_CONDITIONS_TYPE,
        SCREEN_CONDITIONS_DETECTION_THRESHOLD,
        GESTURE_ACTION,
        SYSTEM_ACTION,
        TOGGLE_EVENT_ACTION,
        TEXT_CONDITION_DETECTION_AREA,
        WRITE_TEXT_ACTION,
    }
}