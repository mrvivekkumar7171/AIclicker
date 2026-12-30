package com.thesoftmax.aiclicker.core.common.intents.thirdparty

import android.content.Intent

/** Exchanges messages with an [ThirdPartyApp], hiding its protocol. */
interface ThirdPartyConnector {

    /** The application this connector communicates with. */
    val app: ThirdPartyApp

    /**
     * Creates the Android intent to broadcast to send a message.
     *
     * @param message the message to send, see [isValidForSending].
     * @param extras the values to send with the message, in any type supported by the intent extras. The connector
     *               converts them to the form expected by the application.
     */
    fun createIntent(message: String, extras: Map<String, Any> = emptyMap()): Intent

    /**
     * Get the broadcast action to listen to for a message.
     * @param message the message to receive, see [isValidForReception].
     */
    fun getReceptionAction(message: String): String

    /**
     * Get the names the keys of the extras become in the application, as sent by [createIntent].
     *
     * @param keys the keys of all the extras of a message, in their order. The name of a key can depend on the others.
     * @return the name of each key, null if the application receives the keys as they are.
     */
    fun getExtraNames(keys: Collection<String>): Map<String, String>?

    /** Get the package of the application, null if it isn't installed. */
    fun getInstalledPackage(): String?

    /** Get what prevents the application from being used, if anything. */
    suspend fun getStatus(): ThirdPartyAppStatus

    /** Get the messages the user can pick from to send one, null if they can only be typed. */
    suspend fun getAvailableMessages(): List<ThirdPartyMessage>?

    /** Tells if the message can be sent to the application. */
    fun isValidForSending(message: String): Boolean

    /** Tells if the message can be received from the application. */
    fun isValidForReception(message: String): Boolean
}
