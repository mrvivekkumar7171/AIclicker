package com.thesoftmax.aiclicker.core.common.designsystem.components.buttons

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

import com.thesoftmax.aiclicker.core.common.designsystem.preview.ComponentPreviews
import com.thesoftmax.aiclicker.core.common.designsystem.theme.AiClickerTheme


/**
 * Filled button displaying a progress indicator while [loading].
 * A loading button can't be clicked, but keeps its enabled colors.
 */
@Composable
fun LoadableButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    loading: Boolean = false,
) {
    val colors = ButtonDefaults.buttonColors()

    Button(
        onClick = onClick,
        modifier = modifier,
        enabled = enabled && !loading,
        colors = if (loading) colors.withEnabledColorsWhenDisabled() else colors,
    ) {
        LoadableButtonContent(text = text, loading = loading)
    }
}

/** Outlined version of [LoadableButton]. */
@Composable
fun OutlinedLoadableButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    loading: Boolean = false,
) {
    val colors = ButtonDefaults.outlinedButtonColors()

    OutlinedButton(
        onClick = onClick,
        modifier = modifier,
        enabled = enabled && !loading,
        colors = if (loading) colors.withEnabledColorsWhenDisabled() else colors,
        border = ButtonDefaults.outlinedButtonBorder(enabled = enabled || loading),
    ) {
        LoadableButtonContent(text = text, loading = loading)
    }
}

@Composable
private fun LoadableButtonContent(text: String, loading: Boolean) {
    if (loading) {
        CircularProgressIndicator(
            modifier = Modifier.size(ButtonDefaults.IconSize),
            color = LocalContentColor.current,
            strokeWidth = PROGRESS_STROKE_WIDTH,
        )
        if (text.isNotEmpty()) Spacer(Modifier.width(ButtonDefaults.IconSpacing))
    }

    if (text.isNotEmpty()) Text(text = text)
}

private fun ButtonColors.withEnabledColorsWhenDisabled(): ButtonColors =
    copy(disabledContainerColor = containerColor, disabledContentColor = contentColor)

private val PROGRESS_STROKE_WIDTH = 2.dp

@ComponentPreviews
@Composable
private fun LoadableButtonPreview() {
    AiClickerTheme(dynamicColor = false) {
        Surface {
            Column(
                modifier = Modifier.padding(AiClickerTheme.spacing.l),
                verticalArrangement = Arrangement.spacedBy(AiClickerTheme.spacing.s),
            ) {
                LoadableButton(text = "Enabled", onClick = {}, modifier = Modifier.fillMaxWidth())
                LoadableButton(text = "Loading", onClick = {}, modifier = Modifier.fillMaxWidth(), loading = true)
                LoadableButton(text = "", onClick = {}, modifier = Modifier.fillMaxWidth(), loading = true)
                LoadableButton(text = "Disabled", onClick = {}, modifier = Modifier.fillMaxWidth(), enabled = false)

                OutlinedLoadableButton(text = "Enabled", onClick = {}, modifier = Modifier.fillMaxWidth())
                OutlinedLoadableButton(text = "Loading", onClick = {}, modifier = Modifier.fillMaxWidth(), loading = true)
                OutlinedLoadableButton(text = "Disabled", onClick = {}, modifier = Modifier.fillMaxWidth(), enabled = false)
            }
        }
    }
}
