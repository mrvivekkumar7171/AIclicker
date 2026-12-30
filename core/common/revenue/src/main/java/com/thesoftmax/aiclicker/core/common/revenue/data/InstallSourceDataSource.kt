package com.thesoftmax.aiclicker.core.common.revenue.data

import android.content.Context
import android.content.pm.PackageManager
import android.os.Build
import android.util.Log

import dagger.hilt.android.qualifiers.ApplicationContext

import javax.inject.Inject
import javax.inject.Singleton

@Singleton
internal class InstallSourceDataSource @Inject constructor(
    @ApplicationContext private val context: Context,
) {

    /** Package of the app store that installed this app, null if unknown or installed with adb/a file. */
    val installerPackageName: String? by lazy { context.getInstallerPackageName() }

    /** Google Play Billing uses the account of the store that installed the app, if it is Google Play. */
    val isInstalledFromPlay: Boolean
        get() = installerPackageName == PLAY_STORE_PACKAGE_NAME

    private fun Context.getInstallerPackageName(): String? =
        try {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
                packageManager.getInstallSourceInfo(packageName).installingPackageName
            } else {
                @Suppress("DEPRECATION")
                packageManager.getInstallerPackageName(packageName)
            }
        } catch (ex: PackageManager.NameNotFoundException) {
            Log.w(TAG, "Can't get installer package name", ex)
            null
        } catch (ex: IllegalArgumentException) {
            Log.w(TAG, "Can't get installer package name", ex)
            null
        }
}

private const val PLAY_STORE_PACKAGE_NAME = "com.android.vending"
private const val TAG = "InstallSourceDataSource"
