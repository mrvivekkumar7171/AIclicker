package com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.formatters.action

import android.content.Context
import androidx.annotation.DrawableRes
import com.thesoftmax.aiclicker.core.domain.model.action.Gesture
import com.thesoftmax.aiclicker.core.ui.utils.formatDuration
import com.thesoftmax.aiclicker.feature.overlay.config.smart.R


@DrawableRes
internal fun getGestureIconRes(): Int =
    R.drawable.ic_action_gesture

internal fun Gesture.getDescription(context: Context, inError: Boolean): String = when {
    inError -> context.getString(R.string.item_error_action_invalid_generic)
    else -> context.resources.getQuantityString(
        R.plurals.item_gesture_details,
        fingers.size,
        fingers.size,
        formatDuration(getDurationMs()),
    )
}
