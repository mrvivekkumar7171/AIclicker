package com.thesoftmax.aiclicker.core.common.permissions.domain.model

import android.content.ActivityNotFoundException
import android.content.Context
import android.content.Intent
import android.provider.Settings

import androidx.activity.result.ActivityResultLauncher
import androidx.core.net.toUri
import android.util.Log

data class PermissionOverlay(
    private val optional: Boolean = false,
) : Permission.Special(optional) {

    override fun isGranted(context: Context): Boolean =
        Settings.canDrawOverlays(context)

    override fun onStartRequestFlow(context: Context, launcher: ActivityResultLauncher<String>): Boolean {
        val intent = Intent(
            Settings.ACTION_MANAGE_OVERLAY_PERMISSION,
            "package:${context.packageName}".toUri()
        )
        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_NO_HISTORY)

        return try {
            context.startActivity(intent)
            true
        } catch (_: ActivityNotFoundException) {
            Log.e(TAG, "Can't find device overlay settings menu.")
            false
        }
    }
}