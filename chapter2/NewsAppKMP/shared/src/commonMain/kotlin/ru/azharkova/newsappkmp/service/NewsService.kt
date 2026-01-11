package ru.azharkova.newsappkmp.service

import ru.azharkova.newsappkmp.network.NetworkClient
import ru.azharkova.newsappkmp.storage.Storage

class NewsService
 constructor(
     private val networkClient: NetworkClient,
     private val storage: Storage
 ){

     fun loadData() {
         // TODO: здесь будет реализация запроса к API
     }
}