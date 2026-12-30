package com.thesoftmax.aiclicker.feature.backup.ui.common

import androidx.activity.compose.BackHandler
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.ui.platform.LocalView

/**
 * While [isLocked], the user can't leave the screen with the back gesture and the screen stays on, so a running backup
 * isn't interrupted.
 */
@Composable
internal fun LockedScreenEffect(isLocked: Boolean) {
    BackHandler(enabled = isLocked) { }

    val view = LocalView.current
    DisposableEffect(view, isLocked) {
        if (isLocked) view.keepScreenOn = true
        onDispose { if (isLocked) view.keepScreenOn = false }
    }
}
