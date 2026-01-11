package ru.azharkova.newsappkmp.storage

import kotlinx.serialization.KSerializer
import kotlinx.serialization.json.Json

expect fun createPreferences(): Preferences

class CommonLocalStorage() : ILocalStorage {
    private val json = Json { prettyPrint = true }
    val preferences: Preferences = createPreferences()

    override fun <T : Any> save(value: T, key: String, serializer: KSerializer<T>?) {
        when (value) {
            is String -> preferences.saveString(value, key = key)
            is Int -> preferences.saveInt(value, key = key)
            is Boolean -> preferences.saveBoolean(value, key = key)
            is Float -> preferences.saveFloat(value, key = key)
            (serializer != null) -> {
                val jsonString = json.encodeToString(serializer!!, value)
                preferences.saveObject(jsonString, key = key)
            }
        }
    }

    override fun <T : Any> get(key: String, defaultValue: T, serializer: KSerializer<T>?): T? {
        return when (defaultValue) {
            is String -> preferences.getString(key) as? T
            is Int -> preferences.getInt(key).toInt() as? T
            is Boolean -> preferences.getBoolean(key) as? T
            is Float -> preferences.getFloat(key) as? T
            else -> {
                // Десериализация объектов из JSON
                val jsonString = preferences.getObject(key)
                jsonString?.let {
                    json.decodeFromString(serializer!!, jsonString)
                } ?: defaultValue
            }
        }
    }

    override fun removeValue(key: String) {
        preferences.removeValue(key = key)
    }

    override fun clearAllData() {
        preferences.clearAll()
    }
}