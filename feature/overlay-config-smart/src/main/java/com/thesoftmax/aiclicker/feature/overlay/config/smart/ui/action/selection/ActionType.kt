package com.thesoftmax.aiclicker.feature.overlay.config.smart.ui.action.selection

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes

import com.thesoftmax.aiclicker.core.common.tutorial.domain.model.monitoring.MonitoredViewType
import com.thesoftmax.aiclicker.feature.overlay.config.smart.R
import com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.formatters.action.getChangeCounterIconRes
import com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.formatters.action.getClickIconRes
import com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.formatters.action.getGestureIconRes
import com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.formatters.action.getIntentIconRes
import com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.formatters.action.getNotificationIconRes
import com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.formatters.action.getPauseIconRes
import com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.formatters.action.getSetTextIconRes
import com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.formatters.action.getSystemActionIconRes
import com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.formatters.action.getToggleEventIconRes

/**
 * The types of action the user can create, in their display order.
 *
 * @param monitoredViewType the type of the choice view monitored by the tutorials, null if it is not.
 */
enum class ActionType(
    @field:StringRes val title: Int,
    @field:StringRes val description: Int,
    @field:DrawableRes val icon: Int,
    val monitoredViewType: MonitoredViewType? = null,
) {
    CLICK(
        title = R.string.item_click_title,
        description = R.string.item_click_desc,
        icon = getClickIconRes(),
        monitoredViewType = MonitoredViewType.ACTION_TYPE_DIALOG_CLICK_ACTION,
    ),
    GESTURE(
        title = R.string.item_gesture_title,
        description = R.string.item_gesture_desc,
        icon = getGestureIconRes(),
    ),
    PAUSE(
        title = R.string.item_pause_title,
        description = R.string.item_pause_desc,
        icon = getPauseIconRes(),
    ),
    SET_TEXT(
        title = R.string.item_set_text_title,
        description = R.string.item_set_text_desc,
        icon = getSetTextIconRes(),
    ),
    SYSTEM(
        title = R.string.item_system_action_title,
        description = R.string.item_system_action_desc,
        icon = getSystemActionIconRes(),
    ),
    CHANGE_COUNTER(
        title = R.string.item_change_counter_title,
        description = R.string.item_change_counter_desc,
        icon = getChangeCounterIconRes(),
        monitoredViewType = MonitoredViewType.ACTION_TYPE_DIALOG_COUNTER_ACTION,
    ),
    TOGGLE_EVENT(
        title = R.string.item_toggle_event_title,
        description = R.string.item_toggle_event_desc,
        icon = getToggleEventIconRes(),
        monitoredViewType = MonitoredViewType.ACTION_TYPE_DIALOG_TOGGLE_EVENT_ACTION,
    ),
    NOTIFICATION(
        title = R.string.item_notification_title,
        description = R.string.item_notification_desc,
        icon = getNotificationIconRes(),
    ),
    INTENT(
        title = R.string.item_intent_title,
        description = R.string.item_intent_desc,
        icon = getIntentIconRes(),
    ),
}
