package ru.azharkova.accelerometertest

import kotlinx.cinterop.CValue
import kotlinx.cinterop.ExperimentalForeignApi
import kotlinx.cinterop.useContents
import platform.CoreMotion.CMAcceleration
import platform.CoreMotion.CMAccelerometerData
import platform.CoreMotion.CMMotionManager
import platform.Foundation.NSOperationQueue

actual class Accelerometer actual constructor(
    private val listener: (x: Float, y: Float, z: Float) -> Unit
) {
    private val motionManager = CMMotionManager()

    @OptIn(ExperimentalForeignApi::class)
    actual fun startListening() {
        if (motionManager.accelerometerAvailable) {
            motionManager.accelerometerUpdateInterval = 0.1 // 10 Hz
            motionManager.startAccelerometerUpdatesToQueue(NSOperationQueue.mainQueue()) { data, _ ->
                val acceleration: CValue<CMAcceleration> = (data as CMAccelerometerData).acceleration
                acceleration.useContents {
                    listener(this.x.toFloat(), this.y.toFloat(), this.z.toFloat())

                }
              }
        } else {
            throw IllegalStateException("Accelerometer is not available")
        }
    }

    actual fun stopListening() {
        motionManager.stopAccelerometerUpdates()
    }
}

actual fun createAccelerometer(listener: (x: Float, y: Float, z: Float) -> Unit): Accelerometer  = Accelerometer(listener)