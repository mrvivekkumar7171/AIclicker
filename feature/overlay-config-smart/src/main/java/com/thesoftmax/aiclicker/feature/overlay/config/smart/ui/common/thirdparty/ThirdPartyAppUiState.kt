package com.thesoftmax.aiclicker.feature.overlay.config.smart.ui.common.thirdparty

import androidx.annotation.StringRes

import com.thesoftmax.aiclicker.core.common.intents.thirdparty.ThirdPartyApp
import com.thesoftmax.aiclicker.core.common.intents.thirdparty.ThirdPartyAppStatus
import com.thesoftmax.aiclicker.core.common.intents.thirdparty.ThirdPartyConnector
import com.thesoftmax.aiclicker.core.common.intents.thirdparty.ThirdPartyMessage
import com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.formatters.getTexts
import com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.model.intent.ThirdPartyAppState
import com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.model.thirdparty.ThirdPartyDirectionTexts

/**
 * State of the [ThirdPartyAppContent].
 *
 * @param problem what prevents the app from being used, null if there is nothing to display.
 * @param messageGroups the messages the user can pick from, empty if they can only be typed.
 * @param aiClickerAction the AI Clicker action to set in the app, null if it doesn't need it or if the message is invalid.
 * @param installedPackage the package of the app to open, null if it isn't installed.
 */
data class ThirdPartyAppUiState(
    val app: ThirdPartyApp,
    @param:StringRes val nameRes: Int,
    val texts: ThirdPartyDirectionTexts,
    val problem: ThirdPartyAppStatus?,
    val message: String,
    val messageError: Boolean,
    val messageGroups: List<ThirdPartyMessageGroup>,
    val aiClickerAction: String?,
    val installedPackage: String?,
)

/** @param name the name of the group in the app, null for the messages without group. */
data class ThirdPartyMessageGroup(
    val name: String?,
    val messages: List<String>,
)

/**
 * @param state the state of the app, null if it isn't known yet.
 * @param usedMessages the messages already sent to the app, to pick from when the app doesn't provide its own.
 */
internal fun ThirdPartyConnector.toSendingUiState(
    message: String?,
    state: ThirdPartyAppState?,
    usedMessages: List<String> = emptyList(),
): ThirdPartyAppUiState =
    toUiState(
        texts = app.getTexts().sending,
        message = message.orEmpty(),
        isMessageValid = isValidForSending(message.orEmpty()),
        problem = state?.status?.takeUnless { it is ThirdPartyAppStatus.Ready },
        messageGroups = state?.messages?.toGroups() ?: usedMessages.filter(::isValidForSending).toSingleGroup(),
        installedPackage = state?.packageName,
    )

/**
 * Receiving a AI Clicker event requires nothing from the app, except being installed.
 * @param state the state of the app, null if it isn't known yet.
 * @param usedMessages the messages already received from the app, to pick from.
 */
internal fun ThirdPartyConnector.toReceptionUiState(
    message: String?,
    state: ThirdPartyAppState?,
    usedMessages: List<String> = emptyList(),
): ThirdPartyAppUiState =
    toUiState(
        texts = app.getTexts().reception,
        message = message.orEmpty(),
        isMessageValid = isValidForReception(message.orEmpty()),
        problem = state?.status?.takeIf { it is ThirdPartyAppStatus.NotInstalled },
        messageGroups = usedMessages.filter(::isValidForReception).toSingleGroup(),
        installedPackage = state?.packageName,
    )

private fun ThirdPartyConnector.toUiState(
    texts: ThirdPartyDirectionTexts,
    message: String,
    isMessageValid: Boolean,
    problem: ThirdPartyAppStatus?,
    messageGroups: List<ThirdPartyMessageGroup>,
    installedPackage: String?,
): ThirdPartyAppUiState =
    ThirdPartyAppUiState(
        app = app,
        nameRes = app.getTexts().nameRes,
        texts = texts,
        problem = problem,
        message = message,
        messageError = !isMessageValid,
        messageGroups = messageGroups,
        aiClickerAction =
            if (texts.actionStepsRes.isNotEmpty() && isMessageValid) getReceptionAction(message)
            else null,
        installedPackage = installedPackage,
    )

/** The messages without group are first, as the others are below the name of their group. */
private fun List<ThirdPartyMessage>.toGroups(): List<ThirdPartyMessageGroup> =
    groupBy { message -> message.group }
        .map { (group, messages) -> ThirdPartyMessageGroup(group, messages.map { it.name }) }
        .sortedBy { group -> group.name != null }

private fun List<String>.toSingleGroup(): List<ThirdPartyMessageGroup> =
    if (isEmpty()) emptyList() else listOf(ThirdPartyMessageGroup(name = null, messages = this))
