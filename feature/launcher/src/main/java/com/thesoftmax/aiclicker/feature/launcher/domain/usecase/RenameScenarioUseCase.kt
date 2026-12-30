package com.thesoftmax.aiclicker.feature.launcher.domain.usecase

import com.thesoftmax.aiclicker.core.base.di.Dispatcher
import com.thesoftmax.aiclicker.core.base.di.HiltCoroutineDispatchers.IO
import com.thesoftmax.aiclicker.core.domain.SmartRepository
import com.thesoftmax.aiclicker.core.dumb.domain.IDumbRepository

import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.withContext

import javax.inject.Inject

/** Changes the name of an existing scenario. */
class RenameScenarioUseCase @Inject constructor(
    @param:Dispatcher(IO) private val ioDispatcher: CoroutineDispatcher,
    private val smartRepository: SmartRepository,
    private val dumbRepository: IDumbRepository,
) {

    /**
     * @param scenarioId the database identifier of the scenario to rename.
     * @param isSmart true if the scenario to rename is a smart scenario, false for a dumb one.
     * @param newName the new name of the scenario.
     */
    suspend operator fun invoke(scenarioId: Long, isSmart: Boolean, newName: String) {
        withContext(ioDispatcher) {
            if (isSmart) smartRepository.renameScenario(scenarioId, newName)
            else dumbRepository.renameDumbScenario(scenarioId, newName)
        }
    }
}
