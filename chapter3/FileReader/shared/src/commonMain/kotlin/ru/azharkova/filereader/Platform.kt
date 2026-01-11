package ru.azharkova.filereader

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform