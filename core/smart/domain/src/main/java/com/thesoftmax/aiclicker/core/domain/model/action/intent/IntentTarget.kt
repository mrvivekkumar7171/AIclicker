package com.thesoftmax.aiclicker.core.domain.model.action.intent

import com.thesoftmax.aiclicker.core.common.intents.thirdparty.ThirdPartyApp

/**
 * What an intent action interacts with.
 *
 * @param app the third party application receiving the message, null if the target isn't one.
 */
enum class IntentTarget(val app: ThirdPartyApp? = null) {
    /** Start an application selected by the user. */
    START_APP,
    /** Send a message to Tasker. */
    TASKER(ThirdPartyApp.TASKER),
    /** Send a message to MacroDroid. */
    MACRODROID(ThirdPartyApp.MACRODROID),
    /** Send the intent fully defined by the user. */
    RAW,
}
