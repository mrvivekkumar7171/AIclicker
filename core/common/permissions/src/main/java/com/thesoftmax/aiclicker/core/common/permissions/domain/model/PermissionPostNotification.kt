package com.thesoftmax.aiclicker.core.common.permissions.domain.model

import android.Manifest
import android.annotation.SuppressLint
import android.app.NotificationManager
import android.content.Context
import android.content.Intent
import android.os.Build
import com.thesoftmax.aiclicker.core.base.data.getNotificationSettingsIntent

@SuppressLint("InlinedApi")
data class PermissionPostNotification(
    private val optional: Boolean = false,
) : Permission.Dangerous(optional), Permission.ForApiRange {

    override val fromApiLvl: Int
        get() = Build.VERSION_CODES.TIRAMISU

    override val permissionString: String
        get() = Manifest.permission.POST_NOTIFICATIONS

    override fun getFallbackSettingsIntent(context: Context): Intent? =
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) getNotificationSettingsIntent()
        else null

    override fun isGranted(context: Context): Boolean =
        context.getSystemService(NotificationManager::class.java).areNotificationsEnabled()
}