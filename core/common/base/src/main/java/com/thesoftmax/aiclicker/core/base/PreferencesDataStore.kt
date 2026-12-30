package com.thesoftmax.aiclicker.core.base

import android.content.Context
import android.util.Log

import androidx.datastore.core.CorruptionException
import androidx.datastore.core.DataMigration
import androidx.datastore.core.DataStore
import androidx.datastore.core.handlers.ReplaceFileCorruptionHandler
import androidx.datastore.preferences.core.MutablePreferences
import androidx.datastore.preferences.core.PreferenceDataStoreFactory.create
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.emptyPreferences
import androidx.datastore.preferences.preferencesDataStoreFile

import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch

import java.io.IOException

class PreferencesDataStore(
    context: Context,
    dispatcher: CoroutineDispatcher,
    private val fileName: String,
    migrations: List<DataMigration<Preferences>> = emptyList(),
    onFileCorrupted: (ex: CorruptionException) -> Preferences = { emptyPreferences() },
) {

    private val coroutineScope: CoroutineScope = CoroutineScope(dispatcher + SupervisorJob())

    private val dataStore: DataStore<Preferences> = create(
        scope = coroutineScope,
        produceFile = { context.preferencesDataStoreFile(fileName) },
        migrations = migrations,
        corruptionHandler = ReplaceFileCorruptionHandler { exception ->
            Log.e(TAG, "Preferences file $fileName is corrupted", exception)
            onFileCorrupted(exception)
        }
    )

    val data: Flow<Preferences> =
        dataStore.data.catch { throwable ->
            if (throwable !is IOException) throw throwable

            Log.e(TAG, "Can't read preferences file $fileName", throwable)
            emit(emptyPreferences())
        }

    suspend fun edit(transform: suspend (MutablePreferences) -> Unit): Preferences =
        try {
            dataStore.edit(transform)
        } catch (ioEx: IOException) {
            Log.e(TAG, "Can't write preferences file $fileName", ioEx)
            emptyPreferences()
        }
}

inline fun <reified T : Enum<T>> Preferences.getEnum(key: Preferences.Key<String>): T? =
    get(key)?.let { stringValue -> enumValueOf<T>(stringValue) }

inline fun <reified T : Enum<T>> MutablePreferences.setEnum(key: Preferences.Key<String>, value: T) =
    set(key, value.name)

private const val TAG = "PreferencesDataSource"
