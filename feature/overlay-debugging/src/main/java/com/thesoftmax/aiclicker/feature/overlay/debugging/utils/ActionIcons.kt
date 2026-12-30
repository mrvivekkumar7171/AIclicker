package com.thesoftmax.aiclicker.feature.overlay.debugging.utils

import androidx.annotation.DrawableRes

import com.thesoftmax.aiclicker.core.domain.model.action.Action
import com.thesoftmax.aiclicker.core.domain.model.action.ChangeCounter
import com.thesoftmax.aiclicker.core.domain.model.action.Click
import com.thesoftmax.aiclicker.core.domain.model.action.Gesture
import com.thesoftmax.aiclicker.core.domain.model.action.Intent
import com.thesoftmax.aiclicker.core.domain.model.action.Notification
import com.thesoftmax.aiclicker.core.domain.model.action.Pause
import com.thesoftmax.aiclicker.core.domain.model.action.SetText
import com.thesoftmax.aiclicker.core.domain.model.action.SystemAction
import com.thesoftmax.aiclicker.core.domain.model.action.ToggleEvent
import com.thesoftmax.aiclicker.feature.overlay.debugging.R

@DrawableRes
internal fun Action.getDebugIconRes(): Int =
    when (this) {
        is ChangeCounter -> R.drawable.ic_action_change_counter
        is Click -> R.drawable.ic_action_click
        is Intent -> R.drawable.ic_action_send_intent
        is Notification -> R.drawable.ic_action_notification
        is Pause -> R.drawable.ic_action_pause
        is SetText -> R.drawable.ic_action_set_text
        is Gesture -> R.drawable.ic_action_gesture
        is SystemAction -> R.drawable.ic_action_system
        is ToggleEvent -> R.drawable.ic_action_toggle_event
    }
