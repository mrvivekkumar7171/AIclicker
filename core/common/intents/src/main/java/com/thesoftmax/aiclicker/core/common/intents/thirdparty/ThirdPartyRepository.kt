package com.thesoftmax.aiclicker.core.common.intents.thirdparty

/** Provides the access to the third party applications. */
interface ThirdPartyRepository {

    /** Get the connector communicating with a third party application. */
    fun getConnector(app: ThirdPartyApp): ThirdPartyConnector
}
