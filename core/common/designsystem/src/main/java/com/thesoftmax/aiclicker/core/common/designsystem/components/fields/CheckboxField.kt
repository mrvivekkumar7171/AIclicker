package com.thesoftmax.aiclicker.core.common.designsystem.components.fields

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.selection.toggleable
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.Role

import com.thesoftmax.aiclicker.core.common.designsystem.components.text.FieldDescription
import com.thesoftmax.aiclicker.core.common.designsystem.components.text.TitleAndDescription
import com.thesoftmax.aiclicker.core.common.designsystem.preview.ComponentPreviews
import com.thesoftmax.aiclicker.core.common.designsystem.theme.AiClickerTheme


/** Field selecting an option among several that can be selected together, with a checkbox at its end. */
@Composable
fun CheckboxField(
    title: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit,
    modifier: Modifier = Modifier,
    description: FieldDescription? = null,
    enabled: Boolean = true,
) {
    FieldRow(
        modifier = modifier.toggleable(
            value = checked,
            enabled = enabled,
            role = Role.Checkbox,
            onValueChange = onCheckedChange,
        ),
        enabled = enabled,
        // The row handles the toggle: without onCheckedChange, the checkbox doesn't reserve a minimum touch target size.
        trailing = { Checkbox(checked = checked, onCheckedChange = null) },
    ) {
        TitleAndDescription(title = title, description = description)
    }
}

@ComponentPreviews
@Composable
private fun CheckboxFieldPreview() {
    AiClickerTheme(dynamicColor = false) {
        Surface {
            Column(modifier = Modifier.padding(AiClickerTheme.spacing.l)) {
                var firstChecked by remember { mutableStateOf(true) }
                CheckboxField(
                    title = "First option",
                    checked = firstChecked,
                    onCheckedChange = { firstChecked = it },
                    description = FieldDescription.Single("Option description"),
                )
                var secondChecked by remember { mutableStateOf(false) }
                CheckboxField(
                    title = "Second option",
                    checked = secondChecked,
                    onCheckedChange = { secondChecked = it },
                )
                CheckboxField(
                    title = "Disabled option",
                    checked = true,
                    onCheckedChange = {},
                    enabled = false,
                )
            }
        }
    }
}
