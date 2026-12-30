package com.thesoftmax.aiclicker.core.domain.model.condition

import com.thesoftmax.aiclicker.core.common.intents.thirdparty.ThirdPartyApp

/**
 * Where the broadcast of a [TriggerCondition.OnBroadcastReceived] comes from.
 *
 * @param app the third party application sending the message, null if the source isn't one.
 */
enum class BroadcastSource(val app: ThirdPartyApp? = null) {
    /** A broadcast sent by the Android system. */
    SYSTEM,
    /** A message sent by Tasker. */
    TASKER(ThirdPartyApp.TASKER),
    /** A message sent by MacroDroid. */
    MACRODROID(ThirdPartyApp.MACRODROID),
    /** The broadcast with the action typed by the user. */
    RAW,
}
