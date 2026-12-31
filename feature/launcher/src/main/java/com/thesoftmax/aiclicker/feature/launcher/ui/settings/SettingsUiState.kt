package com.thesoftmax.aiclicker.feature.launcher.ui.settings

import androidx.annotation.StringRes

import com.thesoftmax.aiclicker.feature.launcher.R
import com.thesoftmax.aiclicker.feature.launcher.ui.settings.pro.ProFieldUiState

/** State of the [SettingsScreen]. */
data class SettingsUiState(
    /** The switches available on this device, in display order. */
    val switches: List<Switch>,
    val showPrivacySettings: Boolean,
    /** Pro status section, or null if unavailable. */
    val pro: ProFieldUiState?,
    /** The number of permissions not granted yet. */
    val missingPermissionsCount: Int,
    /** Formatted as "versionName - distribution - packageName". */
    val appVersion: String,
) {

    data class Switch(
        val type: SettingsSwitch,
        val checked: Boolean,
    )
}

enum class SettingsSection {
    PERMISSIONS,
    UI,
}

/** Declared in display order within their [section]. */
enum class SettingsSwitch(
    val section: SettingsSection,
    @param:StringRes val title: Int,
    @param:StringRes val description: Int,
) {
    FORCE_ENTIRE_SCREEN(
        SettingsSection.PERMISSIONS,
        R.string.field_force_entire_screen_title,
        R.string.field_force_entire_screen_desc,
    ),
    INPUT_BLOCK_WORKAROUND(
        SettingsSection.PERMISSIONS,
        R.string.field_input_block_workaround_title,
        R.string.field_input_block_workaround_desc,
    ),
    SHOW_DESCRIPTIONS(
        SettingsSection.UI,
        R.string.field_show_descriptions_title,
        R.string.field_show_descriptions_desc,
    ),
    SCENARIO_FILTERS_UI(
        SettingsSection.UI,
        R.string.field_show_scenario_filters_ui_title,
        R.string.field_show_scenario_filters_ui_desc,
    ),
    SHOW_ON_LOCK_SCREEN(
        SettingsSection.UI,
        R.string.field_show_on_lock_screen_title,
        R.string.field_show_on_lock_screen_desc,
    ),
    LEGACY_ACTION_UI(
        SettingsSection.UI,
        R.string.field_legacy_action_ui_title,
        R.string.field_legacy_action_ui_desc,
    ),
    LEGACY_NOTIFICATION_UI(
        SettingsSection.UI,
        R.string.field_legacy_notification_ui_title,
        R.string.field_legacy_notification_ui_desc,
    ),
}
