package com.curso_simulaciones.mitrigesimacuartaapp.utilidades;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;

import com.curso_simulaciones.mitrigesimacuartaapp.datos.AlmacenDatosRAM;

/*
 El gauge despliega la magnitud a de la aceleración.
 Las componentes ax, ay, az se almacenan para la tabla y el archivo.
 */
public class Acelerometro extends GaugeSimple implements SensorEventListener {

    private SensorManager sensorManager;

    public Acelerometro(Context context) {
        super(context);

        captarSensor(context);

        this.setRango(0, 20);

    }


    private void captarSensor(Context context) {

        //captamos el servicio del sensor
        sensorManager = (SensorManager) context.getSystemService(Context.SENSOR_SERVICE);
        sensorManager.registerListener(this, sensorManager.getDefaultSensor(Sensor.TYPE_ACCELEROMETER), SensorManager.SENSOR_DELAY_FASTEST);

    }

    //deja de escuchar el sensor (al cerrar la actividad)
    public void detenerSensor() {

        sensorManager.unregisterListener(this);

    }

    //se activa sólo cuando hay cambios
    public void onSensorChanged(SensorEvent event) {

        float ax = event.values[SensorManager.DATA_X];
        float ay = event.values[SensorManager.DATA_Y];
        float az = event.values[SensorManager.DATA_Z];
        float a = (float) Math.sqrt(ax * ax + ay * ay + az * az);

        //almacenar dato actual
        AlmacenDatosRAM.aceleracionActual = new float[]{ax, ay, az, a};

        //solo con dos decimales
        float medida = (float) (Math.round(a * 100) / 100f);
        this.setMedida(medida);
        cambiarEscala(medida);

    }

    @Override
    public void onAccuracyChanged(Sensor sensor, int accuracy) {

    }


    //el rango del acelerómetro cambia según el dispositivo
    private void cambiarEscala(float medida) {

        float maximo = 20f;

        if (medida > 20f) {
            maximo = 50f;
        }

        if (medida > 50f) {
            maximo = 100f;
        }

        if (medida > 100f) {
            maximo = 200f;
        }

        this.setRango(0f, maximo);

    }

}
