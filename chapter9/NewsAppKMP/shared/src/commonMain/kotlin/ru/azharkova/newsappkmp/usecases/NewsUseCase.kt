package ru.azharkova.newsappkmp.usecases

import ru.azharkova.newsappkmp.data.NewsList
import ru.azharkova.newsappkmp.service.NewsService

class NewsUseCase(
    private val newsService: NewsService
) : BaseUseCase<Unit, NewsList?>() {

    override suspend fun execute(param: Unit): NewsList? {
        return newsService.loadNews().getOrNull()
    }
}
