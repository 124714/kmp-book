package ru.azharkova.newsappkmp.network

import ru.azharkova.newsappkmp.data.NewsItemsList

class NetworkClient constructor(
    private val networkConfiguration: NetworkConfiguration
) {

    fun loadData() : NewsItemsList? {
        // TODO: здесь будет реализация запроса к API
        return null
    }
}