package ru.azharkova.newsappkmp.usecases

import ru.azharkova.newsappkmp.data.NewsList
import ru.azharkova.newsappkmp.service.OpenNewsService

open class NewsUseTestCase (private val newsService: OpenNewsService): BaseUseCase<Unit, NewsList?>() {
    override suspend fun execute(param: Unit): NewsList? {
        return try {
            newsService.loadNews().getOrNull()
        }catch (e: Exception) {
            throw e
        }
    }
}