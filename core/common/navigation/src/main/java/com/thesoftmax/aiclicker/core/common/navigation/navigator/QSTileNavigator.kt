package com.thesoftmax.aiclicker.core.common.navigation.navigator

import android.content.Context
import android.content.Intent

interface QSTileNavigator {

    /** The intent starting the scenario bound to the Quick Settings tile [slot]. */
    fun getLauncherIntent(context: Context, slot: Int): Intent
}
