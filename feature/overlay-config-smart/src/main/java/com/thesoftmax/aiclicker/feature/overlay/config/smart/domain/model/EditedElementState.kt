package com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.model

data class EditedElementState<EditedType>(
    val value: EditedType?,
    val hasChanged: Boolean,
    val canBeSaved: Boolean,
)