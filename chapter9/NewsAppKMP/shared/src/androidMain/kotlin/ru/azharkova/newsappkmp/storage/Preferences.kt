package ru.azharkova.newsappkmp.storage

import android.content.Context
import android.content.SharedPreferences

actual class Preferences {
    var sharedPreferences: SharedPreferences? = null

    private var editor = sharedPreferences?.edit()

    actual fun saveString(value: String, key: String) {
        editor?.putString(key, value)?.apply()
    }

    actual fun getString(key: String): String {
        return sharedPreferences?.getString(key, "") ?: ""
    }

    actual fun saveBoolean(value: Boolean, key: String) {
        editor?.putBoolean(key, value)?.apply()
    }

    actual fun getBoolean(key: String): Boolean {
       return sharedPreferences?.getBoolean(key, false) ?: false
    }

    actual fun saveInt(value: Int, key: String) {
        editor?.putInt(key, value)?.apply()
    }

    actual fun getInt(key: String): Int {
        TODO("Not yet implemented")
    }

    actual fun saveFloat(value: Float, key: String) {
        editor?.putFloat(key, value)?.apply()
    }

    actual fun getFloat(key: String): Float {
        return sharedPreferences?.getFloat(key, 0.0f) ?: 0.0f
    }

    actual fun saveObject(value: String, key: String) {
        editor?.putString(key, value)?.apply()
    }

    actual fun getObject(key: String): String? {
        return sharedPreferences?.getString(key, "")
    }

    actual fun removeValue(key: String) {
        sharedPreferences?.edit()?.remove(key)?.apply()
    }

    actual fun clearAll() {
        sharedPreferences?.edit()?.clear()?.apply()
    }
}

fun Preferences.setup(context: Context) {
    sharedPreferences = context.getSharedPreferences("Settings", Context.MODE_PRIVATE)
}

actual fun createPreferences(): Preferences = Preferences()