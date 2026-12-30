package com.thesoftmax.aiclicker.core.settings.engine.data

import android.content.Context
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey

import com.thesoftmax.aiclicker.core.base.PreferencesDataStore
import com.thesoftmax.aiclicker.core.base.di.Dispatcher
import com.thesoftmax.aiclicker.core.base.di.HiltCoroutineDispatchers
import com.thesoftmax.aiclicker.core.base.getEnum
import com.thesoftmax.aiclicker.core.base.setEnum
import com.thesoftmax.aiclicker.core.settings.domain.model.ScenarioSortSettings
import com.thesoftmax.aiclicker.core.settings.domain.model.ScenarioSortType

import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
internal class ScenarioSortSettingsDataSource @Inject constructor(
    @ApplicationContext context: Context,
    @Dispatcher(HiltCoroutineDispatchers.IO) ioDispatcher: CoroutineDispatcher,
) {

    private companion object {
        const val PREFERENCES_FILE_NAME = "scenario_sort"

        val KEY_SORT_TYPE: Preferences.Key<String> =
            stringPreferencesKey("sortType")
        val KEY_SORT_INVERTED: Preferences.Key<Boolean> =
            booleanPreferencesKey("sortOrderInverted")
        val KEY_FILTER_SHOW_SMART: Preferences.Key<Boolean> =
            booleanPreferencesKey("filterShowSmart")
        val KEY_FILTER_SHOW_DUMB: Preferences.Key<Boolean> =
            booleanPreferencesKey("filterShowDumb")
    }

    private val dataStore: PreferencesDataStore =
        PreferencesDataStore(
            context = context,
            dispatcher = ioDispatcher,
            fileName = PREFERENCES_FILE_NAME,
            migrations = emptyList()
        )

    fun getSortConfig(): Flow<ScenarioSortSettings> =
        dataStore.data.map { preferences ->
            ScenarioSortSettings(
                type = preferences.getEnum<ScenarioSortType>(KEY_SORT_TYPE) ?: ScenarioSortType.NAME,
                inverted = preferences[KEY_SORT_INVERTED] ?: false,
                showSmartScenario = preferences[KEY_FILTER_SHOW_SMART] ?: true,
                showDumbScenario = preferences[KEY_FILTER_SHOW_DUMB] ?: true,
            )
        }

    suspend fun setSortType(type: ScenarioSortType) =
        dataStore.edit { preferences ->
            preferences.setEnum(KEY_SORT_TYPE, type)
        }

    suspend fun setSortOrder(invertSortOrder: Boolean) =
        dataStore.edit { preferences ->
            preferences[KEY_SORT_INVERTED] = invertSortOrder
        }

    suspend fun setShowDumb(show: Boolean) =
        dataStore.edit { preferences ->
            preferences[KEY_FILTER_SHOW_DUMB] = show
        }

    suspend fun setShowSmart(show: Boolean) =
        dataStore.edit { preferences ->
            preferences[KEY_FILTER_SHOW_SMART] = show
        }
}