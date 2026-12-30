package com.thesoftmax.aiclicker.feature.launcher.ui.scenarios.creation

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes

import com.thesoftmax.aiclicker.feature.launcher.R

/** State of the [ScenarioCreationDialog]. */
data class ScenarioCreationUiState(
    val name: String,
    val nameError: Boolean,
    val selectedType: ScenarioType,
    /** True to warn the user that the smart scenarios are limited without the pro mode. */
    val showPaidLimitationWarning: Boolean,
    val canBeSaved: Boolean,
    /** True once the scenario is saved in the database, the dialog should then be closed. */
    val isCreated: Boolean,
)

enum class ScenarioType(
    @param:StringRes val title: Int,
    @param:StringRes val description: Int,
    @param:DrawableRes val icon: Int,
) {
    DUMB(R.string.ds_scenario_type_dumb, R.string.item_desc_dumb_scenario, R.drawable.ds_ic_scenario_dumb),
    SMART(R.string.ds_scenario_type_smart, R.string.item_desc_smart_scenario, R.drawable.ds_ic_scenario_smart),
}
