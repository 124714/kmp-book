package ru.azharkova.newsappkmp.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.channels.BufferOverflow
import kotlinx.coroutines.flow.MutableSharedFlow
import ru.azharkova.newsappkmp.data.NewsList
import ru.azharkova.newsappkmp.network.NetworkClient
import ru.azharkova.newsappkmp.service.NewsService
import ru.azharkova.newsappkmp.storage.Storage
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import ru.azharkova.newsappkmp.data.NewsItem
import ru.azharkova.newsappkmp.usecases.NewsCachUseCase
import ru.azharkova.newsappkmp.usecases.NewsUseCase
import ru.azharkova.newsappkmp.usecases.SaveNewsUseCase
import ru.azharkova.newsappkmp.util.wrapToAny

class NewsViewModel(
    private val useCase: NewsUseCase,
    private val loadCase: NewsCachUseCase,
    private val saveCase: SaveNewsUseCase
) : BaseViewModel() {

    var newsFlow: MutableSharedFlow<List<NewsItem>> =
        MutableSharedFlow(1, onBufferOverflow = BufferOverflow.DROP_OLDEST)

    private var cachedItems = mutableListOf<NewsItem>()

    fun loadNews() {
        viewModelScope.launch {
            // Кешированные данные
            val cachedResult = loadCase.invoke(Unit)
            cachedItems.addAll(cachedResult.getOrNull().orEmpty())

            val result = useCase.invoke(Unit)
            result.getOrNull()?.let { newsList ->
                // Временный список
                val temp = mutableListOf<NewsItem>()
                // Обрабатываем статьи в обратном порядке, чтобы последние статьи были первыми
                newsList.articles.orEmpty().reversed().forEach { article ->
                    // Берем только те статьи, которых нет в кеше
                    if (cachedItems.find { it.url == article.url } == null) {
                        temp.add(article)
                    }
                }
                // Добавляем в кеш в нужном порядке
                cachedItems.addAll(temp.reversed())
                cachedItems.forEach {
                    saveCase.invoke(it)
                }
                // Выводим
                withContext(Dispatchers.Main) {
                    newsFlow.tryEmit(cachedItems)
                }
            }
        }
    }

    fun onFavoriteClick(item: NewsItem) {
        val newsItem = item.copy(isFavorite = !item.isFavorite)
        val index = cachedItems.indexOf(item)
        // Обновляем элемент по индексу в списке кеша
        cachedItems[index] = newsItem
        viewModelScope.launch(Dispatchers.IO) {
            // Сохраняем в базе данных
            saveCase.invoke(newsItem)
            withContext(Dispatchers.Main) {
                newsFlow.tryEmit(cachedItems)
            }
        }
    }
}
