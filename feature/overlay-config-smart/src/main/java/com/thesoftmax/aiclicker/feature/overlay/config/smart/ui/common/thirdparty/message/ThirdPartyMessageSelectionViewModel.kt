package com.thesoftmax.aiclicker.feature.overlay.config.smart.ui.common.thirdparty.message

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope

import com.thesoftmax.aiclicker.core.common.overlays.di.OverlayViewModel
import com.thesoftmax.aiclicker.core.common.overlays.navigation.OverlayDestination

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn

import javax.inject.Inject

/** ViewModel for the [ThirdPartyMessageSelectionScreen]. */
@OverlayViewModel
class ThirdPartyMessageSelectionViewModel @Inject constructor(
    destination: OverlayDestination,
) : ViewModel() {

    private val args = destination as ThirdPartyMessageSelectionDestination

    private val searchQuery: MutableStateFlow<String> = MutableStateFlow("")

    val uiState: StateFlow<ThirdPartyMessageSelectionUiState?> = searchQuery
        .map { query -> toUiState(query.trim()) }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), null)

    fun updateSearchQuery(query: String) {
        searchQuery.value = query
    }

    private fun toUiState(query: String): ThirdPartyMessageSelectionUiState =
        ThirdPartyMessageSelectionUiState(
            groups = args.messageGroups
                .map { group -> group.copy(messages = group.messages.filter { it.contains(query, ignoreCase = true) }) }
                .filter { group -> group.messages.isNotEmpty() },
            selectedMessage = args.currentMessage,
        )
}
