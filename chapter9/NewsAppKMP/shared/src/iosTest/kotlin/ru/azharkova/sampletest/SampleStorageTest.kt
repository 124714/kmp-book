//package ru.azharkova.sampletest
//import platform.Foundation.NSUserDefaults
//import kotlin.test.AfterTest
//import kotlin.test.BeforeTest
//import kotlin.test.Test
//import kotlin.test.assertEquals
//
//actual class SampleStorageTest {
//
//    private lateinit var userDefaults: NSUserDefaults
//    private val expectedAppStartCount = 10
//
//    @BeforeTest
//   actual fun setup() {
//        // Создаем инстанс, который будем использовать для тестов
//        userDefaults = NSUserDefaults.standardUserDefaults()
//    }
//
//    @AfterTest
//    actual fun teardown() {
//        // После теста удаляем данные из хранилища, чтобы не влияли на другие тесты
//        userDefaults.removeObjectForKey(KEY_APP_START_COUNT)
//    }
//
//    @Test
//    actual fun testStorage() {
//        userDefaults.setObject(expectedAppStartCount, forKey = KEY_APP_START_COUNT)
//        val actualAppStartCount = userDefaults.integerForKey(KEY_APP_START_COUNT)
//        assertEquals(expectedAppStartCount, actualAppStartCount.toInt())
//    }
//
//    companion object {
//        private const val KEY_APP_START_COUNT = "app_start_count"
//    }
//}