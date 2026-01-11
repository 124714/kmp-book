package ru.azharkova.newsappkmp.storage

import android.content.Context
import android.content.SharedPreferences
import kotlinx.serialization.json.Json
import kotlinx.serialization.KSerializer

actual class LocalStorage actual constructor(){

    // Настройки
    private var sharedPreferences: SharedPreferences? = null
    private var instance: LocalStorage? = null

    fun getInstance(context: Context): LocalStorage {

        return instance ?: synchronized(this) {
            instance ?: LocalStorage().also {
                instance = it
                sharedPreferences = context.getSharedPreferences("MyPreferences", Context.MODE_PRIVATE)
            }
        }
    }

    private val json = Json { prettyPrint = true } // Конфигурация JSON

    // Универсальный метод для сохранения данных
   actual fun <T : Any> save(value: T, key: String, serializer: KSerializer<T>?) {
        sharedPreferences?.edit()?.apply {
            when (value) {
                is String -> putString(key, value).apply()
                is Int -> putInt(key, value).apply()
                is Boolean -> putBoolean(key, value).apply()
                is Float -> putFloat(key, value).apply()
                is Long -> putLong(key, value).apply()
                (serializer != null) -> {
                    // Сериализация объектов в JSON и сохранение как строки
                    val jsonString = json.encodeToString(serializer!!, value)
                    putString(key, jsonString).apply()
                }
            }
        }
    }

    // Универсальный метод для получения данных
    actual fun <T : Any> get(key: String, defaultValue: T, serializer: KSerializer<T>?): T? {
        val sharedPreferences = sharedPreferences ?: return defaultValue
        return when (defaultValue) {
            is String -> sharedPreferences.getString(key, defaultValue) as T
            is Int -> sharedPreferences.getInt(key, defaultValue) as T
            is Boolean -> sharedPreferences.getBoolean(key, defaultValue) as T
            is Float -> sharedPreferences.getFloat(key, defaultValue) as T
            is Long -> sharedPreferences.getLong(key, defaultValue) as T
            (serializer != null) -> {
                // Десериализация объектов из JSON
                val jsonString = sharedPreferences.getString(key, null)
                jsonString?.let {
                    json.decodeFromString(serializer!!, it)
                } ?: defaultValue
            }
            else -> defaultValue
        }
    }

    // Удаление значения по ключу
    actual fun removeValue(key: String) {
        sharedPreferences?.edit()?.remove(key)?.apply()
    }

    // Очистка всех данных
    actual fun clearAllData() {
        sharedPreferences?.edit()?.clear()?.apply()
    }
}

fun CommonLocalStorage.setup(context: Context) {
    preferences.setup(context)
}