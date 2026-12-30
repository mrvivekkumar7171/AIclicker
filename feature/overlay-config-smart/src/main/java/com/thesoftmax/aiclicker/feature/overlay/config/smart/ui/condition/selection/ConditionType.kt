package com.thesoftmax.aiclicker.feature.overlay.config.smart.ui.condition.selection

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes

import com.thesoftmax.aiclicker.feature.overlay.config.smart.R


interface ConditionType {
    val title: Int
    val description: Int
    val icon: Int
}

/** The types of screen condition the user can create, in their display order. */
enum class ScreenConditionType(
    @field:StringRes override val title: Int,
    @field:StringRes override val description: Int,
    @field:DrawableRes override val icon: Int,
) : ConditionType {

    COLOR(
        title = R.string.item_color_condition_title,
        description = R.string.item_color_condition_desc,
        icon = R.drawable.ic_condition_color,
    ),
    IMAGE(
        title = R.string.item_image_condition_title,
        description = R.string.item_image_condition_desc,
        icon = R.drawable.ic_condition_image,
    ),
    NUMBER(
        title = R.string.item_number_condition_title,
        description = R.string.item_number_condition_desc,
        icon = R.drawable.ic_condition_number,
    ),
    TEXT(
        title = R.string.item_text_condition_title,
        description = R.string.item_text_condition_desc,
        icon = R.drawable.ic_condition_text,
    ),
}

/** The types of trigger condition the user can create, in their display order. */
enum class TriggerConditionType(
    @field:StringRes override val title: Int,
    @field:StringRes override val description: Int,
    @field:DrawableRes override val icon: Int,
): ConditionType {

    ON_BROADCAST_RECEIVED(
        title = R.string.item_broadcast_received_title,
        description = R.string.item_broadcast_received_desc,
        icon = R.drawable.ic_condition_broadcast_received,
    ),
    ON_COUNTER_REACHED(
        title = R.string.item_counter_reached_title,
        description = R.string.item_counter_reached_desc,
        icon = R.drawable.ic_condition_counter_reached,
    ),
    ON_TIMER_REACHED(
        title = R.string.item_timer_reached_title,
        description = R.string.item_timer_reached_desc,
        icon = R.drawable.ic_condition_timer_reached,
    ),
}
