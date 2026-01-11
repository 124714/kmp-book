package ru.azharkova.newsappkmp.di

import org.koin.dsl.module
import ru.azharkova.newsappkmp.storage.getDatabase
import ru.azharkova.newsappkmp.data.AppDatabase

actual fun platformModule() = module {
    single<AppDatabase> { getDatabase(get()) }
}
