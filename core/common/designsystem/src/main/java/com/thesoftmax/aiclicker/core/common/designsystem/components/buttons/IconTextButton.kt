package com.thesoftmax.aiclicker.core.common.designsystem.components.buttons

import androidx.annotation.DrawableRes
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow

import com.thesoftmax.aiclicker.core.common.designsystem.R
import com.thesoftmax.aiclicker.core.common.designsystem.preview.ComponentPreviews
import com.thesoftmax.aiclicker.core.common.designsystem.theme.AiClickerTheme


/** Emphasis of an [IconTextButton], from the lowest ([Outlined]) to the highest ([Filled]). */
enum class IconTextButtonStyle { Outlined, FilledTonal, Filled }

/** Button displaying an icon before a [text] of at most [maxLines]. */
@Composable
fun IconTextButton(
    @DrawableRes icon: Int,
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    style: IconTextButtonStyle = IconTextButtonStyle.Filled,
    enabled: Boolean = true,
    maxLines: Int = 1,
) {
    val content: @Composable RowScope.() -> Unit = {
        Icon(
            painter = painterResource(icon),
            contentDescription = null,
            modifier = Modifier.size(ButtonDefaults.IconSize),
        )
        Spacer(modifier = Modifier.width(ButtonDefaults.IconSpacing))
        Text(text = text, textAlign = TextAlign.Center, maxLines = maxLines, overflow = TextOverflow.Ellipsis)
    }
    val contentPadding = ButtonDefaults.ButtonWithIconContentPadding

    when (style) {
        IconTextButtonStyle.Outlined -> OutlinedButton(
            onClick = onClick,
            modifier = modifier,
            enabled = enabled,
            contentPadding = contentPadding,
            content = content,
        )
        IconTextButtonStyle.FilledTonal -> FilledTonalButton(
            onClick = onClick,
            modifier = modifier,
            enabled = enabled,
            contentPadding = contentPadding,
            content = content,
        )
        IconTextButtonStyle.Filled -> Button(
            onClick = onClick,
            modifier = modifier,
            enabled = enabled,
            contentPadding = contentPadding,
            content = content,
        )
    }
}

@ComponentPreviews
@Composable
private fun IconTextButtonPreview() {
    AiClickerTheme(dynamicColor = false) {
        Surface {
            Column(
                modifier = Modifier.padding(AiClickerTheme.spacing.l),
                verticalArrangement = Arrangement.spacedBy(AiClickerTheme.spacing.s),
            ) {
                IconTextButtonStyle.entries.forEach { style ->
                    IconTextButton(icon = R.drawable.ds_ic_add, text = style.name, onClick = {}, style = style)
                }
                IconTextButton(icon = R.drawable.ds_ic_add, text = "Disabled", onClick = {}, enabled = false)
                IconTextButton(
                    icon = R.drawable.ds_ic_add,
                    text = "A long text wrapping on two lines",
                    onClick = {},
                    modifier = Modifier.width(160.dp),
                    maxLines = 2,
                )
            }
        }
    }
}
