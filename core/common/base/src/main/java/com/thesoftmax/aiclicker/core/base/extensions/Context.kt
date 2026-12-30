package com.thesoftmax.aiclicker.core.base.extensions

import android.content.ActivityNotFoundException
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.util.Log

import androidx.core.net.toUri

import com.thesoftmax.aiclicker.core.base.data.getOpenWebBrowserIntent
import com.thesoftmax.aiclicker.core.base.data.getOpenWebBrowserPickerIntent

fun Context.safeStartWebBrowserActivity(url: String): Boolean =
    safeStartWebBrowserActivity(url.toUri())

fun Context.safeStartWebBrowserActivity(uri: Uri): Boolean {
    if (safeStartActivity(getOpenWebBrowserIntent(uri))) return true
    return safeStartActivity(getOpenWebBrowserPickerIntent(uri))
}

fun Context.safeStartActivity(intent: Intent): Boolean =
    try {
        startActivity(intent)
        true
    } catch (ex: ActivityNotFoundException) {
        Log.e(TAG, "No activity found to handle startActivity with $intent.")
        false
    } catch (secEx: SecurityException) {
        Log.e(TAG, "Not allowed to startActivity with $intent.")
        false
    } catch (ex: Exception) {
        Log.e(TAG, "Error while startActivity with $intent")
        false
    }

private const val TAG = "ContextExt"