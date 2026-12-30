package com.thesoftmax.aiclicker.core.common.intents.thirdparty

/**
 * A message provided by a third party application.
 *
 * @param name the message to send to the application.
 * @param group the name of the group of the message in the application, null if it has none.
 */
data class ThirdPartyMessage(
    val name: String,
    val group: String? = null,
)
