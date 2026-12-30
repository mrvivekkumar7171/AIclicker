package com.thesoftmax.aiclicker.code.smart.detectionmodels.text

import com.thesoftmax.aiclicker.code.smart.detectionmodels.text.domain.OCRAlphabet
import com.thesoftmax.aiclicker.code.smart.detectionmodels.text.domain.OCRModel
import kotlinx.coroutines.flow.Flow

interface OCRModelsRepository {

    val recognitionModels: Flow<Set<OCRModel.Recognition>>

    suspend fun getDetectionModel(): OCRModel.Detection?

    suspend fun getRecognitionModelPath(alphabet: OCRAlphabet): String?

    suspend fun downloadRecognitionModel(alphabet: OCRAlphabet)
}