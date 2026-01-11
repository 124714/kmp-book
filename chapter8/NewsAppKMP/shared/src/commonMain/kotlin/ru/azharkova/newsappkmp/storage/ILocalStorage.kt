package ru.azharkova.newsappkmp.storage

import kotlinx.serialization.KSerializer

interface ILocalStorage {

    fun <T : Any> save(value: T, key: String, serializer: KSerializer<T>? = null)

    fun <T : Any> get(key: String, defaultValue: T, serializer: KSerializer<T>? = null): T?

    fun removeValue(key: String)

    fun clearAllData()
}

expect class LocalStorage() {
    
    fun <T : Any> save(value: T, key: String, serializer: KSerializer<T>? = null)

    fun <T : Any> get(key: String, defaultValue: T, serializer: KSerializer<T>? = null): T?

    fun removeValue(key: String)

    fun clearAllData()
}