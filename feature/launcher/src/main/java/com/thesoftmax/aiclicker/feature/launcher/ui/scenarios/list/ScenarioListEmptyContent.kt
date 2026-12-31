package com.thesoftmax.aiclicker.feature.launcher.ui.scenarios.list

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign

import com.airbnb.lottie.compose.LottieAnimation
import com.airbnb.lottie.compose.LottieCompositionSpec
import com.airbnb.lottie.compose.LottieConstants
import com.airbnb.lottie.compose.rememberLottieComposition

import com.thesoftmax.aiclicker.feature.launcher.R
import com.thesoftmax.aiclicker.core.common.designsystem.preview.ScreenPreviews
import com.thesoftmax.aiclicker.core.common.designsystem.theme.AiClickerTheme
import com.thesoftmax.aiclicker.core.common.designsystem.theme.LocalShowDescriptions

/**
 * Displayed instead of the scenario list when there is no scenario, inviting the user to create one.
 * The animation is next to the text in landscape, above it in portrait.
 */
@Composable
internal fun ScenarioListEmptyContent(
    onCreateClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    BoxWithConstraints(modifier = modifier.fillMaxSize()) {
        val isLandscape = maxWidth > maxHeight

        Column(modifier = Modifier.fillMaxSize()) {
            if (isLandscape) {
                Row(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    EmptyAnimation()
                    EmptyText(modifier = Modifier.weight(1f).padding(end = AiClickerTheme.spacing.xxl))
                }
            } else {
                Column(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxWidth(),
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally,
                ) {
                    // Weighted so the text is measured first and the animation shrinks into the remaining space.
                    EmptyAnimation(modifier = Modifier.weight(1f, fill = false))
                    EmptyText(modifier = Modifier.padding(horizontal = AiClickerTheme.spacing.l))
                }
            }

            Button(
                onClick = onCreateClick,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = AiClickerTheme.spacing.xl, vertical = AiClickerTheme.spacing.l),
            ) {
                Text(stringResource(R.string.button_text_create_scenario))
            }
        }
    }
}

@Composable
private fun EmptyAnimation(modifier: Modifier = Modifier) {
    val composition by rememberLottieComposition(LottieCompositionSpec.RawRes(R.raw.lottie_empty))
    LottieAnimation(composition = composition, modifier = modifier, iterations = LottieConstants.IterateForever)
}

@Composable
private fun EmptyText(modifier: Modifier = Modifier) {
    if (LocalShowDescriptions.current) {
        Text(
            text = stringResource(R.string.message_empty_scenario_list),
            modifier = modifier,
            style = AiClickerTheme.typography.emptyTitle,
            color = MaterialTheme.colorScheme.onSurface,
            textAlign = TextAlign.Center,
        )
    }
}

@ScreenPreviews
@Composable
private fun ScenarioListEmptyContentPreview() {
    AiClickerTheme(dynamicColor = false) {
        Surface {
            ScenarioListEmptyContent(onCreateClick = {})
        }
    }
}
