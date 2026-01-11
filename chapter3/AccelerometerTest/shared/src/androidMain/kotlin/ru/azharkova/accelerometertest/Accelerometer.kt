package ru.azharkova.accelerometertest

import android.content.Context
import android.hardware.Sensor
import android.hardware.SensorEvent
import android.hardware.SensorEventListener
import android.hardware.SensorManager

actual class Accelerometer actual constructor(
    private val listener: (x: Float, y: Float, z: Float) -> Unit
) {
    private var sensorManager: SensorManager? = null
    private var accelerometer: Sensor? = null

    private var applicationContext: Context? = null
    private val sensorEventListener = object : SensorEventListener {
        override fun onSensorChanged(event: SensorEvent?) {
            if (event?.sensor?.type == Sensor.TYPE_ACCELEROMETER) {
                val x = event.values[0]
                val y = event.values[1]
                val z = event.values[2]
                listener(x, y, z)
            }
        }

        override fun onAccuracyChanged(sensor: Sensor?, accuracy: Int) {}
    }

    fun setupContext(applicationContext: Context?) {
        this.applicationContext = applicationContext
    }

    actual fun startListening() {
        val context = applicationContext
            ?: throw IllegalStateException("Application context is not available")
        sensorManager = context.getSystemService(Context.SENSOR_SERVICE) as SensorManager
        accelerometer = sensorManager?.getDefaultSensor(Sensor.TYPE_ACCELEROMETER)
        if (accelerometer != null) {
            sensorManager?.registerListener(
                sensorEventListener,
                accelerometer,
                SensorManager.SENSOR_DELAY_NORMAL
            )
        } else {
            throw IllegalStateException("Accelerometer sensor is not available")
        }
    }

    actual fun stopListening() {
        sensorManager?.unregisterListener(sensorEventListener)
    }
}

actual fun createAccelerometer(listener: (x: Float, y: Float, z: Float) -> Unit): Accelerometer  = Accelerometer(listener)