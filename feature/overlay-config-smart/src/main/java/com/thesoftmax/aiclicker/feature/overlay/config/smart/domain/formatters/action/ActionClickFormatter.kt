package com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.formatters.action

import android.content.Context
import androidx.annotation.DrawableRes
import com.thesoftmax.aiclicker.core.domain.model.action.Click
import com.thesoftmax.aiclicker.core.domain.model.action.position.Position
import com.thesoftmax.aiclicker.core.domain.model.event.Event
import com.thesoftmax.aiclicker.core.ui.utils.formatDuration
import com.thesoftmax.aiclicker.feature.overlay.config.smart.R


@DrawableRes
internal fun getClickIconRes(): Int =
    R.drawable.ic_action_click

internal fun Click.getDescription(context: Context, parent: Event?, inError: Boolean): String {
    if (inError) return context.getString(R.string.item_error_action_invalid_generic)

    if (position is Position.Condition) {
        val condition = parent?.conditions?.find { it.id == getClickOnConditionId() }
        return if (condition != null) {
            context.getString(
                R.string.item_click_details_on_condition,
                formatDuration(pressDuration ?: 1),
                condition.name,
            )
        } else {
            context.getString(
                R.string.item_click_details_on_condition_unknown,
                formatDuration(pressDuration ?: 1),
            )
        }
    }

    return context.getString(
        R.string.item_click_details_at_position,
        formatDuration(pressDuration!!),
    )
}