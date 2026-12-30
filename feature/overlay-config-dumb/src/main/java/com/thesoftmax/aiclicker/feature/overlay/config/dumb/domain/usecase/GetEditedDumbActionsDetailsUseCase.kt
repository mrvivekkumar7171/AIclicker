package com.thesoftmax.aiclicker.feature.overlay.config.dumb.domain.usecase

import android.content.Context

import com.thesoftmax.aiclicker.feature.overlay.config.dumb.domain.DumbEditionRepository
import com.thesoftmax.aiclicker.feature.overlay.config.dumb.ui.actions.copy.DumbActionDetails
import com.thesoftmax.aiclicker.feature.overlay.config.dumb.ui.actions.copy.toDumbActionDetails

import dagger.hilt.android.qualifiers.ApplicationContext

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

import javax.inject.Inject

/** Display details of the actions of the edited dumb scenario, in their execution order. */
internal class GetEditedDumbActionsDetailsUseCase @Inject constructor(
    @param:ApplicationContext private val context: Context,
    private val dumbEditionRepository: DumbEditionRepository,
) {

    /**
     * @param withPositions true to display the position of the clicks in their details.
     * @return the details of the edited actions, or null while no scenario is edited.
     */
    operator fun invoke(withPositions: Boolean): Flow<List<DumbActionDetails>?> =
        dumbEditionRepository.editedDumbScenario.map { scenario ->
            scenario?.dumbActions?.map { action -> action.toDumbActionDetails(context, withPositions) }
        }
}
