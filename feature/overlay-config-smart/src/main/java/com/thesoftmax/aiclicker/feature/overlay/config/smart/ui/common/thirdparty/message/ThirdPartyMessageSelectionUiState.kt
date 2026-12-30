package com.thesoftmax.aiclicker.feature.overlay.config.smart.ui.common.thirdparty.message

import com.thesoftmax.aiclicker.feature.overlay.config.smart.ui.common.thirdparty.ThirdPartyMessageGroup

/**
 * State of the [ThirdPartyMessageSelectionDialog].
 *
 * @param groups the messages found, by group.
 * @param selectedMessage the message when the dialog is opened.
 */
data class ThirdPartyMessageSelectionUiState(
    val groups: List<ThirdPartyMessageGroup>,
    val selectedMessage: String,
)
