package com.thesoftmax.aiclicker.feature.overlay.config.smart.ui.common.thirdparty

import android.graphics.drawable.Drawable

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes

import com.thesoftmax.aiclicker.core.common.intents.thirdparty.ThirdPartyApp
import com.thesoftmax.aiclicker.core.common.intents.thirdparty.ThirdPartyAppStatus
import com.thesoftmax.aiclicker.core.domain.model.action.intent.IntentTarget
import com.thesoftmax.aiclicker.core.domain.model.condition.BroadcastSource
import com.thesoftmax.aiclicker.feature.overlay.config.smart.R
import com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.formatters.getTexts
import com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.model.intent.ThirdPartyAppState
import com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.model.thirdparty.ThirdPartyDirectionTexts

/**
 * Item of the [TargetDropdownField].
 *
 * @param value the target or source of this item.
 * @param isThirdPartyApp true if this item belongs to the group of the third party apps.
 */
data class TargetUiItem<T>(
    val value: T,
    @param:StringRes val titleRes: Int,
    @param:StringRes val descriptionRes: Int,
    val icon: TargetIcon,
    val isThirdPartyApp: Boolean,
)

sealed interface TargetIcon {
    data class Resource(@param:DrawableRes val iconRes: Int) : TargetIcon
    data class Application(val icon: Drawable) : TargetIcon
}

/**
 * Get the items of the targets, with only the third party apps that can be used.
 * @param keptTargets the targets always listed, even if their app isn't installed.
 */
internal fun getIntentTargetItems(
    appsState: Map<ThirdPartyApp, ThirdPartyAppState>,
    keptTargets: Set<IntentTarget>,
): List<TargetUiItem<IntentTarget>> =
    IntentTarget.entries
        .filter { target -> target in keptTargets || target.app.isListed(appsState) }
        .map { target ->
            val app = target.app
            when {
                app != null -> app.toItem(target, app.getTexts().sending, appsState)
                target == IntentTarget.START_APP -> TargetUiItem(
                    value = target,
                    titleRes = R.string.item_intent_target_start_app_title,
                    descriptionRes = R.string.item_intent_target_start_app_desc,
                    icon = TargetIcon.Resource(R.drawable.ic_action_send_intent),
                    isThirdPartyApp = false,
                )
                else -> TargetUiItem(
                    value = target,
                    titleRes = R.string.item_intent_target_raw_title,
                    descriptionRes = R.string.item_intent_target_raw_desc,
                    icon = TargetIcon.Resource(R.drawable.ic_settings_advanced),
                    isThirdPartyApp = false,
                )
            }
        }

/**
 * Get the items of the sources, with only the third party apps that can be used.
 * @param keptSources the sources always listed, even if their app isn't installed.
 */
internal fun getBroadcastSourceItems(
    appsState: Map<ThirdPartyApp, ThirdPartyAppState>,
    keptSources: Set<BroadcastSource>,
): List<TargetUiItem<BroadcastSource>> =
    BroadcastSource.entries
        .filter { source -> source in keptSources || source.app.isListed(appsState) }
        .map { source ->
            val app = source.app
            when {
                app != null -> app.toItem(source, app.getTexts().reception, appsState)
                source == BroadcastSource.SYSTEM -> TargetUiItem(
                    value = source,
                    titleRes = R.string.item_broadcast_source_system_title,
                    descriptionRes = R.string.item_broadcast_source_system_desc,
                    icon = TargetIcon.Resource(R.drawable.ic_condition_broadcast_received),
                    isThirdPartyApp = false,
                )
                else -> TargetUiItem(
                    value = source,
                    titleRes = R.string.item_broadcast_source_raw_title,
                    descriptionRes = R.string.item_broadcast_source_raw_desc,
                    icon = TargetIcon.Resource(R.drawable.ic_settings_advanced),
                    isThirdPartyApp = false,
                )
            }
        }

private fun ThirdPartyApp?.isListed(appsState: Map<ThirdPartyApp, ThirdPartyAppState>): Boolean {
    if (this == null) return true
    val state = appsState[this] ?: return false
    return state.status !is ThirdPartyAppStatus.NotInstalled
}

private fun <T> ThirdPartyApp.toItem(
    value: T,
    texts: ThirdPartyDirectionTexts,
    appsState: Map<ThirdPartyApp, ThirdPartyAppState>,
): TargetUiItem<T> =
    TargetUiItem(
        value = value,
        titleRes = getTexts().nameRes,
        descriptionRes = texts.descriptionRes,
        icon = appsState[this]?.icon?.let(TargetIcon::Application)
            ?: TargetIcon.Resource(R.drawable.ic_application_missing),
        isThirdPartyApp = true,
    )
