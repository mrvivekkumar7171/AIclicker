package com.thesoftmax.aiclicker.core.common.intents.internal.actions

import android.net.Uri
import androidx.core.net.toUri

import com.thesoftmax.aiclicker.core.common.intents.AndroidIntentApi
import kotlin.reflect.KProperty0

internal fun List<KProperty0<String>>.toAndroidIntentActions(): List<AndroidIntentApi<String>> =
    map { actionProperty ->
        AndroidIntentApi(
            value = actionProperty.get(),
            displayName = actionProperty.name.toActionName(),
            helpUri = actionProperty.getActionDocumentationUri(),
        )
    }

private fun String.toActionName(): String =
    removePrefix(PREFIX_INTENT_ACTION_VARIABLE_NAME)
        .replace("_", " ")

private fun KProperty0<String>.getActionDocumentationUri(): Uri =
    "$PREFIX_ANDROID_DOCUMENTATION_INTENT_ACTIONS_URL$name".toUri()

private const val PREFIX_INTENT_ACTION_VARIABLE_NAME = "ACTION_"
private const val PREFIX_ANDROID_DOCUMENTATION_INTENT_ACTIONS_URL =
    "https://developer.android.com/reference/android/content/Intent#"