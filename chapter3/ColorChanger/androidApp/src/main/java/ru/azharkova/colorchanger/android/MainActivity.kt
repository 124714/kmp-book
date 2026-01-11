package ru.azharkova.colorchanger.android

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import kotlinx.coroutines.flow.MutableStateFlow
import ru.azharkova.colorchanger.ColorScreenPresenter
import ru.azharkova.colorchanger.IColorScreenPresenter
import ru.azharkova.colorchanger.ISimpleColorView
import ru.azharkova.colorchanger.data.Colors

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            ColorView(ColorVM())
        }
    }
}

@Composable
fun ColorView(vm: ColorVM, modifier: Modifier = Modifier) {
    val color = vm.color.collectAsState()

    LaunchedEffect(Unit) {
        vm.setup()
    }

    Column(modifier = modifier.fillMaxSize().background(color.value ?: Color.White)) {
        Text(text = "Press button to change color")
        Button(onClick = {
            vm.presenter?.randomizeColor()
        }) {
            Text(text = "Change color")
        }
    }
}

class ColorVM (): ISimpleColorView {
    val color: MutableStateFlow<Color?> = MutableStateFlow(null)
    override var presenter: IColorScreenPresenter? = null

    fun setup() {
        this.presenter = ColorScreenPresenter()
        this.presenter?.colorView = this
    }

    override fun showColor(color: Colors) {
       this.color.tryEmit(color.toColor())
    }
}




@Preview(showBackground = true)
@Composable
fun DefaultPreview() {
    ColorView(ColorVM())
}
