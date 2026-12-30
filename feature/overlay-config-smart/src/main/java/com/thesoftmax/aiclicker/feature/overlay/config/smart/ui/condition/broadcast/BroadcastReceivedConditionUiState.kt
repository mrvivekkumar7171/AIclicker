package com.thesoftmax.aiclicker.feature.overlay.config.smart.ui.condition.broadcast

import com.thesoftmax.aiclicker.core.common.intents.broadcasts.SystemBroadcast
import com.thesoftmax.aiclicker.core.domain.model.condition.BroadcastSource
import com.thesoftmax.aiclicker.feature.overlay.config.smart.ui.common.thirdparty.TargetUiItem
import com.thesoftmax.aiclicker.feature.overlay.config.smart.ui.common.thirdparty.ThirdPartyAppUiState

/** State of the [BroadcastReceivedConditionDialog]. */
data class BroadcastReceivedConditionUiState(
    val canBeSaved: Boolean,
    val name: String,
    val nameError: Boolean,
    val source: BroadcastSource,
    val sources: List<TargetUiItem<BroadcastSource>>,
    val content: BroadcastContentUiState,
    val clearWhenVerified: Boolean,
)

/** The values of the selected source. */
sealed interface BroadcastContentUiState {

    /** @param event the selected event, null if there is none. */
    data class System(
        val event: SystemBroadcast?,
    ) : BroadcastContentUiState

    data class Raw(
        val intentAction: String,
        val intentActionError: Boolean,
    ) : BroadcastContentUiState

    data class App(
        val app: ThirdPartyAppUiState,
    ) : BroadcastContentUiState
}
