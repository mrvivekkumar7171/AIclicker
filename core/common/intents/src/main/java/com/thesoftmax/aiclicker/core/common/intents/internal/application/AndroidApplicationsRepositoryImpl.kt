package com.thesoftmax.aiclicker.core.common.intents.internal.application

import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.content.pm.ResolveInfo
import android.os.Build

import com.thesoftmax.aiclicker.core.common.intents.application.AndroidApplicationInfo
import com.thesoftmax.aiclicker.core.common.intents.application.AndroidApplicationsRepository

import dagger.hilt.android.qualifiers.ApplicationContext

import javax.inject.Inject

internal class AndroidApplicationsRepositoryImpl @Inject constructor(
    @param:ApplicationContext private val context: Context,
) : AndroidApplicationsRepository {

    private val packageManager: PackageManager
        get() = context.packageManager

    override fun getApplicationLabel(intent: Intent): String? =
        packageManager.resolveActivityCompat(intent, 0)?.loadLabel(packageManager)?.toString()

    override fun getApplicationInfo(intent: Intent): AndroidApplicationInfo? =
        packageManager.resolveActivityCompat(intent, 0)?.toAndroidApplicationInfo(packageManager)

    override fun getLauncherApplicationsInfo(): List<AndroidApplicationInfo> =
        packageManager.queryIntentActivitiesCompat(
            Intent(Intent.ACTION_MAIN).addCategory(Intent.CATEGORY_LAUNCHER),
            0,
        ).mapNotNull { it.toAndroidApplicationInfo(packageManager) }
}

private fun ResolveInfo.toAndroidApplicationInfo(packageManager: PackageManager): AndroidApplicationInfo? =
    activityInfo?.let { info ->
        AndroidApplicationInfo(
            ComponentName(info.packageName, info.name),
            info.loadLabel(packageManager).toString(),
            info.loadIcon(packageManager)
        )
    }

private fun PackageManager.resolveActivityCompat(intent: Intent, flags: Int): ResolveInfo? =
    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
        resolveActivity(intent, PackageManager.ResolveInfoFlags.of(flags.toLong()))
    } else {
        resolveActivity(intent, flags)
    }

private fun PackageManager.queryIntentActivitiesCompat(intent: Intent, flags: Int): MutableList<ResolveInfo> =
    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
        queryIntentActivities(intent, PackageManager.ResolveInfoFlags.of(flags.toLong()))
    } else {
        queryIntentActivities(intent, flags)
    }
