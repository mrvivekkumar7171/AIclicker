package com.thesoftmax.aiclicker.feature.tutorial.data.mapping

import com.thesoftmax.aiclicker.feature.tutorial.domain.model.TutorialCategory
import com.thesoftmax.aiclicker.feature.tutorial.domain.model.TutorialCategory.Type.*
import com.thesoftmax.aiclicker.feature.tutorial.data.items.root.basics.actions.getActionsCategory
import com.thesoftmax.aiclicker.feature.tutorial.data.items.root.basics.actions.changecounter.getChangeCounterActionCategory
import com.thesoftmax.aiclicker.feature.tutorial.data.items.root.basics.actions.changeeventstate.getChangeEventStateActionCategory
import com.thesoftmax.aiclicker.feature.tutorial.data.items.root.basics.actions.click.getClickActionCategory
import com.thesoftmax.aiclicker.feature.tutorial.data.items.root.basics.actions.intent.getIntentActionCategory
import com.thesoftmax.aiclicker.feature.tutorial.data.items.root.basics.actions.notification.getNotificationActionCategory
import com.thesoftmax.aiclicker.feature.tutorial.data.items.root.basics.actions.pause.getPauseActionCategory
import com.thesoftmax.aiclicker.feature.tutorial.data.items.root.basics.actions.gesture.getGestureActionCategory
import com.thesoftmax.aiclicker.feature.tutorial.data.items.root.basics.actions.system.getSystemActionCategory
import com.thesoftmax.aiclicker.feature.tutorial.data.items.root.basics.actions.writetext.getWriteTextActionCategory
import com.thesoftmax.aiclicker.feature.tutorial.data.items.root.basics.getBasicsCategory
import com.thesoftmax.aiclicker.feature.tutorial.data.items.root.basics.conditions.color.getColorConditionsCategory
import com.thesoftmax.aiclicker.feature.tutorial.data.items.root.basics.conditions.getConditionsCategory
import com.thesoftmax.aiclicker.feature.tutorial.data.items.root.basics.conditions.image.getImageConditionsCategory
import com.thesoftmax.aiclicker.feature.tutorial.data.items.root.basics.conditions.number.getNumberConditionsCategory
import com.thesoftmax.aiclicker.feature.tutorial.data.items.root.basics.conditions.text.getTextConditionsCategory
import com.thesoftmax.aiclicker.feature.tutorial.data.items.root.combineconditions.getCombineConditionsCategory
import com.thesoftmax.aiclicker.feature.tutorial.data.items.root.counters.getCountersCategory
import com.thesoftmax.aiclicker.feature.tutorial.data.items.root.combineevents.getCombineEventsCategory
import com.thesoftmax.aiclicker.feature.tutorial.data.items.root.combineevents.priority.getEventsPriorityCategory
import com.thesoftmax.aiclicker.feature.tutorial.data.items.root.combineevents.state.getEventsStateCategory
import com.thesoftmax.aiclicker.feature.tutorial.data.items.root.getRootCategory


internal fun TutorialCategory.Type.toTutorialCategory(): TutorialCategory =
    when (this) {
        ACTIONS -> getActionsCategory()
        BASICS -> getBasicsCategory()
        CHANGE_COUNTER_ACTION -> getChangeCounterActionCategory()
        TOGGLE_EVENT_ACTION -> getChangeEventStateActionCategory()
        CLICK_ACTION -> getClickActionCategory()
        COLOR_CONDITION -> getColorConditionsCategory()
        COMBINE_CONDITIONS -> getCombineConditionsCategory()
        COUNTERS -> getCountersCategory()
        COMBINE_EVENTS -> getCombineEventsCategory()
        EVENTS_PRIORITY -> getEventsPriorityCategory()
        EVENTS_STATE -> getEventsStateCategory()
        IMAGE_CONDITION -> getImageConditionsCategory()
        INTENT_ACTION -> getIntentActionCategory()
        NOTIFICATION_ACTION -> getNotificationActionCategory()
        NUMBER_CONDITION -> getNumberConditionsCategory()
        PAUSE_ACTION -> getPauseActionCategory()
        ROOT -> getRootCategory()
        CONDITIONS -> getConditionsCategory()
        GESTURE_ACTION -> getGestureActionCategory()
        SYSTEM_ACTION -> getSystemActionCategory()
        TEXT_CONDITION -> getTextConditionsCategory()
        WRITE_TEXT_ACTION -> getWriteTextActionCategory()
    }
