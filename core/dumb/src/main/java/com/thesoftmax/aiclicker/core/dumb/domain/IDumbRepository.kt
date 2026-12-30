package com.thesoftmax.aiclicker.core.dumb.domain

import com.thesoftmax.aiclicker.core.base.identifier.Identifier
import com.thesoftmax.aiclicker.core.dumb.data.database.DumbScenarioWithActions
import com.thesoftmax.aiclicker.core.dumb.domain.model.DumbAction
import com.thesoftmax.aiclicker.core.dumb.domain.model.DumbScenario

import kotlinx.coroutines.flow.Flow

interface IDumbRepository {

    val dumbScenarios: Flow<List<DumbScenario>>

    suspend fun getDumbScenario(dbId: Long): DumbScenario?

    fun getDumbScenarioFlow(dbId: Long): Flow<DumbScenario?>

    fun getAllDumbActionsFlowExcept(scenarioDbId: Long): Flow<List<DumbAction>>

    suspend fun addDumbScenario(scenario: DumbScenario)

    suspend fun addDumbScenarioCopy(scenario: DumbScenarioWithActions, copyName: String): Long?

    suspend fun addDumbScenarioCopy(scenarioId: Long, copyName: String): Boolean

    suspend fun updateDumbScenario(scenario: DumbScenario)

    suspend fun renameDumbScenario(scenarioId: Long, name: String)

    suspend fun deleteDumbScenario(scenario: DumbScenario)

    suspend fun markAsUsed(scenarioId: Identifier)
}
