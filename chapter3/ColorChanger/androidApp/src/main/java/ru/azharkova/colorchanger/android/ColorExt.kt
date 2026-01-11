package ru.azharkova.colorchanger.android

import androidx.compose.ui.graphics.Color
import ru.azharkova.colorchanger.data.Colors

fun Colors.toColor(): Color {
    return when(this) {
        Colors.BLUE -> Color.Blue
        Colors.RED -> Color.Red
        Colors.GREEN -> Color.Green
    }
}