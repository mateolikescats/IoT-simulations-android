package com.curso_simulaciones.mivigesimaseptimaapp.actividades_secundarias;

import com.curso_simulaciones.mivigesimaseptimaapp.datos.AlmacenDatosRAM;
import com.github.mikephil.charting.data.Entry;

public class HiloAnimacion extends Thread {


    public volatile boolean corriendo;
    private long periodo_muestreo = 500;
    public float tiempo = 0;
    public int contador = 0;


    private ActividadDesplegadoraDatos actividad;


    public HiloAnimacion(ActividadDesplegadoraDatos actividad) {

        this.actividad = actividad;

    }


    @Override
    public void run() {
        corriendo = true;
        while (corriendo) {


            try {
                Thread.sleep(periodo_muestreo);

                /*
                 El dato se agrega y se grafica en el hilo de la GUI
                 (MPAndroidChart no es segura entre hilos: si se
                 modifica la lista mientras se dibuja puede fallar)
                 */
                final float t = tiempo;
                final float dato = AlmacenDatosRAM.datoActual;
                actividad.runOnUiThread(new Runnable() {
                    public void run() {
                        AlmacenDatosRAM.datos.add((new Entry(t, dato)));
                        actividad.graficador.setDatos(AlmacenDatosRAM.datos);
                    }
                });

                tiempo = tiempo + 0.001f * periodo_muestreo;//en segundos

                //se desplegarán sólo 21 datos (podrían ser muchos más)
                if (contador > 20) {
                    corriendo = false;
                }

                //numero datos
                contador = contador + 1;

            } catch (InterruptedException e) {
                //el hilo fue detenido desde la actividad
                corriendo = false;

            }

        }


    }


}
