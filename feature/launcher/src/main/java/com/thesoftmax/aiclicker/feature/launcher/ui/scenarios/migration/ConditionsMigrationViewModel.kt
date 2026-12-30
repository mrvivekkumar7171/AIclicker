package com.thesoftmax.aiclicker.feature.launcher.ui.scenarios.migration

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope

import com.thesoftmax.aiclicker.core.base.di.Dispatcher
import com.thesoftmax.aiclicker.core.base.di.HiltCoroutineDispatchers.IO
import com.thesoftmax.aiclicker.core.domain.SmartRepository

import dagger.hilt.android.lifecycle.HiltViewModel

import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

import javax.inject.Inject

@HiltViewModel
class ConditionsMigrationViewModel @Inject constructor(
    @param:Dispatcher(IO) private val ioDispatcher: CoroutineDispatcher,
    private val smartRepository: SmartRepository,
) : ViewModel() {

    private val migrationState: MutableStateFlow<MigrationState> = MutableStateFlow(MigrationState.NOT_STARTED)

    val uiState: StateFlow<ConditionsMigrationUiState> =
        combine(migrationState, smartRepository.legacyConditionsCount, ::ConditionsMigrationUiState)
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(5_000),
                initialValue = ConditionsMigrationUiState(migrationState.value, conditionsCount = 0),
            )

    fun startMigration() {
        if (migrationState.value != MigrationState.NOT_STARTED) return

        migrationState.value = MigrationState.STARTED
        viewModelScope.launch(ioDispatcher) {
            val isSuccess = smartRepository.migrateLegacyImageConditions()
            migrationState.value =
                if (isSuccess) MigrationState.FINISHED
                else MigrationState.FINISHED_WITH_ERROR
        }
    }
}
