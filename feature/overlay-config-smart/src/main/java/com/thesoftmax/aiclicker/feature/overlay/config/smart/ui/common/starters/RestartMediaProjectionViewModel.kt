package com.thesoftmax.aiclicker.feature.overlay.config.smart.ui.common.starters

import android.content.Intent
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope

import com.thesoftmax.aiclicker.core.base.di.Dispatcher
import com.thesoftmax.aiclicker.core.base.di.HiltCoroutineDispatchers
import com.thesoftmax.aiclicker.core.processing.domain.SmartProcessingRepository
import com.thesoftmax.aiclicker.core.settings.domain.SettingsRepository

import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.launch
import javax.inject.Inject


@HiltViewModel
class RestartMediaProjectionViewModel @Inject constructor(
    @param:Dispatcher(HiltCoroutineDispatchers.IO) private val ioDispatcher: CoroutineDispatcher,
    private val smartProcessingRepository: SmartProcessingRepository,
    private val settingsRepository: SettingsRepository
) : ViewModel() {

    fun restartScreenRecord(resultCode: Int, data: Intent) {
        viewModelScope.launch(ioDispatcher) {
            smartProcessingRepository.startScreenRecord(resultCode, data)
        }
    }

    fun isEntireScreenCaptureForced(): Boolean =
        settingsRepository.isEntireScreenCaptureForced()
}