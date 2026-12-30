package com.thesoftmax.aiclicker.feature.launcher.domain.usecase

import com.thesoftmax.aiclicker.core.base.di.Dispatcher
import com.thesoftmax.aiclicker.core.base.di.HiltCoroutineDispatchers.IO
import com.thesoftmax.aiclicker.core.domain.SmartRepository
import com.thesoftmax.aiclicker.core.dumb.domain.IDumbRepository

import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.withContext

import javax.inject.Inject

/** Copies an existing scenario, with all its content, into a new scenario. */
class CopyScenarioUseCase @Inject constructor(
    @param:Dispatcher(IO) private val ioDispatcher: CoroutineDispatcher,
    private val smartRepository: SmartRepository,
    private val dumbRepository: IDumbRepository,
) {

    /**
     * @param scenarioId the database identifier of the scenario to copy.
     * @param isSmart true if the scenario to copy is a smart scenario, false for a dumb one.
     * @param copyName the name of the new scenario.
     *
     * @return true if the copy is successful, false if not.
     */
    suspend operator fun invoke(scenarioId: Long, isSmart: Boolean, copyName: String): Boolean =
        withContext(ioDispatcher) {
            if (isSmart) smartRepository.addScenarioCopy(scenarioId, copyName)
            else dumbRepository.addDumbScenarioCopy(scenarioId, copyName)
        }
}
