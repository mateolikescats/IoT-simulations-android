package com.curso_simulaciones.mitrigesimasegundaapp.actividades_secundarias;

import com.curso_simulaciones.mitrigesimasegundaapp.datos.AlmacenDatosRAM;

public class HiloAnimacion extends Thread {

    public volatile boolean corriendo;
    private long periodo_muestreo = 500;
    public float tiempo = 0;
    private int contador = -1;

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
            AlmacenDatosRAM.tiempo = tiempo;
            contador = contador + 1;

            if (contador == AlmacenDatosRAM.nDatos) {
                actividad.activarBotones = true;
                detener();
            }

            actividad.hacerTrabajoDuro();

        }

    }

    //parar la animación
    public void detener() {

        corriendo = false;

    }

}
