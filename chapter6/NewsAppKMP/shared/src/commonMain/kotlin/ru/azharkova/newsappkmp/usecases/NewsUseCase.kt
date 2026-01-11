package ru.azharkova.newsappkmp.usecases

import ru.azharkova.newsappkmp.data.NewsList
import ru.azharkova.newsappkmp.service.NewsService

class NewsUseCase (): BaseUseCase<Unit, NewsList?>() {

    // TODO: переделать на DI
    private val newsService: NewsService = NewsService()

    override suspend fun execute(param: Unit): NewsList? {
        return newsService.loadNews().getOrNull()
    }
}
