package com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.formatters

import android.content.Context

import com.thesoftmax.aiclicker.core.common.intents.broadcasts.SystemBroadcast
import com.thesoftmax.aiclicker.core.common.intents.thirdparty.ThirdPartyApp
import com.thesoftmax.aiclicker.core.domain.model.condition.BroadcastSource
import com.thesoftmax.aiclicker.core.domain.model.condition.TriggerCondition
import com.thesoftmax.aiclicker.feature.overlay.config.smart.R

/** @return the last part of an action (`SCREEN_ON`), or the whole action if it only has one part. */
internal fun String.toShortActionName(): String {
    val lastDotIndex = lastIndexOf('.')

    return if (lastDotIndex != -1 && lastDotIndex != lastIndex) substring(lastDotIndex + 1)
    else this
}

/** @return the display name of a message exchanged with a third party app. */
internal fun ThirdPartyApp.getMessageDisplayName(context: Context, message: String?): String =
    context.getString(
        R.string.item_third_party_app_details,
        context.getString(getTexts().nameRes),
        message.orEmpty(),
    )

internal fun TriggerCondition.OnBroadcastReceived.getDescription(context: Context): String {
    source.app?.let { app -> return app.getMessageDisplayName(context, appMessage) }

    val systemBroadcast =
        if (source == BroadcastSource.SYSTEM) SystemBroadcast.fromAction(intentAction)
        else null
    if (systemBroadcast != null) return context.getString(systemBroadcast.nameRes)

    return context.getString(R.string.item_broadcast_received_details, intentAction.toShortActionName())
}
