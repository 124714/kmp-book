package ru.azharkova.newsappkmp.viewmodels

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.channels.BufferOverflow
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.asSharedFlow
import ru.azharkova.newsappkmp.data.NewsItem

class NewsItemVM(item: NewsItem?) : ViewModel() {
  private val _item: MutableSharedFlow<NewsItem>
      = MutableSharedFlow(1, onBufferOverflow = BufferOverflow.DROP_OLDEST)
  val model = _item.asSharedFlow()
}