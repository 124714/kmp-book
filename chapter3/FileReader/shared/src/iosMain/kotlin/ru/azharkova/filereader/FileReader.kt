package ru.azharkova.filereader

import kotlinx.cinterop.ExperimentalForeignApi
import platform.Foundation.NSString
import platform.Foundation.NSUTF8StringEncoding
import platform.Foundation.stringWithContentsOfFile

// iOS модуль
actual class FileReader {
    @OptIn(ExperimentalForeignApi::class)
    actual fun readFile(path: String): String {
        return NSString.stringWithContentsOfFile(path, encoding = NSUTF8StringEncoding, error = null) as String
    }
}
