package com.thesoftmax.aiclicker.core.common.designsystem.components.badges

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

import com.thesoftmax.aiclicker.core.common.designsystem.preview.ComponentPreviews
import com.thesoftmax.aiclicker.core.common.designsystem.theme.AiClickerTheme


@Composable
fun ErrorBadge(modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .size(AiClickerTheme.dimensions.errorBadgeSize)
            .background(MaterialTheme.colorScheme.error, CircleShape),
    )
}

@ComponentPreviews
@Composable
private fun ErrorBadgePreview() {
    AiClickerTheme(dynamicColor = false) {
        Surface {
            ErrorBadge(modifier = Modifier.padding(AiClickerTheme.spacing.l))
        }
    }
}
