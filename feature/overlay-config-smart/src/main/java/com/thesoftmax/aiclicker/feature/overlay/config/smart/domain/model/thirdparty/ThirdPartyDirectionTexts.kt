package com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.model.thirdparty

import androidx.annotation.StringRes

/**
 * @param descriptionRes what is done with the app.
 * @param messageLabelRes the name of the message for the app.
 * @param messageRuleRes the rule to follow for the message to be valid.
 * @param actionStepsRes how to set the AI Clicker action in the app, as HTML. The action is set in the last step. Empty if
 * the app doesn't need it.
 * @param extrasDescriptionRes what the extras become in the app, null if they are received as they are.
 */
data class ThirdPartyDirectionTexts(
    @param:StringRes val descriptionRes: Int,
    @param:StringRes val messageLabelRes: Int,
    @param:StringRes val messageRuleRes: Int,
    val actionStepsRes: List<Int> = emptyList(),
    @param:StringRes val extrasDescriptionRes: Int? = null,
)