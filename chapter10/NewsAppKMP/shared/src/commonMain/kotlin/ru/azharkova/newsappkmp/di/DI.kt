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
import ru.azharkova.newsappkmp.storage.NewsRepository
import ru.azharkova.newsappkmp.usecases.NewsCachUseCase
import ru.azharkova.newsappkmp.usecases.NewsUseCase
import ru.azharkova.newsappkmp.usecases.SaveNewsUseCase
import ru.azharkova.newsappkmp.viewmodels.NewsViewModel
import kotlin.reflect.KClass

class KoinDI(private val appDeclaration: KoinAppDeclaration = {}) : KoinComponent {
    val serviceModule = module {
        single { NetworkClient() }
        single { NewsService(get()) }
        single { NewsRepository(get()) }
    }

    val usecaseModule = module {
        factory {
            NewsUseCase(get())
        }
        factory {
            SaveNewsUseCase(get())
        }
        factory {
            NewsCachUseCase(get())
        }
    }

    val vmModule = module {
        factory<NewsViewModel> { NewsViewModel(get(), get(), get()) }
    }

    fun start() = startKoin {
        appDeclaration()
        modules(listOf(serviceModule, usecaseModule, vmModule, platformModule()))
    }

    fun initKoin(appDeclaration: KoinAppDeclaration = {}) = startKoin {
        appDeclaration()
        modules(platformModule())
    }
}

object KoinDIFactory {
    var di: KoinDI? = null

    fun setupKoin(appDeclaration: KoinAppDeclaration = {}) {
        if (di == null) {
            di = KoinDI(appDeclaration).apply {
                start()
            }
        }
    }
}

fun <T : Any> KoinDIFactory.resolve(clazz: KClass<*>): T? {
    return di?.getKoin()?.get(clazz)
}

expect fun platformModule(): Module