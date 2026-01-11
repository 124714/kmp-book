package ru.azharkova.colorchanger

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform

