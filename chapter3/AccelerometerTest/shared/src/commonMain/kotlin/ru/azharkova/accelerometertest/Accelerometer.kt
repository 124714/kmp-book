package ru.azharkova.accelerometertest

expect class Accelerometer(listener: (x: Float, y: Float, z: Float) -> Unit) {
    fun startListening()
    fun stopListening()
}

expect fun createAccelerometer(listener: (x: Float, y: Float, z: Float) -> Unit): Accelerometer