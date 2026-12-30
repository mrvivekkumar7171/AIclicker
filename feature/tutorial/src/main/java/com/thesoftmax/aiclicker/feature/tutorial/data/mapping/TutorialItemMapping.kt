package com.thesoftmax.aiclicker.feature.tutorial.data.mapping

import com.thesoftmax.aiclicker.feature.tutorial.data.items.root.basics.conditions.color.ColorConditionsTutorial
import com.thesoftmax.aiclicker.feature.tutorial.data.items.root.basics.conditions.image.ImageConditionsMovingTargetTutorial
import com.thesoftmax.aiclicker.feature.tutorial.data.items.root.basics.conditions.image.ImageConditionsStillTargetTutorial
import com.thesoftmax.aiclicker.feature.tutorial.data.items.root.basics.conditions.number.NumberConditionsStaticValueTutorial
import com.thesoftmax.aiclicker.feature.tutorial.data.items.root.basics.conditions.text.TextConditionsMovingTextTutorial
import com.thesoftmax.aiclicker.feature.tutorial.data.items.root.basics.conditions.text.TextConditionsStillTextTutorial
import com.thesoftmax.aiclicker.feature.tutorial.data.items.root.basics.conditions.TimerReachedConditionTutorial
import com.thesoftmax.aiclicker.feature.tutorial.data.items.root.combineconditions.CombineConditionsNotVisibleTargetTutorial
import com.thesoftmax.aiclicker.feature.tutorial.data.items.root.combineconditions.CombineConditionsOperatorAndTutorial
import com.thesoftmax.aiclicker.feature.tutorial.data.items.root.combineconditions.CombineConditionsOperatorOrTutorial
import com.thesoftmax.aiclicker.feature.tutorial.data.items.root.combineevents.priority.EventsPriorityTutorial
import com.thesoftmax.aiclicker.feature.tutorial.data.items.root.combineevents.state.EventsStateTutorial
import com.thesoftmax.aiclicker.feature.tutorial.data.items.root.counters.CountersBasicsTutorial
import com.thesoftmax.aiclicker.feature.tutorial.domain.model.TutorialItem
import com.thesoftmax.aiclicker.feature.tutorial.domain.model.TutorialItem.Type.*


internal fun TutorialItem.Type.toTutorialItem(): TutorialItem =
    when (this) {
        COLOR_CONDITION -> ColorConditionsTutorial

        COMBINE_CONDITIONS_NOT_VISIBLE -> CombineConditionsNotVisibleTargetTutorial
        COMBINE_CONDITIONS_OPERATOR_AND -> CombineConditionsOperatorAndTutorial
        COMBINE_CONDITIONS_OPERATOR_OR -> CombineConditionsOperatorOrTutorial

        COUNTERS_BASICS -> CountersBasicsTutorial

        EVENTS_PRIORITY -> EventsPriorityTutorial
        EVENTS_STATE -> EventsStateTutorial

        IMAGE_DETECTION_MOVING_TARGET -> ImageConditionsMovingTargetTutorial
        IMAGE_DETECTION_STILL_TARGET -> ImageConditionsStillTargetTutorial

        NUMBER_CONDITION_STATIC_VALUE -> NumberConditionsStaticValueTutorial

        TEXT_CONDITION_MOVING_TEXT -> TextConditionsMovingTextTutorial
        TEXT_CONDITION_STILL_TEXT -> TextConditionsStillTextTutorial

        TIMER_REACHED_CONDITION -> TimerReachedConditionTutorial
    }
