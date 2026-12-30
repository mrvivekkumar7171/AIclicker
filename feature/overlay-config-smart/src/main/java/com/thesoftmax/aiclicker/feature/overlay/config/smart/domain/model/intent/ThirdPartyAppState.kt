package com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.model.intent

import android.graphics.drawable.Drawable

import com.thesoftmax.aiclicker.core.common.intents.thirdparty.ThirdPartyAppStatus
import com.thesoftmax.aiclicker.core.common.intents.thirdparty.ThirdPartyMessage

/**
 * State of a third party app on this device.
 *
 * @param icon the icon of the app, null if it isn't installed.
 * @param messages the messages the user can pick from to send one, null if they can only be typed.
 * @param packageName the package of the app, null if it isn't installed.
 */
data class ThirdPartyAppState(
    val status: ThirdPartyAppStatus,
    val icon: Drawable? = null,
    val messages: List<ThirdPartyMessage>? = null,
    val packageName: String? = null,
)
