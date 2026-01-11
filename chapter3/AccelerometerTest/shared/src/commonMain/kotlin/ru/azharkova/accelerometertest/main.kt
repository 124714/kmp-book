package ru.azharkova.accelerometertest

// commonMain/src/commonMain/kotlin/Main.kt
fun main() {
    val accelerometer = Accelerometer { x, y, z ->
        println("Accelerometer data: x=$x, y=$y, z=$z")
    }

    accelerometer.startListening()

    // Остановите акселерометр через некоторое время
    // accelerometer.stop()
}