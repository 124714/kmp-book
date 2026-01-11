package ru.azharkova.newsappkmp.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope

/*
open class BaseViewModel(
      protected val scope: CoroutineScope = CoroutineScope(uiDispatcher),
) {}
 */

open class BaseViewModel : ViewModel() {
  val scope = this.viewModelScope
}