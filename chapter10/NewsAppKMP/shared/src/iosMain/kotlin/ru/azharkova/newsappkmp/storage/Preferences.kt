package ru.azharkova.newsappkmp.storage

import platform.Foundation.NSBundle
import platform.Foundation.NSUserDefaults

actual class Preferences {
    private val userDefaults = NSUserDefaults.standardUserDefaults

    actual fun saveString(value: String, key: String) {
        userDefaults.setObject(value, forKey = key)
    }

    actual fun getString(key: String): String {
        return userDefaults.stringForKey(key) ?: ""
    }

    actual fun saveBoolean(value: Boolean, key: String) {
        userDefaults.setBool(value, forKey = key)
    }

    actual fun getBoolean(key: String): Boolean {
        return userDefaults.boolForKey(key)
    }

    actual fun saveInt(value: Int, key: String) {
        userDefaults.setInteger(value.toLong(), forKey = key)
    }

    actual fun getInt(key: String): Int {
        return userDefaults.integerForKey(key).toInt()
    }

    actual fun saveFloat(value: Float, key: String) {
        userDefaults.setFloat(value, forKey = key)
    }

    actual fun getFloat(key: String): Float {
        return userDefaults.floatForKey(key)
    }

    actual fun saveObject(value: String, key: String) {
        userDefaults.setObject(value, forKey = key)
    }

    actual fun getObject(key: String): String? {
        return userDefaults.stringForKey(key)
    }

    actual fun removeValue(key: String) {
        userDefaults.removeObjectForKey(key)
    }

    actual fun clearAll() {
        val bundleID = NSBundle.mainBundle.bundleIdentifier
        if (bundleID != null) {
            userDefaults.removePersistentDomainForName(bundleID)
        }
    }
}

actual fun createPreferences(): Preferences = Preferences()