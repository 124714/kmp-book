package ru.azharkova.accelerometertest.android

import android.content.Context
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import kotlinx.coroutines.flow.MutableStateFlow
import ru.azharkova.accelerometertest.Greeting
import ru.azharkova.accelerometertest.createAccelerometer

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val vm = AccelerometerVM()
        vm.setup(this)
        setContent {
            MyApplicationTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = Color.White
                ) {
                    AccelerometerScreen(vm)
                }
            }
        }
    }
}

class AccelerometerVM() {
    val text: MutableStateFlow<String> = MutableStateFlow("0:0:0")

    val accelerometer = createAccelerometer { x, y, z ->
        text.tryEmit("Accelerometer values: x=$x, y=$y, z=$z")
    }

    fun setup(context: Context) {
        accelerometer.setupContext(context)
        accelerometer.startListening()
    }
}

@Composable
fun AccelerometerScreen(vm: AccelerometerVM) {
 val text  = vm.text.collectAsState()
    Text(text.value)
}
