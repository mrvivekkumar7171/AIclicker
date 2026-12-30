package com.thesoftmax.aiclicker.core.common.designsystem.components.fields

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.selection.toggleable
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.semantics.Role
import com.thesoftmax.aiclicker.core.common.designsystem.components.dividers.HorizontalFieldDivider

import com.thesoftmax.aiclicker.core.common.designsystem.components.text.FieldDescription
import com.thesoftmax.aiclicker.core.common.designsystem.components.text.TitleAndDescription
import com.thesoftmax.aiclicker.core.common.designsystem.preview.ComponentPreviews
import com.thesoftmax.aiclicker.core.common.designsystem.theme.AiClickerTheme


@Composable
fun SwitchField(
    title: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit,
    modifier: Modifier = Modifier,
    description: FieldDescription? = null,
    enabled: Boolean = true,
    titleIcon: Painter? = null,
) {
    FieldRow(
        modifier = modifier.toggleable(
            value = checked,
            enabled = enabled,
            role = Role.Switch,
            onValueChange = onCheckedChange,
        ),
        enabled = enabled,
        // The row handles the toggle, and its alpha already renders the disabled state.
        trailing = { Switch(checked = checked, onCheckedChange = null) },
    ) {
        TitleAndDescription(title = title, description = description, titleIcon = titleIcon)
    }
}

@ComponentPreviews
@Composable
private fun SwitchFieldPreview() {
    AiClickerTheme(dynamicColor = false) {
        Surface {
            Column(modifier = Modifier.padding(AiClickerTheme.spacing.l)) {
                var checked by remember { mutableStateOf(true) }
                SwitchField(
                    title = "Switch field",
                    checked = checked,
                    onCheckedChange = { checked = it },
                    description = FieldDescription.Single("Simple description"),
                )

                HorizontalFieldDivider()

                var isLongDescription by remember { mutableStateOf(true) }
                SwitchField(
                    title = "Switch field, stable description",
                    checked = isLongDescription,
                    onCheckedChange = { isLongDescription = it },
                    description = FieldDescription.Stable(
                        texts = listOf(
                            "Short description",
                            "A much longer description, wrapping on several lines without moving the fields below.",
                        ),
                        selectedIndex = if (isLongDescription) 1 else 0,
                    ),
                )

                HorizontalFieldDivider()

                SwitchField(
                    title = "Disabled switch field",
                    checked = false,
                    onCheckedChange = {},
                    enabled = false,
                )
            }
        }
    }
}
