package com.thesoftmax.aiclicker.core.common.review.engine.session

import android.util.Log

import com.thesoftmax.aiclicker.core.base.di.Dispatcher
import com.thesoftmax.aiclicker.core.base.di.HiltCoroutineDispatchers.IO
import com.thesoftmax.aiclicker.core.common.review.data.ReviewDataSource

import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.launch

import javax.inject.Inject
import javax.inject.Singleton
import kotlin.time.Duration.Companion.minutes


@Singleton
internal class UserSessionsRecorder @Inject constructor(
    @Dispatcher(IO) ioDispatcher: CoroutineDispatcher,
    private val reviewDataSource: ReviewDataSource,
) {

    private val coroutineScope: CoroutineScope = CoroutineScope(ioDispatcher + SupervisorJob())
    private var ongoingUserSessionStartTs: Long? = null


    fun startSession() {
        if (ongoingUserSessionStartTs != null) {
            Log.w(TAG, "Previous user session was not finished!")
        }

        Log.d(TAG, "User session start")
        ongoingUserSessionStartTs = System.currentTimeMillis()
    }

    fun stopSession() {
        val sessionStartTs = ongoingUserSessionStartTs ?: let {
            Log.w(TAG, "Can't finish user session, no session was started")
            return
        }
        ongoingUserSessionStartTs = null

        val sessionDurationMs = System.currentTimeMillis() - sessionStartTs
        if (sessionDurationMs < MINIMUM_SESSION_DURATION_MS) {
            Log.d(TAG, "User session is too short, skip it")
            return
        }

        Log.d(TAG, "Registering user session")
        coroutineScope.launch {
            reviewDataSource.addUserSession(
                UserSession(sessionStartTs, sessionDurationMs),
            )
        }
    }
}

private val MINIMUM_SESSION_DURATION_MS = 1.minutes.inWholeMilliseconds
private const val TAG = "UserSessionsRecorder"
