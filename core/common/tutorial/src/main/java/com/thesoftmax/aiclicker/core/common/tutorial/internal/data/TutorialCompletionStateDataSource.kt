package com.thesoftmax.aiclicker.core.common.tutorial.internal.data

import android.content.Context
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey

import com.thesoftmax.aiclicker.core.base.PreferencesDataStore
import com.thesoftmax.aiclicker.core.base.di.Dispatcher
import com.thesoftmax.aiclicker.core.base.di.HiltCoroutineDispatchers.IO
import com.thesoftmax.aiclicker.core.common.tutorial.domain.model.tutorial.Tutorial

import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton


@Singleton
internal class TutorialCompletionStateDataSource(
    private val dataStore: PreferencesDataStore,
) {

    @Inject constructor(
        @ApplicationContext context: Context,
        @Dispatcher(IO) ioDispatcher: CoroutineDispatcher,
    ) : this(
        PreferencesDataStore(
            context = context,
            dispatcher = ioDispatcher,
            fileName = PREFERENCES_FILE_NAME,
        )
    )

    companion object {
        private const val PREFERENCES_FILE_NAME = "TutorialCompletionPreferences"

        internal const val PREFERENCES_KEY_SUFFIX_TUTORIAL_COMPLETED = "_tutorial_completed"

        internal fun Tutorial.getCompletionKey(): Preferences.Key<Boolean> =
            booleanPreferencesKey(info.id + PREFERENCES_KEY_SUFFIX_TUTORIAL_COMPLETED)
        internal fun Preferences.Key<*>.toTutorialId(): String? =
            if (name.endsWith(PREFERENCES_KEY_SUFFIX_TUTORIAL_COMPLETED))
                name.replace(PREFERENCES_KEY_SUFFIX_TUTORIAL_COMPLETED, "")
            else null
    }

    fun getTutorialsCompletionState(): Flow<Map<String, Boolean>> =
        dataStore.data.map { preferences ->
            buildMap {
                preferences.asMap().keys.forEach { preferenceKey ->
                    preferenceKey.toTutorialId()?.let { tutorialId ->
                        put(tutorialId, (preferences[preferenceKey] == true))
                    }
                }
            }
        }

    suspend fun setTutorialCompleted(tutorial: Tutorial) {
        dataStore.edit { preferences ->
            preferences[tutorial.getCompletionKey()] = true
        }
    }
}
