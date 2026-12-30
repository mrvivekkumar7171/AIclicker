package com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.formatters

import androidx.annotation.DrawableRes

import com.thesoftmax.aiclicker.core.domain.model.condition.Condition
import com.thesoftmax.aiclicker.core.domain.model.condition.ScreenCondition
import com.thesoftmax.aiclicker.core.domain.model.condition.TriggerCondition
import com.thesoftmax.aiclicker.feature.overlay.config.smart.R


@DrawableRes
fun Condition.getConditionIconRes(): Int =
    when (this) {
        is ScreenCondition.Color -> R.drawable.ic_condition_color
        is ScreenCondition.Image -> R.drawable.ic_condition_image
        is ScreenCondition.Number -> R.drawable.ic_condition_number
        is ScreenCondition.Text -> R.drawable.ic_condition_text
        is TriggerCondition.OnBroadcastReceived -> R.drawable.ic_condition_broadcast_received
        is TriggerCondition.OnCounterCountReached -> R.drawable.ic_condition_counter_reached
        is TriggerCondition.OnTimerReached -> R.drawable.ic_condition_timer_reached
    }
