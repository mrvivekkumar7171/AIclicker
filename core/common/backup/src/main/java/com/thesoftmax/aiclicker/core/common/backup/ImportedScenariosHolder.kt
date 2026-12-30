package com.thesoftmax.aiclicker.core.common.backup

import com.thesoftmax.aiclicker.core.common.backup.model.ScenarioKey

import kotlinx.coroutines.flow.StateFlow

/**
 * Keeps the scenarios inserted by the last import, so the scenario list can highlight them.
 * It is updated by [BackupRepository.importScenarios] once an import is over.
 */
interface ImportedScenariosHolder {

    /** The type and database identifier on this device of the scenarios inserted by the last import. */
    val importedScenarios: StateFlow<Set<ScenarioKey>>

    /** Forget the scenarios of the last import, once they have been shown to the user. */
    fun clear()
}
