package com.thesoftmax.aiclicker.core.dumb.domain

import com.thesoftmax.aiclicker.core.base.identifier.Identifier
import com.thesoftmax.aiclicker.core.dumb.data.DumbScenarioDataSource
import com.thesoftmax.aiclicker.core.dumb.data.database.DumbScenarioWithActions
import com.thesoftmax.aiclicker.core.dumb.domain.model.DumbAction
import com.thesoftmax.aiclicker.core.dumb.domain.model.DumbScenario

import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class DumbRepository @Inject constructor(
    private val dumbScenarioDataSource: DumbScenarioDataSource,
) : IDumbRepository {

    override val dumbScenarios: Flow<List<DumbScenario>> =
        dumbScenarioDataSource.getAllDumbScenarios

    override suspend fun getDumbScenario(dbId: Long): DumbScenario? =
        dumbScenarioDataSource.getDumbScenario(dbId)

    override fun getDumbScenarioFlow(dbId: Long): Flow<DumbScenario?> =
        dumbScenarioDataSource.getDumbScenarioFlow(dbId)

    override fun getAllDumbActionsFlowExcept(scenarioDbId: Long): Flow<List<DumbAction>> =
        dumbScenarioDataSource.getAllDumbActionsExcept(scenarioDbId)

    override suspend fun addDumbScenario(scenario: DumbScenario) {
        dumbScenarioDataSource.addDumbScenario(scenario)
    }

    override suspend fun addDumbScenarioCopy(scenario: DumbScenarioWithActions, copyName: String): Long? =
        dumbScenarioDataSource.addDumbScenarioCopy(scenario, copyName)

    override suspend fun addDumbScenarioCopy(scenarioId: Long, copyName: String): Boolean =
        dumbScenarioDataSource.addDumbScenarioCopy(scenarioId, copyName) != null

    override suspend fun updateDumbScenario(scenario: DumbScenario) {
        dumbScenarioDataSource.updateDumbScenario(scenario)
    }

    override suspend fun renameDumbScenario(scenarioId: Long, name: String) {
        dumbScenarioDataSource.renameDumbScenario(scenarioId, name)
    }

    override suspend fun deleteDumbScenario(scenario: DumbScenario) {
        dumbScenarioDataSource.deleteDumbScenario(scenario)
    }

    override suspend fun markAsUsed(scenarioId: Identifier) {
        dumbScenarioDataSource.markAsUsed(scenarioId.databaseId)
    }
}
