package ru.azharkova.newsappkmp.viewmodels

import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.CoroutineScope
import ru.azharkova.newsappkmp.util.uiDispatcher

abstract class BaseViewModel(val dispatcher: CoroutineDispatcher = uiDispatcher) {

  val scope: CoroutineScope = CoroutineScope(dispatcher)

  // Код и логика
}
