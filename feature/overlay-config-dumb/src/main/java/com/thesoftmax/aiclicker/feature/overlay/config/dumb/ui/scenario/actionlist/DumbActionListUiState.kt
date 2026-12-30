package com.thesoftmax.aiclicker.feature.overlay.config.dumb.ui.scenario.actionlist

import com.thesoftmax.aiclicker.feature.overlay.config.dumb.ui.actions.copy.DumbActionDetails

/**
 * State of the [DumbActionListPage].
 *
 * @param actions the actions of the dumb scenario, in their execution order.
 * @param isCopyVisible true if the copy button should be displayed.
 */
internal data class DumbActionListUiState(
    val actions: List<DumbActionDetails>,
    val isCopyVisible: Boolean,
)
