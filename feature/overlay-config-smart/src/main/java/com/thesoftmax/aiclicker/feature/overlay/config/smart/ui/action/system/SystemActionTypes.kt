package com.thesoftmax.aiclicker.feature.overlay.config.smart.ui.action.system

import androidx.annotation.StringRes

import com.thesoftmax.aiclicker.core.common.designsystem.components.dropdown.DropdownItem
import com.thesoftmax.aiclicker.core.domain.model.action.SystemAction
import com.thesoftmax.aiclicker.feature.overlay.config.smart.R


sealed class SystemActionTypeItem(
    @StringRes title: Int,
) : DropdownItem(title) {

    data object Back : SystemActionTypeItem(
        title = R.string.field_dropdown_system_action_type_back,
    )

    data object Home : SystemActionTypeItem(
        title = R.string.field_dropdown_system_action_type_home,
    )

    data object RecentApps : SystemActionTypeItem(
        title = R.string.field_dropdown_system_action_type_recent_apps,
    )
}

internal val systemActionTypeItems: List<SystemActionTypeItem>
    get() = listOf(
        SystemActionTypeItem.Back,
        SystemActionTypeItem.Home,
        SystemActionTypeItem.RecentApps,
    )

internal fun SystemAction.Type.toTypeItem(): SystemActionTypeItem =
    when (this) {
        SystemAction.Type.BACK -> SystemActionTypeItem.Back
        SystemAction.Type.HOME -> SystemActionTypeItem.Home
        SystemAction.Type.RECENT_APPS -> SystemActionTypeItem.RecentApps
    }

internal fun SystemActionTypeItem.toSystemActionType(): SystemAction.Type =
    when (this) {
        SystemActionTypeItem.Back -> SystemAction.Type.BACK
        SystemActionTypeItem.Home -> SystemAction.Type.HOME
        SystemActionTypeItem.RecentApps -> SystemAction.Type.RECENT_APPS
    }