package ru.azharkova.newsappkmp.util

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.cancel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.launch

interface Cancellable {
    fun cancel()
}

class AnyFlow <T> (source: Flow<T>): Flow <T> by source {

    fun collect(onEach: (T) -> Unit,
                onCompletion: ((cause: Throwable ? )-> Unit)? = null): Cancellable {

        // Скоуп работает внутри метода
        val scope = CoroutineScope(SupervisorJob() + Dispatchers.Main)

        scope.launch {
            try {
                // Подписываемся на результат Flow
                collect {
                    onEach(it)
                }
                // Если нет ошибки, то просто вызываем завершение
                onCompletion?.invoke(null)
            } catch (e: Throwable) {
                onCompletion?.invoke(e)
            }
        }

        return object: Cancellable {

            // Зачищаем scope, убираем подписку
            override fun cancel() {
                scope.cancel()
            }
        }
    }
}

fun <T> Flow<T>.wrapToAny(): AnyFlow<T> = AnyFlow(this)

