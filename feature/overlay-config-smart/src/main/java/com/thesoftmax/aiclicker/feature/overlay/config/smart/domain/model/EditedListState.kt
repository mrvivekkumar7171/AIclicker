package com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.model

data class EditedListState<EditedType>(
    val value: List<EditedType>?,
    val itemValidity: List<Boolean>,
    val hasChanged: Boolean,
    val canBeSaved: Boolean,
)