package com.thesoftmax.aiclicker.core.base.extensions

import com.google.firebase.crashlytics.CustomKeysAndValues
import com.google.firebase.crashlytics.FirebaseCrashlytics


fun Exception.throwWithKeys(keys: Map<String, String>) {
    val crashlytics = FirebaseCrashlytics.getInstance()
    keys.entries.forEach { (key, value) ->
        crashlytics.setCustomKey(key, value)
    }
    throw this
}

fun Exception.recordNonFatal() {
    FirebaseCrashlytics.getInstance().recordException(this)
}

/** Unlike setCustomKey, the keys are only attached to this event. */
fun Exception.recordNonFatal(keys: Map<String, String>) {
    val keysAndValues = CustomKeysAndValues.Builder().apply {
        keys.forEach { (key, value) -> putString(key, value) }
    }.build()
    FirebaseCrashlytics.getInstance().recordException(this, keysAndValues)
}
