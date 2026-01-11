package ru.azharkova.newsappkmp.viewmodels

import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.launch
import ru.azharkova.newsappkmp.data.NewsList
import ru.azharkova.newsappkmp.usecases.NewsUseTestCase

class NewsViewTestModel(private val useCase: NewsUseTestCase) : BaseViewModel() {
    var newsFlow = MutableStateFlow<NewsList?>(null)

    fun loadNews() {
        viewModelScope.launch {
            val result = useCase.invoke(Unit)
            result.getOrNull()?.let {
                newsFlow.tryEmit(it)
            }
        }
    }
}