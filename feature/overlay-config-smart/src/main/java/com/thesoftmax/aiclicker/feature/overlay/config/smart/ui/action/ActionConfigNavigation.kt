package com.thesoftmax.aiclicker.feature.overlay.config.smart.ui.action

import android.content.Context

import com.thesoftmax.aiclicker.core.common.overlays.navigation.OverlayBackStack
import com.thesoftmax.aiclicker.core.common.permissions.domain.model.PermissionPostNotification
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
import com.thesoftmax.aiclicker.feature.overlay.config.smart.ui.action.changecounter.ChangeCounterDestination
import com.thesoftmax.aiclicker.feature.overlay.config.smart.ui.action.click.ClickDestination
import com.thesoftmax.aiclicker.feature.overlay.config.smart.ui.action.gesture.GestureDestination
import com.thesoftmax.aiclicker.feature.overlay.config.smart.ui.action.intent.IntentDestination
import com.thesoftmax.aiclicker.feature.overlay.config.smart.ui.action.notification.NotificationDestination
import com.thesoftmax.aiclicker.feature.overlay.config.smart.ui.action.pause.PauseDestination
import com.thesoftmax.aiclicker.feature.overlay.config.smart.ui.action.settext.SetTextDestination
import com.thesoftmax.aiclicker.feature.overlay.config.smart.ui.action.system.SystemActionDestination
import com.thesoftmax.aiclicker.feature.overlay.config.smart.ui.action.toggleevent.ToggleEventDestination
import com.thesoftmax.aiclicker.feature.overlay.config.smart.ui.common.starters.pushNotificationPermissionRequest

/**
 * Start the edition of [action] and push its configuration dialog. The dialog upserts, deletes or dismisses the
 * edited action.
 *
 * A notification requires the notification permission: if not granted, it is requested instead and the action isn't
 * edited, the user has to open it again once granted.
 *
 * @param startActionEdition starts the edition of the action, before its configuration.
 */
internal fun OverlayBackStack.pushActionConfig(
    context: Context,
    action: Action,
    startActionEdition: (Action) -> Unit,
) {
    when (action) {
        is ChangeCounter -> {
            startActionEdition(action)
            push(ChangeCounterDestination)
        }

        is Click -> {
            startActionEdition(action)
            push(ClickDestination)
        }

        is Gesture -> {
            startActionEdition(action)
            push(GestureDestination)
        }

        is Intent -> {
            startActionEdition(action)
            push(IntentDestination)
        }

        is Notification -> {
            if (!PermissionPostNotification().checkIfGranted(context)) {
                pushNotificationPermissionRequest(context)
                return
            }

            startActionEdition(action)
            push(NotificationDestination)
        }

        is Pause -> {
            startActionEdition(action)
            push(PauseDestination)
        }

        is SetText -> {
            startActionEdition(action)
            push(SetTextDestination)
        }

        is SystemAction -> {
            startActionEdition(action)
            push(SystemActionDestination)
        }

        is ToggleEvent -> {
            startActionEdition(action)
            push(ToggleEventDestination)
        }
    }
}
