package com.thesoftmax.aiclicker.core.common.intents

import android.net.Uri

/**
 * A constant of the Android [android.content.Intent] API, such as an action or a flag.
 *
 * @param Value the type of the constant: [String] for an action, [Int] for a flag.
 * @param value the value of the constant, as used in an intent.
 * @param displayName the name of the constant to display to the user, without its prefix.
 * @param helpUri the Android documentation of the constant.
 */
data class AndroidIntentApi<Value>(
    val value: Value,
    val displayName: String,
    val helpUri: Uri,
)
