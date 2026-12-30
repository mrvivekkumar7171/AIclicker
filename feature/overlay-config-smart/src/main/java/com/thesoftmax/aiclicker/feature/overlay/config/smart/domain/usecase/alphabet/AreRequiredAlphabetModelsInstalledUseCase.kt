package com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.usecase.alphabet

import com.thesoftmax.aiclicker.code.smart.detectionmodels.text.domain.OCRModelState

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject


class AreRequiredAlphabetModelsInstalledUseCase @Inject constructor(
    private val getRequiredAlphabetModelsUseCase: GetRequiredAlphabetModelsUseCase,
) {

    operator fun invoke(scenarioId: Long): Flow<Boolean> =
        getRequiredAlphabetModelsUseCase(scenarioId)
            .map { models ->
                models.find { model -> model.state !is OCRModelState.Installed } == null
            }

}

