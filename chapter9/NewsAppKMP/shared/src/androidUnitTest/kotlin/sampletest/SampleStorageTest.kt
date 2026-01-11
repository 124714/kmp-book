//package ru.azharkova.sampletest
//
//import android.content.Context
//import android.content.SharedPreferences
//import androidx.test.core.app.ApplicationProvider
//import androidx.test.ext.junit.runners.AndroidJUnit4
//import junit.framework.TestCase.assertEquals
//import org.junit.runner.RunWith
//import kotlin.test.AfterTest
//import kotlin.test.BeforeTest
//import kotlin.test.Test
//
//@RunWith(AndroidJUnit4::class)
//actual class SampleStorageTest {
//
//    private lateinit var sharedPreferences: SharedPreferences
//    private val expectedAppStartCount = 10
//
//    @BeforeTest
//    actual fun setup() {
//        // Инициализируем контекст и sharedPreferences
//        val context = ApplicationProvider.getApplicationContext<Context>()
//        sharedPreferences = context.getSharedPreferences(
//            SHARED_PREF_NAME,
//            Context.MODE_PRIVATE)
//    }
//
//    @AfterTest
//    actual fun teardown() {
//        // Зачищаем sharedPreference
//        sharedPreferences.edit().clear().apply()
//    }
//
//    @Test
//    actual fun testStorage() {
//        //  Сохраняем значение
//        sharedPreferences.edit().putInt(
//            KEY_APP_START_COUNT,
//            expectedAppStartCount).apply()
//
//        val actualAppStartCount = sharedPreferences.getInt(KEY_APP_START_COUNT, -1)
//        // Проверяем
//        assertEquals(expectedAppStartCount, actualAppStartCount)
//    }
//
//    companion object {
//        private const val SHARED_PREF_NAME = "test_prefs"
//        private const val KEY_APP_START_COUNT = "app_start_count"
//    }
//}