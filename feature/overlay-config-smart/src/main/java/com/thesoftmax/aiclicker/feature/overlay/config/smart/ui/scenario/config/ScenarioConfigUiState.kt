package com.thesoftmax.aiclicker.feature.overlay.config.smart.ui.scenario.config

import androidx.annotation.StringRes
import com.thesoftmax.aiclicker.core.common.designsystem.components.dropdown.DropdownItem
import com.thesoftmax.aiclicker.feature.overlay.config.smart.R

data class ScenarioConfigUiState(
    val name: String,
    val randomizeChecked: Boolean,
    val keepScreenOnChecked: Boolean,
    val computeRateState: ComputeRateLimitUiState,
    val qualityUiState: DetectionQualityUiState,
)

data class ComputeRateLimitUiState(
    val isEnabled: Boolean,
    val value: Double,
    val maxValue: Double,
    val unit: ComputeRateUnitDropdownItem
)

data class DetectionQualityUiState(
    val displayText: String,
    val qualityValue: Float,
    val min: Float,
    val max: Float,
)

sealed class ComputeRateUnitDropdownItem(@StringRes title: Int) : DropdownItem(title) {
    data object Minute : ComputeRateUnitDropdownItem(R.string.field_scenario_fps_dropdown_item_minute)
    data object Second : ComputeRateUnitDropdownItem(R.string.field_scenario_fps_dropdown_item_second)
}

fun allComputeRateUnitDropdownItems(): List<ComputeRateUnitDropdownItem> =
    listOf(ComputeRateUnitDropdownItem.Second, ComputeRateUnitDropdownItem.Minute)