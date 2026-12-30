package com.thesoftmax.aiclicker.localservice.projection

import android.content.Context
import android.content.Intent
import android.util.Log

import androidx.annotation.MainThread

import kotlinx.coroutines.CompletableDeferred

import javax.inject.Inject
import javax.inject.Singleton

/** The result of an accepted MediaProjection consent, to be given to the screen recorder. */
data class MediaProjectionConsent(val resultCode: Int, val data: Intent)

/** Asks the user for the MediaProjection consent from the service, through [MediaProjectionConsentActivity]. */
@Singleton
class MediaProjectionConsentRequester @Inject constructor() {

    private var pendingRequest: CompletableDeferred<MediaProjectionConsent?>? = null

    /** @return the consent, or null if the user refused it or the device can't provide it. */
    @MainThread
    suspend fun request(context: Context): MediaProjectionConsent? {
        pendingRequest?.complete(null)

        val request = CompletableDeferred<MediaProjectionConsent?>()
        pendingRequest = request

        Log.i(TAG, "Requesting MediaProjection consent")
        context.startActivity(MediaProjectionConsentActivity.getStartIntent(context))

        return try {
            request.await()
        } finally {
            if (pendingRequest === request) pendingRequest = null
        }
    }

    /** Ignored if there is no pending request: the requester was cancelled meanwhile. */
    @MainThread
    internal fun onConsentResult(consent: MediaProjectionConsent?) {
        Log.i(TAG, "MediaProjection consent result: granted=${consent != null}")
        pendingRequest?.complete(consent)
        pendingRequest = null
    }
}

private const val TAG = "MediaProjectionConsentRequester"
