package ru.azharkova.accelerometertest

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform