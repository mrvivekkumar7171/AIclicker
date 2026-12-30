package com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.formatters.action

import android.content.Context
import androidx.annotation.DrawableRes
import com.thesoftmax.aiclicker.core.domain.model.action.Pause
import com.thesoftmax.aiclicker.core.ui.utils.formatDuration
import com.thesoftmax.aiclicker.feature.overlay.config.smart.R


@DrawableRes
internal fun getPauseIconRes(): Int =
    R.drawable.ic_action_pause

internal fun Pause.getDescription(context: Context, inError: Boolean): String = when {
    inError -> context.getString(R.string.item_error_action_invalid_generic)

    else -> context.getString(
        R.string.item_pause_details,
        formatDuration(pauseDuration ?: 1)
    )
}