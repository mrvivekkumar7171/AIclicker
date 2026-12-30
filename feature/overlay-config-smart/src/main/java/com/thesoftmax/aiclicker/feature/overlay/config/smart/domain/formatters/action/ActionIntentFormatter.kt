package com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.formatters.action

import android.content.Context
import android.content.Intent as AndroidIntent
import androidx.annotation.DrawableRes
import androidx.annotation.StringRes

import com.thesoftmax.aiclicker.core.common.intents.application.AndroidApplicationsRepository
import com.thesoftmax.aiclicker.core.domain.model.action.Intent
import com.thesoftmax.aiclicker.feature.overlay.config.smart.R
import com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.formatters.getMessageDisplayName

import kotlin.reflect.KClass


@DrawableRes
internal fun getIntentIconRes(): Int =
    R.drawable.ic_action_send_intent

internal fun Intent.getDescription(
    context: Context,
    applicationsRepository: AndroidApplicationsRepository,
    inError: Boolean,
): String {
    if (inError) {
        return context.getString(R.string.item_error_action_invalid_generic)
    }

    target.app?.let { app -> return app.getMessageDisplayName(context, appMessage) }

    val compName = componentName
    if (!isBroadcast && compName != null) {
        val appName = applicationsRepository.getApplicationLabel(AndroidIntent(intentAction).setComponent(compName))
        if (appName != null) {
            return context.getString(R.string.item_intent_details_start_activity, appName)
        }
    }

    val displayAction = intentAction?.getLastPart('.')
    val displayComponentName = componentName?.flattenToString()?.getLastPart('.')
    if (displayAction != null && displayComponentName != null) {
        return context.getString(R.string.item_intent_details_component_name, displayAction, displayComponentName)
    }

    return context.getString(R.string.item_intent_details, displayAction ?: intentAction)
}

@StringRes
internal fun KClass<out Any>.getIntentExtraTypeDisplayName(): Int = when (this) {
    Byte::class -> R.string.dropdown_intent_extra_type_item_byte
    Boolean::class -> R.string.dropdown_intent_extra_type_item_boolean
    Char::class -> R.string.dropdown_intent_extra_type_item_char
    Double::class -> R.string.dropdown_intent_extra_type_item_double
    Int::class -> R.string.dropdown_intent_extra_type_item_int
    Float::class -> R.string.dropdown_intent_extra_type_item_float
    Short::class -> R.string.dropdown_intent_extra_type_item_short
    String::class -> R.string.dropdown_intent_extra_type_item_string
    else -> 0
}

private fun String.getLastPart(separator: Char): String? {
    val separatorIndex = lastIndexOf(separator)

    return if (separatorIndex != -1 && separatorIndex < lastIndex) {
        substring(separatorIndex + 1)
    } else null
}
