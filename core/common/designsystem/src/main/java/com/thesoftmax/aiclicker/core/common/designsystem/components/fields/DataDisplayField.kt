package com.thesoftmax.aiclicker.core.common.designsystem.components.fields

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource

import com.thesoftmax.aiclicker.core.common.designsystem.R
import com.thesoftmax.aiclicker.core.common.designsystem.components.dividers.HorizontalFieldDivider
import com.thesoftmax.aiclicker.core.common.designsystem.components.text.FieldDescription
import com.thesoftmax.aiclicker.core.common.designsystem.components.text.TitleAndDescription
import com.thesoftmax.aiclicker.core.common.designsystem.preview.ComponentPreviews
import com.thesoftmax.aiclicker.core.common.designsystem.theme.AiClickerTheme


/** Read only field displaying a value. */
@Composable
fun DataDisplayField(
    title: String,
    modifier: Modifier = Modifier,
    description: FieldDescription? = null,
    icon: (@Composable () -> Unit)? = null,
) {
    FieldRow(modifier = modifier, leading = icon) {
        TitleAndDescription(title = title, description = description, alwaysShowDescription = true)
    }
}

@ComponentPreviews
@Composable
private fun DataDisplayFieldPreview() {
    AiClickerTheme(dynamicColor = false) {
        Surface {
            Column(modifier = Modifier.padding(AiClickerTheme.spacing.l)) {
                DataDisplayField(
                    title = "Data display field",
                    description = FieldDescription.Single("Displayed value"),
                )
                HorizontalFieldDivider()
                DataDisplayField(
                    title = "Data display field with icon",
                    description = FieldDescription.Single("Displayed value"),
                    icon = { Icon(painterResource(R.drawable.ds_ic_finger), contentDescription = null) },
                )
            }
        }
    }
}
