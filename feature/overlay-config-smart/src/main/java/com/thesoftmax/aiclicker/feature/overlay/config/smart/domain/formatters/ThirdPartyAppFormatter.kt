package com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.formatters

import com.thesoftmax.aiclicker.core.common.intents.thirdparty.ThirdPartyApp
import com.thesoftmax.aiclicker.feature.overlay.config.smart.R
import com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.model.thirdparty.ThirdPartyAppTexts
import com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.model.thirdparty.ThirdPartyDirectionTexts


/** The only place depending on a given third party app: everything else must get what it displays from here. */
internal fun ThirdPartyApp.getTexts(): ThirdPartyAppTexts = when (this) {
    ThirdPartyApp.TASKER -> ThirdPartyAppTexts(
        nameRes = R.string.third_party_tasker_name,
        sending = ThirdPartyDirectionTexts(
            descriptionRes = R.string.third_party_tasker_sending_desc,
            messageLabelRes = R.string.third_party_tasker_sending_message_label,
            messageRuleRes = R.string.third_party_tasker_sending_message_rule,
            extrasDescriptionRes = R.string.third_party_tasker_sending_extras_desc,
        ),
        reception = ThirdPartyDirectionTexts(
            descriptionRes = R.string.third_party_tasker_reception_desc,
            messageLabelRes = R.string.third_party_event_message_label,
            messageRuleRes = R.string.third_party_event_message_rule,
            actionStepsRes = listOf(
                R.string.third_party_tasker_reception_step_1,
                R.string.third_party_tasker_reception_step_2,
                R.string.third_party_tasker_reception_step_3,
            ),
        ),
    )

    ThirdPartyApp.MACRODROID -> ThirdPartyAppTexts(
        nameRes = R.string.third_party_macrodroid_name,
        sending = ThirdPartyDirectionTexts(
            descriptionRes = R.string.third_party_macrodroid_sending_desc,
            messageLabelRes = R.string.third_party_event_message_label,
            messageRuleRes = R.string.third_party_event_message_rule,
            actionStepsRes = listOf(
                R.string.third_party_macrodroid_sending_step_1,
                R.string.third_party_macrodroid_sending_step_2,
            ),
        ),
        reception = ThirdPartyDirectionTexts(
            descriptionRes = R.string.third_party_macrodroid_reception_desc,
            messageLabelRes = R.string.third_party_event_message_label,
            messageRuleRes = R.string.third_party_event_message_rule,
            actionStepsRes = listOf(
                R.string.third_party_macrodroid_reception_step_1,
                R.string.third_party_macrodroid_reception_step_2,
                R.string.third_party_macrodroid_reception_step_3,
            ),
        ),
    )
}
