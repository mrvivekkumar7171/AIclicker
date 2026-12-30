package com.thesoftmax.aiclicker.core.common.intents.internal.thirdparty

import com.thesoftmax.aiclicker.core.common.intents.thirdparty.ThirdPartyApp
import com.thesoftmax.aiclicker.core.common.intents.thirdparty.ThirdPartyConnector
import com.thesoftmax.aiclicker.core.common.intents.thirdparty.ThirdPartyRepository

import javax.inject.Inject
import javax.inject.Singleton

@Singleton
internal class ThirdPartyRepositoryImpl @Inject constructor(
    connectors: Set<@JvmSuppressWildcards ThirdPartyConnector>,
) : ThirdPartyRepository {

    private val connectorByApp: Map<ThirdPartyApp, ThirdPartyConnector> = connectors.associateBy { it.app }

    override fun getConnector(app: ThirdPartyApp): ThirdPartyConnector =
        connectorByApp.getValue(app)
}
