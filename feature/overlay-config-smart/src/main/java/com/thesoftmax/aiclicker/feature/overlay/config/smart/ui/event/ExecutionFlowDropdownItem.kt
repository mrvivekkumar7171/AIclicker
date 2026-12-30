package com.thesoftmax.aiclicker.feature.overlay.config.smart.ui.event

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes

import com.thesoftmax.aiclicker.core.common.designsystem.components.dropdown.DropdownItem
import com.thesoftmax.aiclicker.core.domain.model.event.EventExecutionFlow
import com.thesoftmax.aiclicker.feature.overlay.config.smart.R

/** Item of the dropdown selecting the [EventExecutionFlow] of an event. */
internal sealed class ExecutionFlowDropdownItem(
    val executionFlow: EventExecutionFlow,
    @StringRes title: Int,
    @param:StringRes val description: Int,
    @DrawableRes icon: Int,
) : DropdownItem(title = title, icon = icon) {

    data object BreakFrame : ExecutionFlowDropdownItem(
        executionFlow = EventExecutionFlow.BREAK_FRAME,
        title = R.string.field_event_execution_flow_break_frame,
        description = R.string.field_event_execution_flow_desc_break_frame,
        icon = R.drawable.ic_execution_flow_break_frame,
    )

    data object BreakGroup : ExecutionFlowDropdownItem(
        executionFlow = EventExecutionFlow.BREAK_GROUP,
        title = R.string.field_event_execution_flow_break_group,
        description = R.string.field_event_execution_flow_desc_break_group,
        icon = R.drawable.ic_execution_flow_break_group,
    )

    data object Continue : ExecutionFlowDropdownItem(
        executionFlow = EventExecutionFlow.CONTINUE,
        title = R.string.field_event_execution_flow_continue,
        description = R.string.field_event_execution_flow_desc_continue,
        icon = R.drawable.ic_execution_flow_continue,
    )
}

/** Displayed order of the items, independent from the enum declaration order. */
internal val executionFlowDropdownItems: List<ExecutionFlowDropdownItem> = listOf(
    ExecutionFlowDropdownItem.BreakFrame,
    ExecutionFlowDropdownItem.BreakGroup,
    ExecutionFlowDropdownItem.Continue,
)

internal fun EventExecutionFlow.toDropdownItem(): ExecutionFlowDropdownItem =
    when (this) {
        EventExecutionFlow.BREAK_FRAME -> ExecutionFlowDropdownItem.BreakFrame
        EventExecutionFlow.BREAK_GROUP -> ExecutionFlowDropdownItem.BreakGroup
        EventExecutionFlow.CONTINUE -> ExecutionFlowDropdownItem.Continue
    }
