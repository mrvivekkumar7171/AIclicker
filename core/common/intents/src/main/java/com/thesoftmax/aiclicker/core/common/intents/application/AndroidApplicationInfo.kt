package com.thesoftmax.aiclicker.core.common.intents.application

import android.content.ComponentName
import android.graphics.drawable.Drawable

/**
 * An activity of an application installed on the device.
 *
 * @param componentName the component of the activity.
 * @param name the label of the activity, as displayed by the launcher.
 * @param icon the icon of the activity.
 */
data class AndroidApplicationInfo(
    val componentName: ComponentName,
    val name: String,
    val icon: Drawable,
)
