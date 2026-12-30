package com.thesoftmax.aiclicker.core.processing.utils

import android.content.Intent

import com.thesoftmax.aiclicker.core.common.intents.thirdparty.ThirdPartyApp
import com.thesoftmax.aiclicker.core.common.intents.thirdparty.ThirdPartyAppStatus
import com.thesoftmax.aiclicker.core.common.intents.thirdparty.ThirdPartyConnector
import com.thesoftmax.aiclicker.core.common.intents.thirdparty.ThirdPartyMessage
import com.thesoftmax.aiclicker.core.common.intents.thirdparty.ThirdPartyRepository

/** Provides a connector for all apps, each with its own actions for sending and reception. */
internal object TestThirdPartyRepository : ThirdPartyRepository {

    const val MESSAGE_INVALID_FOR_SENDING = "invalidForSending"
    const val MESSAGE_INVALID_FOR_RECEPTION = "invalidForReception"

    override fun getConnector(app: ThirdPartyApp): ThirdPartyConnector =
        TestThirdPartyConnector(app)

    fun getSendingAction(app: ThirdPartyApp, message: String): String = "com.test.send.$app.$message"
    fun getReceptionAction(app: ThirdPartyApp, message: String): String = "com.test.receive.$app.$message"

    /** The connector does not expect to be called with an invalid message. */
    private class TestThirdPartyConnector(override val app: ThirdPartyApp) : ThirdPartyConnector {

        override fun createIntent(message: String, extras: Map<String, Any>): Intent {
            check(isValidForSending(message))
            return Intent(getSendingAction(app, message)).apply {
                extras.forEach { (key, value) -> putExtra(key, "${value::class.simpleName}:$value") }
            }
        }

        override fun getReceptionAction(message: String): String {
            check(isValidForReception(message))
            return getReceptionAction(app, message)
        }

        override fun getExtraNames(keys: Collection<String>): Map<String, String>? = null
        override fun getInstalledPackage(): String? = null
        override suspend fun getStatus(): ThirdPartyAppStatus = ThirdPartyAppStatus.Ready
        override suspend fun getAvailableMessages(): List<ThirdPartyMessage>? = null
        override fun isValidForSending(message: String): Boolean = message != MESSAGE_INVALID_FOR_SENDING
        override fun isValidForReception(message: String): Boolean = message != MESSAGE_INVALID_FOR_RECEPTION
    }
}
