package com.thesoftmax.aiclicker.core.common.designsystem.components.scenario

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.indication
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.ripple
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp

import com.thesoftmax.aiclicker.core.common.designsystem.R
import com.thesoftmax.aiclicker.core.common.designsystem.preview.ComponentPreviews
import com.thesoftmax.aiclicker.core.common.designsystem.theme.AiClickerTheme

/**
 * Filters and sorts a list of scenarios: `[filter] [sort type] [order]`.
 *
 * @param T the type of the sort options.
 * @param sortTitle the text of a sort option, shown in the sort button and its menu.
 * @param sortIcon the drawable resource of a sort option, shown in the sort button and its menu.
 */
@Composable
fun <T> ScenarioFilterSortRow(
    smartVisible: Boolean,
    dumbVisible: Boolean,
    sortOptions: List<T>,
    selectedSort: T,
    sortTitle: @Composable (T) -> String,
    sortIcon: (T) -> Int,
    isReversed: Boolean,
    onSmartVisibleChange: (Boolean) -> Unit,
    onDumbVisibleChange: (Boolean) -> Unit,
    onSortClick: (T) -> Unit,
    onReversedChange: (Boolean) -> Unit,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(AiClickerTheme.spacing.s),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        TypeFilterDropdownButton(
            smartVisible = smartVisible,
            dumbVisible = dumbVisible,
            onSmartVisibleChange = onSmartVisibleChange,
            onDumbVisibleChange = onDumbVisibleChange,
            modifier = Modifier.weight(1f),
        )
        SortDropdownButton(
            sortOptions = sortOptions,
            selectedSort = selectedSort,
            sortTitle = sortTitle,
            sortIcon = sortIcon,
            onSortClick = onSortClick,
            modifier = Modifier.weight(1f),
        )
        SortOrderButton(
            isReversed = isReversed,
            onClick = { onReversedChange(!isReversed) },
        )
    }
}

private enum class ScenarioTypeFilter { ALL, SMART, SIMPLE }

/** Displays the active scenario type filter, and opens a menu to switch between All, Smart, and Simple. */
@Composable
private fun TypeFilterDropdownButton(
    smartVisible: Boolean,
    dumbVisible: Boolean,
    onSmartVisibleChange: (Boolean) -> Unit,
    onDumbVisibleChange: (Boolean) -> Unit,
    modifier: Modifier = Modifier,
) {
    var isMenuShown by remember { mutableStateOf(false) }

    val selectedFilter = when {
        smartVisible && !dumbVisible -> ScenarioTypeFilter.SMART
        !smartVisible && dumbVisible -> ScenarioTypeFilter.SIMPLE
        else -> ScenarioTypeFilter.ALL
    }
    val selectedLabel = stringResource(selectedFilter.labelRes)

    Box(modifier = modifier) {
        FilterSortPillButton(
            iconRes = R.drawable.ds_ic_filter,
            label = selectedLabel,
            onClick = { isMenuShown = true },
            modifier = Modifier.fillMaxWidth(),
        )

        DropdownMenu(expanded = isMenuShown, onDismissRequest = { isMenuShown = false }) {
            ScenarioTypeFilter.entries.forEach { filter ->
                DropdownMenuItem(
                    text = { Text(stringResource(filter.labelRes)) },
                    onClick = {
                        isMenuShown = false
                        // Always enable before disabling to avoid a transient (false, false) state.
                        when (filter) {
                            ScenarioTypeFilter.ALL -> {
                                if (!smartVisible) onSmartVisibleChange(true)
                                if (!dumbVisible) onDumbVisibleChange(true)
                            }
                            ScenarioTypeFilter.SMART -> {
                                if (!smartVisible) onSmartVisibleChange(true)
                                if (dumbVisible) onDumbVisibleChange(false)
                            }
                            ScenarioTypeFilter.SIMPLE -> {
                                if (!dumbVisible) onDumbVisibleChange(true)
                                if (smartVisible) onSmartVisibleChange(false)
                            }
                        }
                    },
                    trailingIcon = {
                        if (filter == selectedFilter) {
                            Icon(painter = painterResource(R.drawable.ds_ic_confirm), contentDescription = null)
                        }
                    },
                )
            }
        }
    }
}

private val ScenarioTypeFilter.labelRes: Int
    get() = when (this) {
        ScenarioTypeFilter.ALL -> R.string.ds_scenario_type_all
        ScenarioTypeFilter.SMART -> R.string.ds_scenario_type_smart
        ScenarioTypeFilter.SIMPLE -> R.string.ds_scenario_type_dumb
    }

