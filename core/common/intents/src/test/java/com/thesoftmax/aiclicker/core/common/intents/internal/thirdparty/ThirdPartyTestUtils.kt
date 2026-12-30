package com.thesoftmax.aiclicker.core.common.intents.internal.thirdparty

import android.content.Context
import android.content.pm.ApplicationInfo
import android.content.pm.PackageInfo

import org.robolectric.Shadows.shadowOf

internal const val EVENT_ACTION = "com.thesoftmax.aiclicker.event."

internal val VALID_EVENT_NAMES = listOf("a", "Event", "MY_EVENT_1", "_", "0")
internal val INVALID_EVENT_NAMES =
    listOf("", " ", "my event", "my.event", "my-event", "event ", "event\n", "\u00e9v\u00e9nement", "a/b", "%event")

internal fun Context.installPackage(packageName: String, isEnabled: Boolean = true) {
    shadowOf(packageManager).installPackage(
        PackageInfo().apply {
            this.packageName = packageName
            applicationInfo = ApplicationInfo().apply {
                this.packageName = packageName
                enabled = isEnabled
            }
        }
    )
}
