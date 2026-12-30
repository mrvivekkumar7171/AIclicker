package com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.model.action

import androidx.annotation.DrawableRes
import com.thesoftmax.aiclicker.core.base.identifier.Identifier

data class ActionUiItem(
    val id: Identifier,
    @param:DrawableRes val icon: Int,
    val name: String,
    val description: String,
    val isInError: Boolean,
)