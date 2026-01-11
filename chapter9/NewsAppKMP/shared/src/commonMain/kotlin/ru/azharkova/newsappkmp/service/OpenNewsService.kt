package ru.azharkova.newsappkmp.service

import ru.azharkova.newsappkmp.data.NewsList
import ru.azharkova.newsappkmp.network.OpenNetworkClient

open class OpenNewsService(private val httpClient: OpenNetworkClient) {

    open suspend fun loadNews(): Result<NewsList> {
        return httpClient.request(URL, NewsList.serializer())
    }

    companion object {
        val  URL = "https://newsapi.org/v2/everything?q=science"
    }
}