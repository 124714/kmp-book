package ru.azharkova.newsappkmp.service

import ru.azharkova.newsappkmp.data.NewsItem
import ru.azharkova.newsappkmp.network.NetworkClient
import ru.azharkova.newsappkmp.storage.Storage

class NewsService
 constructor(
     private val networkClient: NetworkClient,
     private val storage: Storage
 ){

     suspend fun loadData() {
         // TODO: здесь будет реализация запроса к API
     }

    suspend fun getNewsList(): List<NewsItem> {
        // TODO: здесь будет реализация запроса к API
        return emptyList()
    }
}