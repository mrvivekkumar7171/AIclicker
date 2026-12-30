package com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.formatters.action

import android.content.Context
import androidx.annotation.DrawableRes
import com.thesoftmax.aiclicker.core.common.intents.application.AndroidApplicationsRepository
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
import com.thesoftmax.aiclicker.core.domain.model.event.Event


@DrawableRes
internal fun Action.getIconRes(): Int = when (this) {
    is Click -> getClickIconRes()
    is Gesture -> getGestureIconRes()
    is Pause -> getPauseIconRes()
    is Intent -> getIntentIconRes()
    is ToggleEvent -> getToggleEventIconRes()
    is ChangeCounter -> getChangeCounterIconRes()
    is Notification -> getNotificationIconRes()
    is SystemAction -> getSystemActionIconRes()
    is SetText -> getSetTextIconRes()
}

internal fun Action.getActionDescription(
    context: Context,
    applicationsRepository: AndroidApplicationsRepository,
    parent: Event?,
    inError: Boolean,
): String = when (this) {
    is Click -> getDescription(context, parent, inError)
    is Gesture -> getDescription(context, inError)
    is Pause -> getDescription(context, inError)
    is Intent -> getDescription(context, applicationsRepository, inError)
    is ToggleEvent -> getDescription(context, inError)
    is ChangeCounter -> getDescription(context, parent, inError)
    is Notification -> getDescription(context, inError)
    is SystemAction -> getDescription(context, inError)
    is SetText -> getDescription(context, inError)
}