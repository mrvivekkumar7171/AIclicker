package com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.formatters.action

import android.content.Context
import androidx.annotation.DrawableRes
import com.thesoftmax.aiclicker.core.domain.model.action.ToggleEvent
import com.thesoftmax.aiclicker.feature.overlay.config.smart.R


@DrawableRes
internal fun getToggleEventIconRes(): Int = R.drawable.ic_action_toggle_event

internal fun ToggleEvent.getDescription(context: Context, inError: Boolean): String = when {
    inError -> context.getString(R.string.item_toggle_event_details_error)

    toggleAll -> when (toggleAllType) {
        ToggleEvent.ToggleType.ENABLE -> context.getString(R.string.item_toggle_event_details_enable_all)
        ToggleEvent.ToggleType.TOGGLE -> context.getString(R.string.item_toggle_event_details_invert_all)
        ToggleEvent.ToggleType.DISABLE -> context.getString(R.string.item_toggle_event_details_disable_all)
        null -> throw IllegalArgumentException("Invalid toggle event type")
    }

    else -> context.resources.getQuantityString(
        R.plurals.item_toggle_event_details_manual,
        eventToggles.size,
        eventToggles.size,
    )
}