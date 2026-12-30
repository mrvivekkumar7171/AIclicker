package com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.model.condition

import androidx.annotation.DrawableRes

import com.thesoftmax.aiclicker.core.base.identifier.Identifier

/** A trigger condition, displayed with its type icon and a description of what triggers it. */
data class TriggerConditionUiItem(
    val id: Identifier,
    val name: String,
    val description: String,
    @param:DrawableRes val icon: Int,
    val isInError: Boolean,
)
