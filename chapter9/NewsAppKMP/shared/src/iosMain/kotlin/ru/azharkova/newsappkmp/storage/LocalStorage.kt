package ru.azharkova.newsappkmp.storage

import kotlinx.serialization.InternalSerializationApi
import kotlinx.serialization.KSerializer
import kotlinx.serialization.json.Json
import platform.Foundation.NSUserDefaults
import platform.Foundation.NSBundle

actual class LocalStorage actual constructor(){

    private val userDefaults = NSUserDefaults.standardUserDefaults
    private val json = Json { prettyPrint = true }

    // Универсальный метод для сохранения данных
    @OptIn(InternalSerializationApi::class)
    actual fun <T : Any> save(
        value: T, key: String,
        serializer: KSerializer<T>?
    ) {
        when (value) {
            is String -> userDefaults.setObject(value, forKey = key)
            is Int -> userDefaults.setInteger(value.toLong(), forKey = key)
            is Boolean -> userDefaults.setBool(value, forKey = key)
            is Double -> userDefaults.setDouble(value, forKey = key)
            is Float -> userDefaults.setFloat(value, forKey = key)
            is ByteArray -> userDefaults.setObject(value, forKey = key)
            (serializer != null) -> {
                val jsonString = json.encodeToString(serializer!!, value)
                userDefaults.setObject(jsonString, forKey = key)
            }
        }
    }

    // Универсальный метод для получения данных
    actual fun <T : Any> get(
        key: String,
        defaultValue: T,
        serializer: KSerializer<T>?
    ): T? {
        return when (defaultValue) {
            is String -> userDefaults.stringForKey(key) as? T
            is Int -> userDefaults.integerForKey(key).toInt() as? T
            is Boolean -> userDefaults.boolForKey(key) as? T
            is Double -> userDefaults.doubleForKey(key) as? T
            is Float -> userDefaults.floatForKey(key) as? T
            is ByteArray -> userDefaults.dataForKey(key) as? T
            else -> {
                // Десериализация объектов из JSON
                val jsonString = userDefaults.stringForKey(key)
                jsonString?.let {
                    json.decodeFromString(serializer!!, jsonString)
                } ?: defaultValue
            }
        }
    }

    // Удаление значения по ключу
    actual fun removeValue(key: String) {
        userDefaults.removeObjectForKey(key)
    }

    // Очистка всех данных
    actual fun clearAllData() {
        val bundleID = NSBundle.mainBundle.bundleIdentifier
        if (bundleID != null) {
            userDefaults.removePersistentDomainForName(bundleID)
        }
    }
}