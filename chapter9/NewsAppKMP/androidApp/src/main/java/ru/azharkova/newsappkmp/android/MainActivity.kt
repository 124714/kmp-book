package ru.azharkova.newsappkmp.android

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import org.koin.android.ext.koin.androidContext
import ru.azharkova.newsappkmp.Greeting
import ru.azharkova.newsappkmp.di.KoinDIFactory
import ru.azharkova.newsappkmp.di.resolve
import ru.azharkova.newsappkmp.viewmodels.NewsViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        KoinDIFactory.setupKoin {    androidContext(applicationContext)}

        val vm: NewsViewModel = KoinDIFactory.resolve(NewsViewModel::class)!!
        setContent {
            NewsListScreen(vm)
        }

    }
}

@Composable
fun GreetingView(text: String) {
    Text(text = text)
}

@Preview
@Composable
fun DefaultPreview() {
    MyApplicationTheme {
        GreetingView("Hello, Android!")
    }
}
