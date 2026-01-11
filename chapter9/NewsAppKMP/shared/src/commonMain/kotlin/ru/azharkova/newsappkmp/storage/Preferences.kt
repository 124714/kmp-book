package ru.azharkova.newsappkmp.storage

expect class Preferences {

    fun saveString(value: String, key: String)
    fun getString(key: String): String
    fun saveBoolean(value: Boolean, key: String)
    fun getBoolean(key: String): Boolean
    fun saveInt(value: Int, key: String)
    fun getInt(key: String): Int
    fun saveFloat(value: Float, key: String)
    fun getFloat(key: String): Float
    fun saveObject(value: String, key: String)
    fun getObject(key: String): String?
    fun removeValue(key: String)
    fun clearAll()
}