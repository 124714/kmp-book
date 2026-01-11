package ru.azharkova.newsappkmp

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform