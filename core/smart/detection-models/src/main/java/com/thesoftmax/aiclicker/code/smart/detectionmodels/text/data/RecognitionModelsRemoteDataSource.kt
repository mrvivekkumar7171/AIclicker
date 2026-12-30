package com.thesoftmax.aiclicker.code.smart.detectionmodels.text.data

import com.thesoftmax.aiclicker.code.smart.detectionmodels.text.domain.OCRAlphabet
import kotlinx.coroutines.flow.StateFlow

/** Handle remote access to recognition models. */
internal interface RecognitionModelsRemoteDataSource {

    val currentlyDownloading: StateFlow<Map<OCRAlphabet, Int>>

    /**
     * Download and extract a recognition model for an alphabet.
     * @param alphabet the alphabet for the model.
     */
    suspend fun downloadRecognitionModel(alphabet: OCRAlphabet, onSuccess: () -> Unit)
}
