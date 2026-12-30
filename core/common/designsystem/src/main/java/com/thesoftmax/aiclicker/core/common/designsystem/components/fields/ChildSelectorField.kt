package com.thesoftmax.aiclicker.core.common.designsystem.components.fields

import androidx.annotation.DrawableRes
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.Role

import com.thesoftmax.aiclicker.core.common.designsystem.R
import com.thesoftmax.aiclicker.core.common.designsystem.components.dividers.HorizontalFieldDivider
import com.thesoftmax.aiclicker.core.common.designsystem.components.text.FieldDescription
import com.thesoftmax.aiclicker.core.common.designsystem.components.text.TitleAndDescription
import com.thesoftmax.aiclicker.core.common.designsystem.preview.ComponentPreviews
import com.thesoftmax.aiclicker.core.common.designsystem.theme.AiClickerTheme


/** Summary of one kind of children of a [ChildSelectorField], such as the number of actions of an event. */
@Immutable
data class FieldChild(
    @param:DrawableRes val icon: Int,
    val text: String,
)

/**
 * Field opening the edition of a list of children.
 *
 * @param children summary of the children, displayed below the title.
 * @param emptyDescription description displayed instead of the children when [children] is empty.
 */
@Composable
fun ChildSelectorField(
    title: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    children: List<FieldChild> = emptyList(),
    emptyDescription: String? = null,
    enabled: Boolean = true,
) {
    FieldRow(
        modifier = modifier.clickable(enabled = enabled, role = Role.Button, onClick = onClick),
        enabled = enabled,
        trailing = { Chevron() },
    ) {
        Column {
            TitleAndDescription(
                title = title,
                description =
                    if (children.isEmpty() && emptyDescription != null) FieldDescription.Single(emptyDescription)
                    else null,
            )

            if (children.isNotEmpty()) FieldChildren(children)
        }
    }
}

@Composable
private fun FieldChildren(children: List<FieldChild>) {
    Row(
        modifier = Modifier.padding(vertical = AiClickerTheme.spacing.xxs),
        horizontalArrangement = Arrangement.spacedBy(AiClickerTheme.spacing.xl),
    ) {
        children.forEach { child ->
            Row(
                horizontalArrangement = Arrangement.spacedBy(AiClickerTheme.spacing.xs),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Icon(
                    painter = painterResource(child.icon),
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.onSurfaceVariant,
                )
                Text(
                    text = child.text,
                    style = AiClickerTheme.typography.fieldDescription,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
        }
    }
}

@ComponentPreviews
@Composable
private fun ChildSelectorFieldPreview() {
    AiClickerTheme(dynamicColor = false) {
        Surface {
            Column(modifier = Modifier.padding(AiClickerTheme.spacing.l)) {
                ChildSelectorField(
                    title = "Child selector field",
                    onClick = {},
                    children = listOf(
                        FieldChild(icon = R.drawable.ds_ic_finger, text = "3"),
                        FieldChild(icon = R.drawable.ds_ic_add, text = "1"),
                    ),
                )
                HorizontalFieldDivider()
                ChildSelectorField(
                    title = "Child selector field, no children",
                    onClick = {},
                    emptyDescription = "No children yet",
                )
                HorizontalFieldDivider()
                ChildSelectorField(
                    title = "Disabled child selector field",
                    onClick = {},
                    children = listOf(FieldChild(icon = R.drawable.ds_ic_finger, text = "2")),
                    enabled = false,
                )
            }
        }
    }
}
