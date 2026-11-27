package com.curso_simulaciones.mitrigesimacuartaapp.actividades_secundarias;

import com.curso_simulaciones.mitrigesimacuartaapp.datos.AlmacenDatosRAM;

public class HiloAnimacion extends Thread {

    public volatile boolean corriendo;
    private long periodo_muestreo = 500;
    public float tiempo = 0;
    private int contador = 0;

    private ActividadDesplegadoraDatos actividad;


    public HiloAnimacion(ActividadDesplegadoraDatos actividad) {

        this.actividad = actividad;
        periodo_muestreo = AlmacenDatosRAM.periodoMuestreo;

    }


    @Override
    public void run() {

        corriendo = true;

        while (corriendo) {

            try {
                Thread.sleep(periodo_muestreo);
            } catch (InterruptedException e) {
                //el hilo fue detenido desde la actividad
                break;
            }

            tiempo = tiempo + periodo_muestreo;//en milisegundos
            contador = contador + 1;

            boolean ultimoDato = contador == AlmacenDatosRAM.nDatos;

            if (ultimoDato) {
                detener();
            }

            //la medida se toma aquí para que corresponda a este instante
            //aunque la GUI se demore en actualizar la tabla
            actividad.hacerTrabajoDuro(contador, 0.001f * tiempo, AlmacenDatosRAM.aceleracionActual, ultimoDato);

        }

    }

    //parar la animación
    public void detener() {

        corriendo = false;

    }

}
