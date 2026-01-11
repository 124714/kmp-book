package ru.azharkova.newsappkmp.service

import ru.azharkova.newsappkmp.data.NewsItem
import ru.azharkova.newsappkmp.data.NewsList
import ru.azharkova.newsappkmp.network.NetworkClient
import ru.azharkova.newsappkmp.storage.Storage

class NewsService() {
    // TODO: переделать на DI
    private val httpClient: NetworkClient = NetworkClient()


    suspend fun loadNews(): Result<NewsList> {
        return httpClient.request(URL)
    }

    companion object {
        val  URL = "https://newsapi.org/v2/everything?q=science"
    }
}
