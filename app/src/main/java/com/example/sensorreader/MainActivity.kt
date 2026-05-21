package com.example.sensorreader

import android.hardware.Sensor
import android.hardware.SensorEvent
import android.hardware.SensorEventListener
import android.hardware.SensorManager
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.sensorreader.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity(), SensorEventListener {

    private lateinit var dataSen: ActivityMainBinding
    private lateinit var sensorManager: SensorManager
    private var lightSensor: Sensor? = null
    private var rotationSensor: Sensor? = null
    private var accelerometerSensor: Sensor? = null
    private var dataSensor: String = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        dataSen = ActivityMainBinding.inflate(layoutInflater)
        setContentView(dataSen.root)
        sensorManager = getSystemService(SENSOR_SERVICE) as SensorManager
        lightSensor = sensorManager.getDefaultSensor(Sensor.TYPE_LIGHT)
        rotationSensor = sensorManager.getDefaultSensor(Sensor.TYPE_ROTATION_VECTOR)
        accelerometerSensor = sensorManager.getDefaultSensor(Sensor.TYPE_ACCELEROMETER)
        dataSen.radioGroup.setOnCheckedChangeListener { _, _ ->
            registerSensors()
        }
    }

    override fun onResume() {
        super.onResume()
        registerSensors()
    }

    override fun onPause() {
        super.onPause()
        sensorManager.unregisterListener(this)
    }

    private fun registerSensors() {
        sensorManager.unregisterListener(this)
        when (dataSen.radioGroup.checkedRadioButtonId) {
            R.id.l -> {
                if (lightSensor != null) {
                    sensorManager.registerListener(this, lightSensor, SensorManager.SENSOR_DELAY_NORMAL)
                } else {
                    Toast.makeText(this, R.string.sensorAbsentL, Toast.LENGTH_SHORT).show()
                }
            }
            R.id.r -> {
                if (rotationSensor != null) {
                    sensorManager.registerListener(this, rotationSensor, SensorManager.SENSOR_DELAY_NORMAL)
                } else {
                    Toast.makeText(this, R.string.sensorAbsentR, Toast.LENGTH_SHORT).show()
                }
            }
            R.id.a -> {
                if (accelerometerSensor != null) {
                    sensorManager.registerListener(this, accelerometerSensor, SensorManager.SENSOR_DELAY_NORMAL)
                } else {
                    Toast.makeText(this, R.string.sensorAbsentA, Toast.LENGTH_SHORT).show()
                }
            }
        }
    }

    override fun onSensorChanged(event: SensorEvent?) {
        event ?: return
        when (event.sensor.type) {
            Sensor.TYPE_LIGHT -> {
                dataSensor = "Освещённость: ${event.values[0]}"
            }
            Sensor.TYPE_ROTATION_VECTOR -> {
                dataSensor = "Проекция вектора по осям:\nOX(${event.values[0]}),\nOY(${event.values[1]}),\nOZ(${event.values[2]})\nскалярная мера угла поворота: ${event.values[3]}"
            }
            Sensor.TYPE_ACCELEROMETER -> {
                dataSensor = "Динамическое ускорение по осям:\nOX(${event.values[0]}),\nOY(${event.values[1]}),\nOZ(${event.values[2]})"
            }
        }
        dataSen.sensText = dataSensor
    }

    override fun onAccuracyChanged(sensor: Sensor?, accuracy: Int) {}
}
