package com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.usecase.alphabet

import com.thesoftmax.aiclicker.code.smart.detectionmodels.text.OCRModelsRepository
import com.thesoftmax.aiclicker.code.smart.detectionmodels.text.domain.OCRAlphabet
import com.thesoftmax.aiclicker.code.smart.detectionmodels.text.domain.OCRModel
import com.thesoftmax.aiclicker.core.domain.SmartRepository
import com.thesoftmax.aiclicker.core.domain.model.condition.ScreenCondition
import com.thesoftmax.aiclicker.core.domain.model.event.Event

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class GetRequiredAlphabetModelsUseCase @Inject constructor(
    private val smartRepository: SmartRepository,
    private val ocrModelsRepository: OCRModelsRepository,
) {

    operator fun invoke(scenarioId: Long): Flow<List<OCRModel.Recognition>> = smartRepository
        .getEventsFlow(scenarioId)
        .mapRequiredAlphabets()
        .mapModels(ocrModelsRepository.recognitionModels)

    private fun Flow<List<Event>>.mapRequiredAlphabets(): Flow<Set<OCRAlphabet>> =
        map { events ->
            buildSet {
                events.forEach { event ->
                    event.conditions.forEach { condition ->
                        if (condition is ScreenCondition.Text) add(condition.alphabet)
                    }
                }
            }
        }

    private fun Flow<Set<OCRAlphabet>>.mapModels(models: Flow<Set<OCRModel.Recognition>>): Flow<List<OCRModel.Recognition>> =
        combine(models) { requiredSet, modelList ->
            buildList {
                requiredSet.forEach { required ->
                    modelList.find { model -> model.alphabet == required }?.let { model ->
                        add(model)
                    }
                }
            }
        }
}