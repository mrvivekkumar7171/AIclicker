package com.thesoftmax.aiclicker.core.common.tutorial.internal.data

import android.content.Context
import androidx.core.content.edit
import androidx.datastore.core.DataMigration
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey

import com.thesoftmax.aiclicker.core.base.PreferencesDataStore
import com.thesoftmax.aiclicker.core.base.di.Dispatcher
import com.thesoftmax.aiclicker.core.base.di.HiltCoroutineDispatchers.IO
import com.thesoftmax.aiclicker.core.common.tutorial.domain.model.Tip

import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton


@Singleton
internal class TipsStateDataSource(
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
            migrations = listOf(LegacyPreferencesMigration(context)),
        )
    )

    companion object {
        private const val PREFERENCES_FILE_NAME = "TutorialPreferences"

        internal const val PREFERENCES_KEY_SUFFIX_DONT_SHOW_AGAIN = "_dont_show_again"
        internal fun Tip.getDontShowAgainKey(): Preferences.Key<Boolean> =
            booleanPreferencesKey(name + PREFERENCES_KEY_SUFFIX_DONT_SHOW_AGAIN)
    }

    fun getTipsDontShowAgainValue(tips: Tip): Flow<Boolean> =
        dataStore.data.map { preferences ->
            preferences[tips.getDontShowAgainKey()] ?: false
        }

    suspend fun setTipsDontShowAgain(tips: Tip) {
        dataStore.edit { preferences ->
            preferences[tips.getDontShowAgainKey()] = true
        }
    }

    /** Migration from pre 4.0.0 preferences. */
    private class LegacyPreferencesMigration(context: Context) : DataMigration<Preferences> {

        private companion object {
            const val LEGACY_PREFERENCES_FILE_NAME = "TutorialPreferences"
            const val LEGACY_KEY_STOP_VOL_DOWN = "Tutorial_Stop_Volume_Down_dont_show_again"
        }

        private val legacyPrefs by lazy {
            context.getSharedPreferences(LEGACY_PREFERENCES_FILE_NAME, Context.MODE_PRIVATE)
        }

        override suspend fun shouldMigrate(currentData: Preferences): Boolean =
            Tip.STOP_WITH_VOLUME_DOWN.getDontShowAgainKey() !in currentData
                    && legacyPrefs.contains(LEGACY_KEY_STOP_VOL_DOWN)

        override suspend fun migrate(currentData: Preferences): Preferences =
            currentData.toMutablePreferences().apply {
                this[Tip.STOP_WITH_VOLUME_DOWN.getDontShowAgainKey()] =
                    legacyPrefs.getBoolean(LEGACY_KEY_STOP_VOL_DOWN, true)
            }

        override suspend fun cleanUp() {
            legacyPrefs.edit { remove(LEGACY_KEY_STOP_VOL_DOWN) }
        }
    }
}
