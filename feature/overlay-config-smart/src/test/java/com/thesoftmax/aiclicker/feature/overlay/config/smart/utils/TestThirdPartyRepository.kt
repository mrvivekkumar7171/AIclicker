package com.thesoftmax.aiclicker.feature.overlay.config.smart.utils

import android.content.Intent

import com.thesoftmax.aiclicker.core.common.intents.thirdparty.ThirdPartyApp
import com.thesoftmax.aiclicker.core.common.intents.thirdparty.ThirdPartyAppStatus
import com.thesoftmax.aiclicker.core.common.intents.thirdparty.ThirdPartyConnector
import com.thesoftmax.aiclicker.core.common.intents.thirdparty.ThirdPartyMessage
import com.thesoftmax.aiclicker.core.common.intents.thirdparty.ThirdPartyRepository

/** Provides a connector for all apps, with the values set by the test. */
internal class TestThirdPartyRepository : ThirdPartyRepository {

    val connectors: Map<ThirdPartyApp, TestThirdPartyConnector> =
        ThirdPartyApp.entries.associateWith(::TestThirdPartyConnector)

    override fun getConnector(app: ThirdPartyApp): TestThirdPartyConnector =
        connectors.getValue(app)
}

/** The connector does not expect to be called with an invalid message. */
internal class TestThirdPartyConnector(override val app: ThirdPartyApp) : ThirdPartyConnector {

    var testStatus: ThirdPartyAppStatus = ThirdPartyAppStatus.Ready
    var testPackage: String? = null
    var testMessages: List<ThirdPartyMessage>? = null
    var testExtraNames: ((Collection<String>) -> Map<String, String>)? = null
    var messagesRequestCount: Int = 0

    override fun createIntent(message: String, extras: Map<String, Any>): Intent =
        throw UnsupportedOperationException()

    override fun getReceptionAction(message: String): String {
        check(isValidForReception(message))
        return "com.test.receive.$message"
    }

    override fun getExtraNames(keys: Collection<String>): Map<String, String>? = testExtraNames?.invoke(keys)
    override fun getInstalledPackage(): String? = testPackage
    override suspend fun getStatus(): ThirdPartyAppStatus = testStatus

    override suspend fun getAvailableMessages(): List<ThirdPartyMessage>? {
        messagesRequestCount++
        return testMessages
    }

    override fun isValidForSending(message: String): Boolean = message.isNotEmpty() && ' ' !in message
    override fun isValidForReception(message: String): Boolean = message.isNotEmpty() && ' ' !in message
}
