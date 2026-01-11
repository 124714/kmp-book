package ru.azharkova.filereader

import java.io.File

// Android модуль
actual class FileReader {
    actual fun readFile(path: String): String {
        return File(path).readText()
    }
}