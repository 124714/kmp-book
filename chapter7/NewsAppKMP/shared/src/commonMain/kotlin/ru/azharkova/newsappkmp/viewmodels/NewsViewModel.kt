package ru.azharkova.newsappkmp.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.channels.BufferOverflow
import kotlinx.coroutines.flow.MutableSharedFlow
import ru.azharkova.newsappkmp.data.NewsList
import ru.azharkova.newsappkmp.network.NetworkClient
import ru.azharkova.newsappkmp.service.NewsService
import ru.azharkova.newsappkmp.storage.Storage
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.launch
import ru.azharkova.newsappkmp.usecases.NewsUseCase
import ru.azharkova.newsappkmp.util.wrapToAny

class NewsViewModel(private val useCase: NewsUseCase) : BaseViewModel() {
    // TODO: переделать на DI
    var newsFlow = MutableStateFlow<NewsList?>(null)

    fun loadNews() {
        scope.launch {
            // Запуск
            val result = useCase.invoke(Unit)
            // Обработка результатов
            result.getOrNull()?.let {
                newsFlow.tryEmit(it)
            }
        }
    }
}