/** Displays the current sort option, and opens a menu to change it. */
@Composable
private fun <T> SortDropdownButton(
    sortOptions: List<T>,
    selectedSort: T,
    sortTitle: @Composable (T) -> String,
    sortIcon: (T) -> Int,
    onSortClick: (T) -> Unit,
    modifier: Modifier = Modifier,
) {
    var isMenuShown by remember { mutableStateOf(false) }

    Box(modifier = modifier) {
        FilterSortPillButton(
            iconRes = sortIcon(selectedSort),
            label = sortTitle(selectedSort),
            onClick = { isMenuShown = true },
            modifier = Modifier.fillMaxWidth(),
        )

        DropdownMenu(expanded = isMenuShown, onDismissRequest = { isMenuShown = false }) {
            sortOptions.forEach { option ->
                DropdownMenuItem(
                    text = { Text(sortTitle(option)) },
                    onClick = {
                        isMenuShown = false
                        onSortClick(option)
                    },
                    leadingIcon = { Icon(painter = painterResource(sortIcon(option)), contentDescription = null) },
                    trailingIcon = {
                        if (option == selectedSort) {
                            Icon(painter = painterResource(R.drawable.ds_ic_confirm), contentDescription = null)
                        }
                    },
                )
            }
        }
    }
}

@Composable
private fun FilterSortPillButton(
    iconRes: Int,
    label: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val interactionSource = remember { MutableInteractionSource() }

    Box(
        modifier = modifier
            .height(AiClickerTheme.dimensions.minTouchTarget)
            .clickable(
                interactionSource = interactionSource,
                indication = null,
                role = Role.DropdownList,
                onClick = onClick,
            ),
        contentAlignment = Alignment.Center,
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(PillHeight)
                .clip(PillShape)
                .background(MaterialTheme.colorScheme.surfaceContainer)
                .border(PillBorder, MaterialTheme.colorScheme.outlineVariant, PillShape)
                .indication(interactionSource, ripple())
                .padding(horizontal = AiClickerTheme.spacing.m),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Icon(
                painter = painterResource(iconRes),
                contentDescription = null,
                modifier = Modifier.size(PillIconSize),
                tint = MaterialTheme.colorScheme.onSurface,
            )
            Text(
                text = label,
                style = MaterialTheme.typography.titleSmall,
                color = MaterialTheme.colorScheme.onSurface,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier.padding(start = AiClickerTheme.spacing.s),
            )
        }
    }
}

@Composable
private fun SortOrderButton(isReversed: Boolean, onClick: () -> Unit) {
    val interactionSource = remember { MutableInteractionSource() }

    Box(
        modifier = Modifier
            .clickable(
                interactionSource = interactionSource,
                indication = null,
                role = Role.Button,
                onClick = onClick,
            )
            .size(width = OrderButtonSize, height = AiClickerTheme.dimensions.minTouchTarget),
        contentAlignment = Alignment.Center,
    ) {
        Box(
            modifier = Modifier
                .size(OrderButtonSize)
                .clip(PillShape)
                .background(
                    if (isReversed) MaterialTheme.colorScheme.secondaryContainer
                    else MaterialTheme.colorScheme.surfaceContainer
                )
                .border(PillBorder, MaterialTheme.colorScheme.outlineVariant, PillShape)
                .indication(interactionSource, ripple()),
            contentAlignment = Alignment.Center,
        ) {
            Icon(
                painter = painterResource(
                    if (isReversed) R.drawable.ds_ic_arrow_upward else R.drawable.ds_ic_arrow_downward
                ),
                contentDescription = stringResource(
                    if (isReversed) R.string.ds_content_desc_sort_order_reversed
                    else R.string.ds_content_desc_sort_order_default
                ),
                modifier = Modifier.size(PillIconSize),
                tint =
                    if (isReversed) MaterialTheme.colorScheme.onSecondaryContainer
                    else MaterialTheme.colorScheme.onSurface,
            )
        }
    }
}

private val PillHeight = 40.dp
private val OrderButtonSize = 40.dp
private val PillIconSize = 18.dp
private val PillBorder = 1.dp
private val PillShape = RoundedCornerShape(10.dp)

@ComponentPreviews
@Composable
private fun ScenarioFilterSortRowPreview() {
    AiClickerTheme(dynamicColor = false) {
        Surface {
            Column(modifier = Modifier.padding(horizontal = AiClickerTheme.spacing.l)) {
                val options = listOf(
                    R.string.ds_scenario_sort_by_name to R.drawable.ds_ic_sort_name,
                    R.string.ds_scenario_sort_by_recent to R.drawable.ds_ic_sort_recent,
                    R.string.ds_scenario_sort_by_most_used to R.drawable.ds_ic_most_used,
                )
                listOf(
                    Triple(options[0], true, false),
                    Triple(options[2], false, true),
                ).forEach { (selected, dumbVisible, isReversed) ->
                    ScenarioFilterSortRow(
                        smartVisible = true,
                        dumbVisible = dumbVisible,
                        sortOptions = options,
                        selectedSort = selected,
                        sortTitle = { option -> stringResource(option.first) },
                        sortIcon = { option -> option.second },
                        isReversed = isReversed,
                        onSmartVisibleChange = {},
                        onDumbVisibleChange = {},
                        onSortClick = {},
                        onReversedChange = {},
                        modifier = Modifier.fillMaxWidth(),
                    )
                }
            }
        }
    }
}
