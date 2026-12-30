package com.thesoftmax.aiclicker.feature.qstile.navigation

import android.content.Context
import android.content.Intent

import com.thesoftmax.aiclicker.core.common.navigation.navigator.QSTileNavigator
import com.thesoftmax.aiclicker.feature.qstile.ui.QSTileLauncherActivity

import javax.inject.Inject

internal class QSTileNavigatorImpl @Inject constructor() : QSTileNavigator {

    override fun getLauncherIntent(context: Context, slot: Int): Intent =
        QSTileLauncherActivity.getStartIntent(context, slot)
}
