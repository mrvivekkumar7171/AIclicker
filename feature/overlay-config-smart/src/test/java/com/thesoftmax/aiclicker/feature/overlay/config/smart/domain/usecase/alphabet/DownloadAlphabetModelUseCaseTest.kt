package com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.usecase.alphabet

import com.thesoftmax.aiclicker.code.smart.detectionmodels.text.OCRModelsRepository
import com.thesoftmax.aiclicker.code.smart.detectionmodels.text.domain.OCRAlphabet
import com.thesoftmax.aiclicker.code.smart.detectionmodels.text.domain.OCRModel
import com.thesoftmax.aiclicker.code.smart.detectionmodels.text.domain.OCRModelState

import io.mockk.coVerify
import io.mockk.every
import io.mockk.mockk

import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.runTest

import org.junit.Before
import org.junit.Test

class DownloadAlphabetModelUseCaseTest {

    private val mockOcrModelsRepository: OCRModelsRepository = mockk(relaxed = true)

    private lateinit var useCase: DownloadAlphabetModelUseCase

    @Before
    fun setUp() {
        useCase = DownloadAlphabetModelUseCase(mockOcrModelsRepository)
    }

    @Test
    fun `downloadable model is downloaded`() = runTest {
        mockModels(recognitionModel(OCRAlphabet.LATIN, OCRModelState.Downloadable))

        useCase(OCRAlphabet.LATIN)

        coVerify(exactly = 1) { mockOcrModelsRepository.downloadRecognitionModel(OCRAlphabet.LATIN) }
    }

    @Test
    fun `downloading model is not downloaded again`() = runTest {
        mockModels(recognitionModel(OCRAlphabet.LATIN, OCRModelState.Downloading(progress = 42)))

        useCase(OCRAlphabet.LATIN)

        coVerify(exactly = 0) { mockOcrModelsRepository.downloadRecognitionModel(any()) }
    }

    @Test
    fun `installed model is not downloaded`() = runTest {
        mockModels(recognitionModel(OCRAlphabet.LATIN, OCRModelState.Installed("path/latin")))

        useCase(OCRAlphabet.LATIN)

        coVerify(exactly = 0) { mockOcrModelsRepository.downloadRecognitionModel(any()) }
    }

    @Test
    fun `unknown model is not downloaded`() = runTest {
        mockModels(recognitionModel(OCRAlphabet.KOREAN, OCRModelState.Downloadable))

        useCase(OCRAlphabet.LATIN)

        coVerify(exactly = 0) { mockOcrModelsRepository.downloadRecognitionModel(any()) }
    }

    @Test
    fun `only the requested model is downloaded`() = runTest {
        mockModels(
            recognitionModel(OCRAlphabet.LATIN, OCRModelState.Downloadable),
            recognitionModel(OCRAlphabet.KOREAN, OCRModelState.Downloadable),
        )

        useCase(OCRAlphabet.KOREAN)

        coVerify(exactly = 1) { mockOcrModelsRepository.downloadRecognitionModel(OCRAlphabet.KOREAN) }
        coVerify(exactly = 0) { mockOcrModelsRepository.downloadRecognitionModel(OCRAlphabet.LATIN) }
    }

    // region helpers

    private fun mockModels(vararg models: OCRModel.Recognition) {
        every { mockOcrModelsRepository.recognitionModels } returns flowOf(models.toSet())
    }

    private fun recognitionModel(alphabet: OCRAlphabet, state: OCRModelState): OCRModel.Recognition =
        OCRModel.Recognition(state = state, alphabet = alphabet)

    // endregion
}
