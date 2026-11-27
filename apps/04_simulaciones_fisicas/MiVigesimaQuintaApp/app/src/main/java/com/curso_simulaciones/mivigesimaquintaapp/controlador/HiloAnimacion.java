package com.curso_simulaciones.mivigesimaquintaapp.controlador;

import com.curso_simulaciones.mivigesimaquintaapp.datos.AlmacenDatosRAM;
import com.curso_simulaciones.mivigesimaquintaapp.modelo.ModeloFisico;

public class HiloAnimacion extends Thread {

    public volatile boolean pausa = true;
    private volatile boolean corriendo;
    //periodo de muestreo en ms (50 cuadros por segundo)
    private long periodo_muestreo = 20;
    //paso de tiempo físico en s (cámara lenta: 4 ms de física cada 20 ms reales)
    private float dt = 0.004f;
    //si el sistema queda en equilibrio la animación se repite después de este tiempo
    private float tiempo_maximo = 3f;
    public float tiempo = 0;

    //margen de seguridad en metros para no tocar poleas ni piso
    private float margen = 0.01f;

    private ModeloFisico modelo = new ModeloFisico();

    private ActividadControladora actividad;

    public HiloAnimacion(ActividadControladora actividad) {

        this.actividad = actividad;

    }


    @Override
    public void run() {
        corriendo = true;
        while (corriendo) {

            try {
                Thread.sleep(periodo_muestreo);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }

            if (pausa == false) {
                tiempo = tiempo + dt;
                setCalculos(tiempo);

                actualizarFisica();

            }

        }

    }

    //detiene definitivamente el hilo (al cerrar la actividad)
    public void detener() {

        corriendo = false;

    }

    //lleva la escena a su estado inicial (t = 0) con las masas actuales
    public void reiniciar() {

        tiempo = 0;
        setCalculos(tiempo);
        actividad.cambiarEstadosEscenaPizarra();

    }

    private void setCalculos(float tiempo) {
        float m1 = AlmacenDatosRAM.m1;
        float m2 = AlmacenDatosRAM.m2;
        float m3 = AlmacenDatosRAM.m3;
        modelo.setCalculos(tiempo, m1, m2, m3);

    }

    private void actualizarFisica() {

        //en caso de que algún bloque llegue a una polea o al piso
        //se repetirá la animación (Nota 1 del taller)
        if (seLlegoAUnLimite() || tiempo > tiempo_maximo) {

            reiniciar();

        } else {

            actividad.cambiarEstadosEscenaPizarra();
        }
    }

    private boolean seLlegoAUnLimite() {

        float y1 = AlmacenDatosRAM.y1_en_metros;
        float y2 = AlmacenDatosRAM.y2_en_metros;
        float y3 = AlmacenDatosRAM.y3_en_metros;
        float yP = AlmacenDatosRAM.yP_en_metros;

        float h = 0.5f * AlmacenDatosRAM.alto_bloque_en_metros;
        float R = AlmacenDatosRAM.radio_en_metros;
        float r = AlmacenDatosRAM.radio_P_en_metros;
        float piso = AlmacenDatosRAM.y_piso_en_metros;

        //m3 contra la polea fija derecha o contra el piso
        boolean a = y3 - h < R + margen;
        boolean b = y3 + h > piso - margen;

        //gancho de la polea P (1.2 r por encima de su centro) contra la polea fija izquierda
        boolean c = yP - 1.2f * r < R + margen;

        //m1 y m2 contra la polea P
        boolean d = y1 - h < yP + r + margen;
        boolean e = y2 - h < yP + r + margen;

        //m1 y m2 contra el piso
        boolean f = y1 + h > piso - margen;
        boolean k = y2 + h > piso - margen;

        return a || b || c || d || e || f || k;
    }
}
