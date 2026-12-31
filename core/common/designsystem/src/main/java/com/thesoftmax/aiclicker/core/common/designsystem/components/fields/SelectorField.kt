package com.thesoftmax.aiclicker.core.common.designsystem.components.fields

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.Role

import com.thesoftmax.aiclicker.core.common.designsystem.R
import com.thesoftmax.aiclicker.core.common.designsystem.components.dividers.HorizontalFieldDivider
import com.thesoftmax.aiclicker.core.common.designsystem.components.text.FieldDescription
import com.thesoftmax.aiclicker.core.common.designsystem.components.text.TitleAndDescription
import com.thesoftmax.aiclicker.core.common.designsystem.preview.ComponentPreviews
import com.thesoftmax.aiclicker.core.common.designsystem.theme.AiClickerTheme


@Composable
fun SelectorField(
    title: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    description: FieldDescription? = null,
    isError: Boolean = false,
    enabled: Boolean = true,
    alwaysShowDescription: Boolean = false,
    icon: (@Composable () -> Unit)? = null,
) {
    FieldRow(
        modifier = modifier.clickable(enabled = enabled, role = Role.Button, onClick = onClick),
        enabled = enabled,
        leading = icon,
        trailing = { Chevron() },
    ) {
        TitleAndDescription(
            title = title,
            description = description,
            isError = isError,
            alwaysShowDescription = alwaysShowDescription,
        )
    }
}

/** Indicates that clicking on the element navigates to another screen. */
@Composable
fun Chevron() {
    Icon(
        painter = painterResource(R.drawable.ds_ic_chevron_right),
        contentDescription = null,
        tint = MaterialTheme.colorScheme.onSurfaceVariant,
    )
}

@ComponentPreviews
@Composable
private fun SelectorFieldPreview() {
    AiClickerTheme(dynamicColor = false) {
        Surface {
            Column(modifier = Modifier.padding(AiClickerTheme.spacing.l)) {
                SelectorField(
                    title = "Selector field",
                    onClick = {},
                    description = FieldDescription.Single("Selected value"),
                )
                HorizontalFieldDivider()
                SelectorField(
                    title = "Selector field with icon",
                    onClick = {},
                    description = FieldDescription.Single("Selected value"),
                    icon = { Icon(painterResource(R.drawable.ds_ic_chevron_right), contentDescription = null) },
                )
                HorizontalFieldDivider()
                SelectorField(
                    title = "Selector field in error",
                    onClick = {},
                    description = FieldDescription.Single("Nothing selected"),
                    isError = true,
                )
                HorizontalFieldDivider()
                SelectorField(
                    title = "Disabled selector field",
                    onClick = {},
                    enabled = false,
                )
            }
        }
    }
}
