package com.thesoftmax.aiclicker.core.base.extensions

import android.app.PendingIntent
import android.content.Intent
import android.os.Build
import android.service.quicksettings.TileService

fun TileService.startActivityAndCollapseCompat(intent: Intent) {
    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.UPSIDE_DOWN_CAKE) {
        startActivityAndCollapse(
            PendingIntent.getActivity(
                this,
                0,
                intent,
                // Several tiles use intents only differing by their extras: update the extras of the existing one.
                PendingIntent.FLAG_IMMUTABLE or PendingIntent.FLAG_UPDATE_CURRENT,
            )
        )
    } else {
        @Suppress("StartActivityAndCollapseDeprecated", "DEPRECATION")
        startActivityAndCollapse(intent)
    }
}