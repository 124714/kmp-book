package ru.azharkova.newsappkmp.viewmodels

import ru.azharkova.newsappkmp.data.NewsList
import ru.azharkova.newsappkmp.network.NetworkClient
import ru.azharkova.newsappkmp.service.NewsService
import ru.azharkova.newsappkmp.storage.Storage
import kotlinx.coroutines.flow.MutableStateFlow
import ru.azharkova.newsappkmp.util.wrapToAny

class NewsViewModel() : BaseViewModel() {

  private val service = NewsService(NetworkClient(), Storage())

  val newsFlow = MutableStateFlow<NewsList?>(null)
  val flowNewsItem = newsFlow.wrapToAny()

}