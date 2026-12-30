package com.thesoftmax.aiclicker.feature.overlay.config.smart.ui.action.toggleevent

import com.thesoftmax.aiclicker.core.common.designsystem.components.buttons.SegmentedButtonItem
import com.thesoftmax.aiclicker.core.domain.model.action.ToggleEvent
import com.thesoftmax.aiclicker.feature.overlay.config.smart.R

/** The toggle types, in the order of their segmented buttons. */
private val toggleTypes: List<ToggleEvent.ToggleType> = listOf(
    ToggleEvent.ToggleType.ENABLE,
    ToggleEvent.ToggleType.TOGGLE,
    ToggleEvent.ToggleType.DISABLE,
)

/** One segmented button per toggle type, ordered as [toggleTypes]. */
internal val toggleTypeButtonItems: List<SegmentedButtonItem> = listOf(
    SegmentedButtonItem(icon = R.drawable.ds_ic_confirm),
    SegmentedButtonItem(icon = R.drawable.ic_invert),
    SegmentedButtonItem(icon = R.drawable.ds_ic_cancel),
)

/** @return the index of the segmented button of this type, null if there is none. */
internal fun ToggleEvent.ToggleType?.toButtonIndex(): Int? =
    this?.let(toggleTypes::indexOf)

/** @return the toggle type of the segmented button at this index, null if no button is selected. */
internal fun Int?.toToggleType(): ToggleEvent.ToggleType? =
    this?.let(toggleTypes::getOrNull)
