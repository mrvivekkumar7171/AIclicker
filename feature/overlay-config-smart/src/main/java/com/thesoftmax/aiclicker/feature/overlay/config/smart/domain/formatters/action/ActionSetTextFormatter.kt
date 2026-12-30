package com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.formatters.action

import android.content.Context
import androidx.annotation.DrawableRes
import com.thesoftmax.aiclicker.core.domain.model.action.SetText
import com.thesoftmax.aiclicker.feature.overlay.config.smart.R

@DrawableRes
internal fun getSetTextIconRes(): Int = R.drawable.ic_action_set_text

internal fun SetText.getDescription(context: Context, inError: Boolean): String {
    if (inError) return context.getString(R.string.item_error_action_invalid_generic)

    return if (text.isEmpty()) context.getString(R.string.item_set_text_details_text_empty)
    else context.getString(R.string.item_set_text_details_text, text)
}
