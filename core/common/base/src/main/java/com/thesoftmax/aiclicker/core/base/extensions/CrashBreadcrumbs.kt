package com.thesoftmax.aiclicker.core.base.extensions

import com.google.firebase.crashlytics.FirebaseCrashlytics


fun logCrashBreadcrumb(message: String) {
    getCrashlyticsOrNull()?.log(message)
}

fun setCrashKey(key: String, value: String) {
    getCrashlyticsOrNull()?.setCustomKey(key, value)
}

/** Breadcrumbs must never crash the caller, e.g. in unit tests where Firebase is not initialized. */
private fun getCrashlyticsOrNull(): FirebaseCrashlytics? =
    try {
        FirebaseCrashlytics.getInstance()
    } catch (_: IllegalStateException) {
        null
    }
