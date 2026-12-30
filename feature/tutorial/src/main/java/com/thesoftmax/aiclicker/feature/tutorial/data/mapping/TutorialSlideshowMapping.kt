package com.thesoftmax.aiclicker.feature.tutorial.data.mapping

import com.thesoftmax.aiclicker.feature.tutorial.data.items.root.basics.actions.getActionsListSlideshow
import com.thesoftmax.aiclicker.feature.tutorial.data.items.root.basics.actions.changecounter.getChangeCounterActionSlideshow
import com.thesoftmax.aiclicker.feature.tutorial.data.items.root.basics.actions.click.getClickActionOffsetSlideshow
import com.thesoftmax.aiclicker.feature.tutorial.data.items.root.basics.actions.click.getClickActionTargetSlideshow
import com.thesoftmax.aiclicker.feature.tutorial.data.items.root.basics.actions.pause.getPauseActionSlideshow
import com.thesoftmax.aiclicker.feature.tutorial.data.items.root.basics.actions.gesture.getGestureActionSlideshow
import com.thesoftmax.aiclicker.feature.tutorial.data.items.root.basics.actions.intent.getIntentActionSlideshow
import com.thesoftmax.aiclicker.feature.tutorial.data.items.root.basics.actions.notification.getNotificationActionSlideshow
import com.thesoftmax.aiclicker.feature.tutorial.data.items.root.basics.actions.changeeventstate.getChangeEventStateActionSlideshow
import com.thesoftmax.aiclicker.feature.tutorial.data.items.root.basics.actions.system.getSystemActionSlideshow
import com.thesoftmax.aiclicker.feature.tutorial.data.items.root.basics.actions.writetext.getWriteTextActionSlideshow
import com.thesoftmax.aiclicker.feature.tutorial.data.items.root.basics.conditions.getScreenConditionsListSlideshow
import com.thesoftmax.aiclicker.feature.tutorial.data.items.root.basics.conditions.getScreenConditionsThresholdSlideshow
import com.thesoftmax.aiclicker.feature.tutorial.data.items.root.basics.conditions.getScreenConditionsTypeSlideshow
import com.thesoftmax.aiclicker.feature.tutorial.data.items.root.basics.conditions.image.getImageConditionsCaptureSlideshow
import com.thesoftmax.aiclicker.feature.tutorial.data.items.root.basics.conditions.image.getImageConditionsDetectionAreaSlideshow
import com.thesoftmax.aiclicker.feature.tutorial.data.items.root.basics.conditions.number.getNumberConditionsDetectionAreaSlideshow
import com.thesoftmax.aiclicker.feature.tutorial.data.items.root.basics.conditions.text.getTextConditionsDetectionAreaSlideshow
import com.thesoftmax.aiclicker.feature.tutorial.data.items.root.basics.conditions.getBroadcastReceivedSlideshow
import com.thesoftmax.aiclicker.feature.tutorial.data.items.root.basics.conditions.getCounterReachedSlideshow
import com.thesoftmax.aiclicker.feature.tutorial.data.items.root.combineconditions.getCombineConditionsOrderingSlideshow
import com.thesoftmax.aiclicker.feature.tutorial.data.items.root.combineevents.getEventsReloadingSlideshow
import com.thesoftmax.aiclicker.feature.tutorial.data.items.root.combineevents.state.getEventsStateBasicsSlideshow
import com.thesoftmax.aiclicker.feature.tutorial.data.items.root.combineevents.priority.getEventsPrioritySlideshow
import com.thesoftmax.aiclicker.feature.tutorial.data.items.root.counters.getCountersValueUsagesSlideshow
import com.thesoftmax.aiclicker.feature.tutorial.domain.model.TutorialSlideshow
import com.thesoftmax.aiclicker.feature.tutorial.domain.model.TutorialSlideshow.Type.*


internal fun TutorialSlideshow.Type.toTutorialSlideshow(): TutorialSlideshow =
    when (this) {
        ACTIONS_LIST -> getActionsListSlideshow()
        BROADCAST_RECEIVED_CONDITION -> getBroadcastReceivedSlideshow()
        CHANGE_COUNTER_ACTION -> getChangeCounterActionSlideshow()
        CLICK_ACTION_OFFSET -> getClickActionOffsetSlideshow()
        CLICK_ACTION_TARGET -> getClickActionTargetSlideshow()
        COMBINE_CONDITIONS_ORDERING -> getCombineConditionsOrderingSlideshow()
        COUNTER_REACHED_CONDITION -> getCounterReachedSlideshow()
        COUNTERS_VALUE_USAGES -> getCountersValueUsagesSlideshow()
        EVENTS_RELOADING -> getEventsReloadingSlideshow()
        EVENTS_STATE_BASICS -> getEventsStateBasicsSlideshow()
        EVENTS_PRIORITY_BASICS -> getEventsPrioritySlideshow()
        IMAGE_CONDITION_CAPTURE -> getImageConditionsCaptureSlideshow()
        IMAGE_CONDITION_DETECTION_AREA -> getImageConditionsDetectionAreaSlideshow()
        INTENT_ACTION -> getIntentActionSlideshow()
        NOTIFICATION_ACTION -> getNotificationActionSlideshow()
        NUMBER_CONDITION_DETECTION_AREA -> getNumberConditionsDetectionAreaSlideshow()
        PAUSE_ACTION -> getPauseActionSlideshow()
        SCREEN_CONDITIONS_DETECTION_THRESHOLD -> getScreenConditionsThresholdSlideshow()
        SCREEN_CONDITIONS_LIST -> getScreenConditionsListSlideshow()
        SCREEN_CONDITIONS_TYPE -> getScreenConditionsTypeSlideshow()
        GESTURE_ACTION -> getGestureActionSlideshow()
        SYSTEM_ACTION -> getSystemActionSlideshow()
        TOGGLE_EVENT_ACTION -> getChangeEventStateActionSlideshow()
        TEXT_CONDITION_DETECTION_AREA -> getTextConditionsDetectionAreaSlideshow()
        WRITE_TEXT_ACTION -> getWriteTextActionSlideshow()
    }
