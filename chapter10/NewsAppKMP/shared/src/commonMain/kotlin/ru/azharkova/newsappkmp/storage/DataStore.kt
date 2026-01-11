package ru.azharkova.newsappkmp.storage

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.PreferenceDataStoreFactory
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.stringPreferencesKey
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import okio.Path.Companion.toPath

fun createDataStore(producePath: () -> String): DataStore<Preferences> =
    PreferenceDataStoreFactory.createWithPath(
        produceFile = { producePath().toPath() }
    )

internal const val dataStoreFileName = "mydatastore.preferences_pb"

//expect fun getDataStore(): DataStore<Preferences>

class CommonDataStore(
    private val store: DataStore<Preferences>
) {

    // Запись данных
    suspend fun saveData(key: String, value: String) {
        store.edit { preferences ->
            preferences[stringPreferencesKey(key)] = value
        }
    }

    // Чтение данных
    val data: Flow<String?> = store.data
        .map { preferences ->
            preferences[stringPreferencesKey("key")]
        }
}