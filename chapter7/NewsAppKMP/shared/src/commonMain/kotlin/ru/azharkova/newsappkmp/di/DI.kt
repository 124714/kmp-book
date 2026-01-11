package ru.azharkova.newsappkmp.di

import org.koin.core.KoinApplication
import org.koin.core.component.KoinComponent
import org.koin.core.component.get
import org.koin.core.context.startKoin
import org.koin.core.module.Module
import org.koin.dsl.KoinAppDeclaration
import org.koin.dsl.module
import ru.azharkova.newsappkmp.network.NetworkClient
import ru.azharkova.newsappkmp.service.NewsService
import ru.azharkova.newsappkmp.usecases.NewsUseCase
import ru.azharkova.newsappkmp.viewmodels.NewsViewModel
import kotlin.reflect.KClass

class KoinDI (private val appDeclaration: KoinAppDeclaration = {}) : KoinComponent {
    val serviceModule = module {
        single { NetworkClient() }
        single { NewsService(get()) }
    }

   val usecaseModule = module {
        factory {
            NewsUseCase(get())
        }
    }

    val vmModule = module {
        factory<NewsViewModel> { NewsViewModel(get()) }
    }

    fun start() = startKoin {
        appDeclaration()
        modules(listOf(serviceModule, usecaseModule, vmModule))
    }
}

object KoinDIFactory {

    val di by lazy {
        KoinDI().apply {
            start()
        }
    }
}

fun<T:Any> KoinDIFactory.resolve(clazz: KClass<*>):T? {
    return di.getKoin().get(clazz)
}


//expect fun platformModule(): Module