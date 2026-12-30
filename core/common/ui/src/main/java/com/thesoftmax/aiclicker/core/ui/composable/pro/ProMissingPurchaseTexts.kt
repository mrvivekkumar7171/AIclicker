package com.thesoftmax.aiclicker.core.ui.composable.pro

import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource

import com.thesoftmax.aiclicker.core.ui.R

/** The likely reason why Google Play doesn't report a purchase the user owns. */
@Composable
fun proMissingPurchaseCauseText(isInstalledFromPlay: Boolean): String =
    stringResource(
        if (isInstalledFromPlay) R.string.field_pro_cause_installer_account else R.string.field_pro_cause_not_from_play
    )
