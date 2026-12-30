package com.thesoftmax.aiclicker.core.common.review.data

import android.content.Context

import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.longPreferencesKey
import androidx.datastore.preferences.core.stringSetPreferencesKey
import com.thesoftmax.aiclicker.core.base.PreferencesDataStore

import com.thesoftmax.aiclicker.core.base.di.Dispatcher
import com.thesoftmax.aiclicker.core.base.di.HiltCoroutineDispatchers.IO
import com.thesoftmax.aiclicker.core.base.extensions.trim
import com.thesoftmax.aiclicker.core.common.review.engine.session.UserSession
import com.thesoftmax.aiclicker.core.common.review.engine.session.toPreferences
import com.thesoftmax.aiclicker.core.common.review.engine.session.toUserSessions

import dagger.hilt.android.qualifiers.ApplicationContext

import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton


@Singleton
internal class ReviewDataSource @Inject constructor(
    @ApplicationContext context: Context,
    @Dispatcher(IO) ioDispatcher: CoroutineDispatcher,
) {

    internal companion object {
        private const val MAX_SESSION_CACHE = 20
        private const val PREFERENCES_FILE_NAME = "review"

        val KEY_LAST_REVIEW_REQUEST_TIMESTAMP: Preferences.Key<Long> =
            longPreferencesKey("lastReviewRequestTimestamp")
        val KEY_LAST_USER_SESSION: Preferences.Key<Set<String>> =
            stringSetPreferencesKey("lastUserSessions")
    }

    private val dataStore: PreferencesDataStore =
        PreferencesDataStore(context, ioDispatcher, PREFERENCES_FILE_NAME)


    internal fun lastReviewRequestTimestamp(): Flow<Long?> =
        dataStore.data.map { preferences -> preferences[KEY_LAST_REVIEW_REQUEST_TIMESTAMP] }

    internal suspend fun setLastReviewRequestTimestamp(ts: Long) =
        dataStore.edit { preferences -> preferences[KEY_LAST_REVIEW_REQUEST_TIMESTAMP] = ts }


    internal fun lastUserSessions(): Flow<List<UserSession>> =
        dataStore.data.map { preferences ->
            preferences[KEY_LAST_USER_SESSION]?.toUserSessions() ?: emptyList()
        }

    internal suspend fun addUserSession(userSession: UserSession) {
        dataStore.edit { preferences ->
            val previousSessions = preferences[KEY_LAST_USER_SESSION]
                ?.toUserSessions()
                ?.sortedByDescending { session -> session.timestamp }

            val newSessions = previousSessions
                ?.trim(MAX_SESSION_CACHE - 1)
                ?.toMutableList()
                ?: mutableListOf()

            newSessions.add(userSession)
            preferences[KEY_LAST_USER_SESSION] = newSessions.toPreferences()
        }
    }
}
