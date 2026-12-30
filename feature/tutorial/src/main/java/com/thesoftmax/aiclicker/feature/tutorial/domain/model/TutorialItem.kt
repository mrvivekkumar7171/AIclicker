package com.thesoftmax.aiclicker.feature.tutorial.domain.model

import com.thesoftmax.aiclicker.core.common.tutorial.domain.model.tutorial.Tutorial
import com.thesoftmax.aiclicker.core.common.tutorial.domain.model.tutorial.TutorialInfo

interface TutorialItem {

    fun getType(): Type
    fun getTutorialInfo(): TutorialInfo
    fun getTutorial(): Tutorial

    enum class Type {
        COMBINE_CONDITIONS_NOT_VISIBLE,
        COMBINE_CONDITIONS_OPERATOR_AND,
        COMBINE_CONDITIONS_OPERATOR_OR,
        COLOR_CONDITION,
        COUNTERS_BASICS,
        EVENTS_PRIORITY,
        EVENTS_STATE,
        IMAGE_DETECTION_MOVING_TARGET,
        IMAGE_DETECTION_STILL_TARGET,
        NUMBER_CONDITION_STATIC_VALUE,
        TEXT_CONDITION_MOVING_TEXT,
        TEXT_CONDITION_STILL_TEXT,
        TIMER_REACHED_CONDITION;

        fun toTutorialId(): String = name
    }

}