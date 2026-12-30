package com.thesoftmax.aiclicker.code.smart.detectionmodels.text.domain

sealed class OCRModel {

    abstract val state: OCRModelState

    data class Detection(
        override val state: OCRModelState,
    ): OCRModel()

    data class Recognition(
        override val state: OCRModelState,
        val alphabet: OCRAlphabet,
    ): OCRModel()
}
