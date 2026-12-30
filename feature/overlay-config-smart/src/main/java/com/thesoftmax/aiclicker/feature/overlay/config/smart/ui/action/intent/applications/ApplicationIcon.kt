package com.thesoftmax.aiclicker.feature.overlay.config.smart.ui.action.intent.applications

import android.graphics.drawable.Drawable

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.platform.LocalContext
import androidx.core.content.ContextCompat
import androidx.core.graphics.drawable.toBitmap

import com.thesoftmax.aiclicker.core.common.designsystem.preview.ComponentPreviews
import com.thesoftmax.aiclicker.core.common.designsystem.theme.AiClickerTheme
import com.thesoftmax.aiclicker.feature.overlay.config.smart.R

/** The launcher icon of an application. */
@Composable
internal fun ApplicationIcon(icon: Drawable, modifier: Modifier = Modifier) {
    val bitmap = remember(icon) { icon.toBitmap().asImageBitmap() }
    Image(
        bitmap = bitmap,
        contentDescription = null,
        modifier = modifier.size(AiClickerTheme.dimensions.dialogChoiceIconSize),
    )
}

@ComponentPreviews
@Composable
private fun ApplicationIconPreview() {
    AiClickerTheme(dynamicColor = false) {
        Surface {
            ApplicationIcon(icon = checkNotNull(ContextCompat.getDrawable(LocalContext.current, R.drawable.ds_ic_settings)))
        }
    }
}
