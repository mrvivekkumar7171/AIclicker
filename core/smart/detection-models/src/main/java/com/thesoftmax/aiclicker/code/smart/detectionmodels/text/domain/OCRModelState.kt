package com.thesoftmax.aiclicker.code.smart.detectionmodels.text.domain

sealed class OCRModelState {

    data object Downloadable : OCRModelState()
    data class Downloading(val progress: Int) : OCRModelState()
    data class Installed(val path: String) : OCRModelState()
}