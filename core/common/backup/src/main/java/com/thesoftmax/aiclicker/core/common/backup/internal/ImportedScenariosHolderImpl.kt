package com.thesoftmax.aiclicker.core.common.backup.internal

import com.thesoftmax.aiclicker.core.common.backup.ImportedScenariosHolder
import com.thesoftmax.aiclicker.core.common.backup.model.ScenarioKey

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

import javax.inject.Inject
import javax.inject.Singleton

@Singleton
internal class ImportedScenariosHolderImpl @Inject constructor() : ImportedScenariosHolder {

    private val _importedScenarios: MutableStateFlow<Set<ScenarioKey>> = MutableStateFlow(emptySet())
    override val importedScenarios: StateFlow<Set<ScenarioKey>> = _importedScenarios.asStateFlow()

    fun setImported(scenarios: Set<ScenarioKey>) {
        _importedScenarios.value = scenarios
    }

    override fun clear() {
        _importedScenarios.value = emptySet()
    }
}
