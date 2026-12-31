package com.thesoftmax.aiclicker.core.common.designsystem.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.Typography
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.platform.LocalContext
import com.thesoftmax.aiclicker.core.common.designsystem.theme.colors.DarkColorScheme
import com.thesoftmax.aiclicker.core.common.designsystem.theme.colors.DarkAiClickerColors
import com.thesoftmax.aiclicker.core.common.designsystem.theme.colors.AiClickerColors
import com.thesoftmax.aiclicker.core.common.designsystem.theme.colors.LightColorScheme
import com.thesoftmax.aiclicker.core.common.designsystem.theme.colors.LightAiClickerColors
import com.thesoftmax.aiclicker.core.common.designsystem.theme.colors.LocalAiClickerColors
import com.thesoftmax.aiclicker.core.common.designsystem.theme.dimensions.Dimensions
import com.thesoftmax.aiclicker.core.common.designsystem.theme.dimensions.Spacing
import com.thesoftmax.aiclicker.core.common.designsystem.theme.styles.OverlayStyle
import com.thesoftmax.aiclicker.core.common.designsystem.theme.typography.AiClickerTypography
import com.thesoftmax.aiclicker.core.common.designsystem.theme.typography.LocalAiClickerTypography
import com.thesoftmax.aiclicker.core.common.designsystem.theme.typography.aiClickerTypography

/**
 * Root theme of the Compose UI.
 *
 * Material 3 tokens are read through [MaterialTheme], app specific ones through [AiClickerTheme].
 * Dynamic colors are applied when available, as with DynamicColors.wrapContextIfAvailable for the View UI.
 */
@Composable
fun AiClickerTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = true,
    showDescriptions: Boolean = false,
    content: @Composable () -> Unit,
) {
    val colorScheme = colorScheme(darkTheme, dynamicColor)
    val aiClickerColors = if (darkTheme) DarkAiClickerColors else LightAiClickerColors
    val typography = Typography()

    CompositionLocalProvider(
        LocalAiClickerColors provides aiClickerColors,
        LocalAiClickerTypography provides aiClickerTypography(typography),
        LocalOverlayStyle provides OverlayStyle(),
        LocalSpacing provides Spacing(),
        LocalDimensions provides Dimensions(),
        LocalShowDescriptions provides showDescriptions,
    ) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = typography,
            shapes = Shapes(),
            content = content,
        )
    }
}

object AiClickerTheme {

    val colors: AiClickerColors
        @Composable @ReadOnlyComposable get() = LocalAiClickerColors.current

    val typography: AiClickerTypography
        @Composable @ReadOnlyComposable get() = LocalAiClickerTypography.current

    val overlay: OverlayStyle
        @Composable @ReadOnlyComposable get() = LocalOverlayStyle.current

    val spacing: Spacing
        @Composable @ReadOnlyComposable get() = LocalSpacing.current

    val dimensions: Dimensions
        @Composable @ReadOnlyComposable get() = LocalDimensions.current
}

@Composable
private fun colorScheme(darkTheme: Boolean, dynamicColor: Boolean): ColorScheme =
    when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S ->
            if (darkTheme) dynamicDarkColorScheme(LocalContext.current)
            else dynamicLightColorScheme(LocalContext.current)

        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

val LocalShowDescriptions = staticCompositionLocalOf { false }

private val LocalOverlayStyle = staticCompositionLocalOf { OverlayStyle() }
private val LocalSpacing = staticCompositionLocalOf { Spacing() }
private val LocalDimensions = staticCompositionLocalOf { Dimensions() }
