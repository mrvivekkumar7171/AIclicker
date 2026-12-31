package com.thesoftmax.aiclicker.core.common.designsystem.components.dropdown

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenu
import androidx.compose.material3.ExposedDropdownMenuAnchorType
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow

import com.thesoftmax.aiclicker.core.common.designsystem.R
import com.thesoftmax.aiclicker.core.common.designsystem.preview.ComponentPreviews
import com.thesoftmax.aiclicker.core.common.designsystem.theme.AiClickerTheme
import com.thesoftmax.aiclicker.core.common.designsystem.theme.LocalShowDescriptions


/**
 * Read only field selecting one of [items] in a dropdown menu.
 *
 * @param itemModifier modifier applied to each menu entry, to track the position of an entry for example.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun <T : DropdownItem> DropdownField(
    items: List<T>,
    selectedItem: T?,
    onItemSelected: (T) -> Unit,
    modifier: Modifier = Modifier,
    label: String? = null,
    enabled: Boolean = true,
    itemModifier: (T) -> Modifier = { Modifier },
) {
    var expanded by remember { mutableStateOf(false) }

    ExposedDropdownMenuBox(
        expanded = expanded,
        onExpandedChange = { expanded = enabled && it },
        modifier = modifier,
    ) {
        OutlinedTextField(
            value = selectedItem?.let { stringResource(it.title) } ?: "",
            onValueChange = {},
            modifier = Modifier
                .fillMaxWidth()
                .menuAnchor(ExposedDropdownMenuAnchorType.PrimaryNotEditable, enabled),
            enabled = enabled,
            readOnly = true,
            singleLine = true,
            label = label?.let { { Text(text = it) } },
            leadingIcon = selectedItem?.icon?.let { icon -> { Icon(painterResource(icon), contentDescription = null) } },
            trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded) },
            supportingText = selectedItem?.helperText
                ?.takeIf { LocalShowDescriptions.current }
                ?.let { helper -> { Text(text = stringResource(helper)) } },
            colors = ExposedDropdownMenuDefaults.outlinedTextFieldColors(),
        )

        ExposedDropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false },
        ) {
            items.forEach { item ->
                DropdownMenuItem(
                    text = {
                        Text(
                            text = stringResource(item.title),
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                        )
                    },
                    onClick = {
                        expanded = false
                        onItemSelected(item)
                    },
                    modifier = itemModifier(item),
                    leadingIcon = item.icon?.let { icon -> { Icon(painterResource(icon), contentDescription = null) } },
                    contentPadding = ExposedDropdownMenuDefaults.ItemContentPadding,
                )
            }
        }
    }
}

@ComponentPreviews
@Composable
private fun DropdownFieldPreview() {
    AiClickerTheme(dynamicColor = false) {
        Surface {
            Column(
                modifier = Modifier.padding(AiClickerTheme.spacing.l),
                verticalArrangement = Arrangement.spacedBy(AiClickerTheme.spacing.s),
            ) {
                var timeUnit by remember { mutableStateOf<TimeUnitDropdownItem>(TimeUnitDropdownItem.Seconds) }
                DropdownField(
                    items = timeUnitDropdownItems,
                    selectedItem = timeUnit,
                    onItemSelected = { timeUnit = it },
                    label = stringResource(R.string.ds_dropdown_label_time_unit),
                )

                val itemsWithIcons = listOf(
                    DropdownItem(
                        title = R.string.ds_dropdown_label_time_unit_ms,
                        helperText = R.string.ds_content_desc_clear_text,
                        icon = R.drawable.ds_ic_finger,
                    ),
                    DropdownItem(title = R.string.ds_dropdown_label_time_unit_h, icon = R.drawable.ds_ic_add),
                )
                var selected by remember { mutableStateOf(itemsWithIcons.first()) }
                DropdownField(
                    items = itemsWithIcons,
                    selectedItem = selected,
                    onItemSelected = { selected = it },
                    label = "With icons and helper text",
                )

                DropdownField(
                    items = timeUnitDropdownItems,
                    selectedItem = TimeUnitDropdownItem.Minutes,
                    onItemSelected = {},
                    label = "Disabled",
                    enabled = false,
                )
            }
        }
    }
}
