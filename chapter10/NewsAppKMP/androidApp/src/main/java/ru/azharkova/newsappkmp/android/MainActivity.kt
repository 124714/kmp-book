package ru.azharkova.newsappkmp.android

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import ru.azharkova.newsappkmp.App
import ru.azharkova.newsappkmp.ui.IView
import ru.azharkova.newsappkmp.ui.Presenter

class MainActivity : ComponentActivity(), IView {
    override var presenter: Presenter? = NewsPresenter()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        /*  KoinDIFactory.setupKoin {
              androidContext(applicationContext)
          }*/
        setContent {
            App()
        }
    }

    override fun onResume() {
        super.onResume()
        presenter?.attach(this)
    }

    override fun onPause() {
        super.onPause()
        presenter?.detach()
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
