package ru.azharkova.newsappkmp

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import moe.tlaster.precompose.PreComposeApp
import moe.tlaster.precompose.navigation.NavHost
import moe.tlaster.precompose.navigation.rememberNavigator
import moe.tlaster.precompose.navigation.transition.NavTransition
import org.jetbrains.compose.resources.ExperimentalResourceApi
import ru.azharkova.newsappkmp.data.NewsItem
import ru.azharkova.newsappkmp.di.Coder
import ru.azharkova.newsappkmp.di.KoinDIFactory
import ru.azharkova.newsappkmp.di.resolve
import ru.azharkova.newsappkmp.ui.NewsItemDataView
import ru.azharkova.newsappkmp.ui.NewsListScreen
import ru.azharkova.newsappkmp.viewmodels.NewsItemVM
import ru.azharkova.newsappkmp.viewmodels.NewsViewModel

enum class NewsScreen {
    NewsList,
    NewsItem
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppBar(
    currentScreen: NewsScreen,
    canNavigateBack: Boolean,
    navigateUp: () -> Unit,
    modifier: Modifier = Modifier
) {
    TopAppBar(
        title = { currentScreen.name },
        modifier = modifier,
        navigationIcon = {
            if (canNavigateBack) {
                IconButton(onClick = navigateUp) {
                    Icon(
                        imageVector = Icons.Filled.ArrowBack,
                        contentDescription = "back"
                    )
                }
            }
        })
}


@OptIn(ExperimentalResourceApi::class)
@Composable
fun App() {
    PreComposeApp {
        // Навигатор
        val navigator = rememberNavigator()

        // VM стартового экрана
        val vm: NewsViewModel = KoinDIFactory.resolve(NewsViewModel::class)!!

        // Стэк экранов
        val backStackEntry by navigator.currentEntry.collectAsState(null)

        // Текущий стартовый экран
        val currentScreen = NewsScreen.valueOf(
            backStackEntry?.route?.route ?: NewsScreen.NewsList.name
        )
        // Определяем доступность кнопки назад
        val canNavigateBack by navigator.canGoBack.collectAsState(false)
        Scaffold(
            topBar = {
                AppBar(
                    currentScreen = currentScreen,
                    canNavigateBack = canNavigateBack,
                    navigateUp = { navigator.goBack() }
                )
            }
        ) { paddingValues ->

            NavHost(
                navigator = navigator,
                navTransition = NavTransition(),
                // The start destination
                initialRoute = NewsScreen.NewsList.name
            ) {
                scene(
                    route = NewsScreen.NewsList.name,
                    navTransition = NavTransition()
                ) {
                    NewsListScreen(vm) { item ->
                        Coder.save("data", item)

                        navigator.navigate(NewsScreen.NewsItem.name)
                    }
                }
                scene(route = NewsScreen.NewsItem.name) {
                    Coder.get<NewsItem>("data")?.let { item ->
                        NewsItemDataView(NewsItemVM(item))
                    }
                }
            }
        }
    }
}