package com.curso_simulaciones.mivigesimanovenaapp.utilidades;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;

import com.curso_simulaciones.mivigesimanovenaapp.datos.AlmacenDatosRAM;

/*
 Instrumento virtual para el gaussímetro (magnetómetro) del
 dispositivo. Mide el campo magnético en µT en los tres ejes
 del sistema de coordenadas del dispositivo (Bx, By, Bz) y
 su magnitud B = sqrt(Bx² + By² + Bz²).
 */
public class Gaussimetro extends GaugeSimple implements SensorEventListener {

    private SensorManager sensorManager;
    private int componenteCampo = 1;

    /*
     Escalas posibles (en µT). El campo de la Tierra es de unos
     25 a 65 µT, pero cerca de un imán puede llegar a miles de µT,
     por eso la escala se ajusta sola a la medida.
     */
    private final float[] escalas = {100f, 200f, 500f, 1000f, 2000f, 5000f};

    public Gaussimetro(Context context) {
        super(context);

        captarSensor(context);

        this.setRango(-100, 100);
        this.setUnidades("Bx (µT)");

    }


    public void setComponenteCampo(int componenteCampo) {

        this.componenteCampo = componenteCampo;

    }

    private void captarSensor(Context context) {

        //captamos el servicio del sensor
        sensorManager = (SensorManager) context.getSystemService(Context.SENSOR_SERVICE);
        sensorManager.registerListener(this, sensorManager.getDefaultSensor(Sensor.TYPE_MAGNETIC_FIELD), SensorManager.SENSOR_DELAY_FASTEST);

    }

    //deja de escuchar el sensor (al cerrar la actividad)
    public void detenerSensor() {

        sensorManager.unregisterListener(this);

    }

    //se activa sólo cuando hay cambios
    public void onSensorChanged(SensorEvent event) {

        float medida_x = event.values[SensorManager.DATA_X];
        float medida_y = event.values[SensorManager.DATA_Y];
        float medida_z = event.values[SensorManager.DATA_Z];
        float b = (float) Math.sqrt(medida_x * medida_x + medida_y * medida_y + medida_z * medida_z);

        float medida = 0;

        if (componenteCampo == 1) {
            medida = medida_x;
            this.setUnidades("Bx (µT)");
        }
        if (componenteCampo == 2) {
            medida = medida_y;
            this.setUnidades("By (µT)");
        }
        if (componenteCampo == 3) {
            medida = medida_z;
            this.setUnidades("Bz (µT)");
        }
        if (componenteCampo == 4) {
            medida = b;
            this.setUnidades("B (µT)");
        }

        //dos decimales
        medida = (float) (Math.round(medida * 100) / 100.0f);
        this.setMedida(medida);
        cambiarEscala(medida);
        //almacenar dato actual
        AlmacenDatosRAM.datoActual = medida;

    }

    @Override
    public void onAccuracyChanged(Sensor sensor, int accuracy) {

    }

    /*
     Escoge la menor escala que contiene la medida.
     Las componentes pueden ser negativas (rango simétrico);
     la magnitud B siempre es positiva (rango desde 0).
     */
    private void cambiarEscala(float medida) {

        float escala = escalas[escalas.length - 1];
        for (int i = 0; i < escalas.length; i++) {
            if (Math.abs(medida) <= escalas[i]) {
                escala = escalas[i];
                break;
            }
        }

        if (componenteCampo == 4) {
            this.setRango(0, escala);
        } else {
            this.setRango(-escala, escala);
        }

    }

}
