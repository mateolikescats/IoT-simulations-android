package com.curso_simulaciones.mitrigesimasextaapp.utilidades;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;

public class Acelerometro extends GaugeSimple implements SensorEventListener {

    private SensorManager sensorManager;
    private int componenteAceleracion = 4;

    /*
     Última medida completa {ax, ay, az, a} en m/s2.
     Se reemplaza el arreglo entero en cada evento para que quien
     lo lea (el hilo que envía al cliente) tenga las cuatro de la misma medida.
     */
    private volatile float[] valores = new float[4];


    public Acelerometro(Context context) {
        super(context);

        //estado inicial
        setComponenteAcelerometro(componenteAceleracion);

    }


    public void setComponenteAcelerometro(int componenteAceleracion) {

        this.componenteAceleracion = componenteAceleracion;

        if (componenteAceleracion == 1) {
            this.setUnidades("ax (m/s^2)");
            this.setRango(-20, 20);
        }

        if (componenteAceleracion == 2) {
            this.setUnidades("ay (m/s^2)");
            this.setRango(-20, 20);
        }

        if (componenteAceleracion == 3) {
            this.setUnidades("az (m/s^2)");
            this.setRango(-20, 20);
        }

        if (componenteAceleracion == 4) {
            this.setUnidades("a (m/s^2)");
            this.setRango(0, 20);
        }

    }


    public void captarSensor(Context context) {

        //captamos el servicio del sensor
        sensorManager = (SensorManager) context.getSystemService(Context.SENSOR_SERVICE);
        sensorManager.registerListener(this, sensorManager.getDefaultSensor(Sensor.TYPE_ACCELEROMETER), SensorManager.SENSOR_DELAY_FASTEST);

    }


    //deja de escuchar el sensor (al cerrar la actividad)
    public void detenerSensor() {

        if (sensorManager != null)
            sensorManager.unregisterListener(this);

    }


    //se activa sólo cuando hay cambios
    public void onSensorChanged(SensorEvent event) {

        //en x
        float a = 0;
        float medida_x = 0;
        float medida_y = 0;
        float medida_z = 0;
        float medida = 0;

        medida_x = event.values[SensorManager.DATA_X];
        medida_y = event.values[SensorManager.DATA_Y];
        medida_z = event.values[SensorManager.DATA_Z];
        float resultado = medida_x * medida_x + medida_y * medida_y + medida_z * medida_z;
        a = (float) (Math.sqrt(resultado));

        valores = new float[]{medida_x, medida_y, medida_z, a};

        if (componenteAceleracion == 1) {
            medida = medida_x;
            this.setUnidades(" ax (m/S2)");
            this.setRango(-20, 20);
        }

        if (componenteAceleracion == 2) {
            medida = medida_y;
            this.setUnidades(" ay (m/S2)");
            this.setRango(-20, 20);
        }

        if (componenteAceleracion == 3) {
            medida = medida_z;
            this.setUnidades(" az (m/S2)");
            this.setRango(-20, 20);
        }

        if (componenteAceleracion == 4) {
            medida = a;
            this.setUnidades(" a (m/S2)");
            this.setRango(0, 20);
        }

        //un decimal
        medida = (float) (Math.round(medida * 10) / 10.0f);
        this.setMedida(medida);

        //almacenar dato actual
        //AlmacenDatosRAM.datoActualAceleracion = medida;

    }

    //las cuatro componentes de la última medida: {ax, ay, az, a}
    public float[] getValores() {

        return valores;

    }


    public int getComponenteAcelerometro() {

        return componenteAceleracion;

    }


    @Override
    public void onAccuracyChanged(Sensor sensor, int accuracy) {

    }

}
