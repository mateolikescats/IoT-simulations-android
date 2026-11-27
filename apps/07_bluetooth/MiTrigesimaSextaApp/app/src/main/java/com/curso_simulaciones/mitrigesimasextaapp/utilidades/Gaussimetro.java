package com.curso_simulaciones.mitrigesimasextaapp.utilidades;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;

/*
 Instrumento virtual para el gaussímetro (magnetómetro) del dispositivo.
 Mide el campo magnético en µT en los ejes del dispositivo (Bx, By, Bz)
 y su magnitud B = sqrt(Bx² + By² + Bz²).
 componente: 1 = Bx, 2 = By, 3 = Bz, 4 = B
 */
public class Gaussimetro extends GaugeSimple implements SensorEventListener {

    private SensorManager sensorManager;
    private int componenteCampo = 4;

    //última medida completa {Bx, By, Bz, B} en µT
    private volatile float[] valores = new float[4];

    /*
     Escalas posibles en µT. El campo de la Tierra es de unos 25 a 65 µT,
     pero cerca de un imán puede llegar a miles de µT.
     */
    private final float[] escalas = {100f, 200f, 500f, 1000f, 2000f, 5000f};


    public Gaussimetro(Context context) {
        super(context);

        //estado inicial
        setComponenteCampo(componenteCampo);

    }


    public void setComponenteCampo(int componenteCampo) {

        this.componenteCampo = componenteCampo;

        if (componenteCampo == 1)
            this.setUnidades("Bx (µT)");

        if (componenteCampo == 2)
            this.setUnidades("By (µT)");

        if (componenteCampo == 3)
            this.setUnidades("Bz (µT)");

        if (componenteCampo == 4)
            this.setUnidades("B (µT)");

        cambiarEscala(getMedida());

    }


    public int getComponenteCampo() {

        return componenteCampo;

    }


    public void captarSensor(Context context) {

        //captamos el servicio del sensor
        sensorManager = (SensorManager) context.getSystemService(Context.SENSOR_SERVICE);
        sensorManager.registerListener(this, sensorManager.getDefaultSensor(Sensor.TYPE_MAGNETIC_FIELD), SensorManager.SENSOR_DELAY_FASTEST);

    }


    //deja de escuchar el sensor (al cerrar la actividad)
    public void detenerSensor() {

        if (sensorManager != null)
            sensorManager.unregisterListener(this);

    }


    //se activa sólo cuando hay cambios
    public void onSensorChanged(SensorEvent event) {

        float bx = event.values[SensorManager.DATA_X];
        float by = event.values[SensorManager.DATA_Y];
        float bz = event.values[SensorManager.DATA_Z];
        float b = (float) Math.sqrt(bx * bx + by * by + bz * bz);

        valores = new float[]{bx, by, bz, b};

        //medida que se despliega según la componente escogida (un decimal)
        float medida = valores[componenteCampo - 1];
        medida = (float) (Math.round(medida * 10) / 10.0f);
        this.setMedida(medida);
        cambiarEscala(medida);

    }

    @Override
    public void onAccuracyChanged(Sensor sensor, int accuracy) {

    }


    //las cuatro componentes de la última medida: {Bx, By, Bz, B}
    public float[] getValores() {

        return valores;

    }


    /*
     Escoge la menor escala que contiene la medida. Las componentes
     pueden ser negativas (rango simétrico); la magnitud B siempre es
     positiva (rango desde 0). Es pública porque el cliente también
     la usa con los datos que recibe.
     */
    public void cambiarEscala(float medida) {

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
