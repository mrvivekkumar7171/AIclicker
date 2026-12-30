package com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.usecase.alphabet

import com.thesoftmax.aiclicker.code.smart.detectionmodels.text.OCRModelsRepository
import com.thesoftmax.aiclicker.code.smart.detectionmodels.text.domain.OCRAlphabet
import com.thesoftmax.aiclicker.code.smart.detectionmodels.text.domain.OCRModelState

import kotlinx.coroutines.flow.first
import javax.inject.Inject

class DownloadAlphabetModelUseCase @Inject constructor(
    private val ocrModelsRepository: OCRModelsRepository,
) {

    /** Download the recognition model of [alphabet]. Ignored if it is already installed or downloading. */
    suspend operator fun invoke(alphabet: OCRAlphabet) {
        val model = ocrModelsRepository.recognitionModels.first().find { it.alphabet == alphabet } ?: return
        if (model.state != OCRModelState.Downloadable) return

        ocrModelsRepository.downloadRecognitionModel(alphabet)
    }
}
