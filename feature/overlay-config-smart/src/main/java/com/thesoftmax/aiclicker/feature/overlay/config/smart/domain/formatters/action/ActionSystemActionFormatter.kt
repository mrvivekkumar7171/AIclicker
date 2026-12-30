package com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.formatters.action

import android.content.Context
import androidx.annotation.DrawableRes
import com.thesoftmax.aiclicker.core.domain.model.action.SystemAction
import com.thesoftmax.aiclicker.feature.overlay.config.smart.R

@DrawableRes
internal fun getSystemActionIconRes(): Int = R.drawable.ic_action_system

internal fun SystemAction.getDescription(context: Context, inError: Boolean): String {
    if (inError) return context.getString(R.string.item_error_action_invalid_generic)

    return context.getString(R.string.item_system_action_details_text, type.toDisplayString(context))
}

internal fun SystemAction.Type.toDisplayString(context: Context): String =
    when (this) {
        SystemAction.Type.BACK -> context.getString(R.string.field_dropdown_system_action_type_back)
        SystemAction.Type.HOME -> context.getString(R.string.field_dropdown_system_action_type_home)
        SystemAction.Type.RECENT_APPS -> context.getString(R.string.field_dropdown_system_action_type_recent_apps)
    }