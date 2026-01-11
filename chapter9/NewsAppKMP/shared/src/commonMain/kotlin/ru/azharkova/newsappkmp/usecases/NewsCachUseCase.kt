package ru.azharkova.newsappkmp.usecases

import ru.azharkova.newsappkmp.data.NewsItem
import ru.azharkova.newsappkmp.data.toEntity
import ru.azharkova.newsappkmp.data.toItem
import ru.azharkova.newsappkmp.storage.NewsRepository

class NewsCachUseCase(private val repository: NewsRepository): BaseUseCase<Unit, List<NewsItem>>() {
    override suspend fun execute(param: Unit): List<NewsItem> {
        return repository.getAll().map { it.toItem() }
    }
}

class SaveNewsUseCase(private val repository: NewsRepository): BaseUseCase<NewsItem?, Unit>() {
    override suspend fun execute(param: NewsItem?): Unit {
        if (param != null) {
            repository.save(param.toEntity())
        }
    }
}