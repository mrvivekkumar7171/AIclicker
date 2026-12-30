package com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.model.thirdparty

import androidx.annotation.StringRes

/**
 * The texts of a third party app.
 *
 * @param nameRes the name of the app. It can't be read from the device when the app isn't installed.
 * @param sending the texts displayed to send a message to the app.
 * @param reception the texts displayed to receive a message from the app.
 */
data class ThirdPartyAppTexts(
    @param:StringRes val nameRes: Int,
    val sending: ThirdPartyDirectionTexts,
    val reception: ThirdPartyDirectionTexts,
)

