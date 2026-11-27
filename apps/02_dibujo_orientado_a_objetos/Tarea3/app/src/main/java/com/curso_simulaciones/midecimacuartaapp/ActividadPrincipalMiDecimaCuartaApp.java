package com.curso_simulaciones.midecimacuartaapp;

import android.app.Activity;
import android.graphics.Color;
import android.os.Bundle;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.curso_simulaciones.midecimacuartaapp.objetos_laboratorio.*;
import com.curso_simulaciones.midecimacuartaapp.vista.CR;
import com.curso_simulaciones.midecimacuartaapp.vista.Pizarra;

public class ActividadPrincipalMiDecimaCuartaApp extends Activity implements Runnable {

    private Pizarra pizarra;
    private Marciano marciano_1;
    private Selenita selenita_1;
    private Venusiano venusiano_1;
    private EstrellaFija estrella_1, estrella_2, estrella_3, estrella_4, estrella_5;
    private ObjetoEspacial[] objetos_espaciales = new ObjetoEspacial[10];

    private float aumento_1 = 1;
    private long periodo_muestreo = 50;
    private float tiempo;
    private Thread hilo;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        crearElementosGui();

        ViewGroup.LayoutParams parametro_layout_principal = new ViewGroup.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.MATCH_PARENT);

        setContentView(crearGui(), parametro_layout_principal);

        hilo = new Thread(this);
        hilo.start();
    }

    private void crearElementosGui() {
        pizarra = new Pizarra(this);
        pizarra.setBackgroundColor(Color.WHITE);
    }

    private LinearLayout crearGui() {
        LinearLayout linearPrincipal = new LinearLayout(this);
        linearPrincipal.setOrientation(LinearLayout.VERTICAL);
        linearPrincipal.setBackgroundColor(Color.BLACK);
        linearPrincipal.setWeightSum(10.0f);

        LinearLayout linearArriba = new LinearLayout(this);
        LinearLayout linearAbajo = new LinearLayout(this);
        linearAbajo.setBackgroundColor(Color.YELLOW);

        LinearLayout.LayoutParams parametrosPegadoArriba = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, 0);
        parametrosPegadoArriba.weight = 8.5f;
        parametrosPegadoArriba.setMargins(50, 50, 50, 50);
        linearPrincipal.addView(linearArriba, parametrosPegadoArriba);

        LinearLayout.LayoutParams parametrosPegadoAbajo = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, 0);
        parametrosPegadoAbajo.weight = 1.5f;
        linearPrincipal.addView(linearAbajo, parametrosPegadoAbajo);

        linearArriba.addView(pizarra);

        return linearPrincipal;
    }

    @Override
    public void run() {
        boolean ON = true;
        while (true) {
            try {
                Thread.sleep(periodo_muestreo);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }

            if (pizarra.getWidth() > 0 && ON) {
                crearObjetosConResponsividad();
                ON = false;
            }

            if (!ON) {
                tiempo = tiempo + 0.05f;
                cambiarEstadosEscenaPizarra(tiempo);
            }
        }
    }

    private void crearObjetosConResponsividad() {
        CR.anchoPizarra = pizarra.getWidth();
        CR.altoPizarra = pizarra.getHeight();
        crearObjetosLaboratorio();
    }

    private void crearObjetosLaboratorio() {
        // Estrella 1
        float x_e1 = CR.pcApxX(20);
        float y_e1 = CR.pcApxY(20);
        float r_e1 = CR.pcApxL(5);
        estrella_1 = new EstrellaFija(x_e1, y_e1, r_e1, Color.YELLOW);
        objetos_espaciales[0] = estrella_1;

        // Estrella 2
        float x_e2 = CR.pcApxX(80);
        float y_e2 = CR.pcApxY(15);
        float r_e2 = CR.pcApxL(3);
        estrella_2 = new EstrellaFija(x_e2, y_e2, r_e2, Color.BLUE);
        objetos_espaciales[1] = estrella_2;

        // Estrella 3
        float x_e3 = CR.pcApxX(50);
        float y_e3 = CR.pcApxY(10);
        float r_e3 = CR.pcApxL(4);
        estrella_3 = new EstrellaFija(x_e3, y_e3, r_e3, Color.MAGENTA);
        objetos_espaciales[2] = estrella_3;

        // Estrella 4
        float x_e4 = CR.pcApxX(10);
        float y_e4 = CR.pcApxY(80);
        float r_e4 = CR.pcApxL(6);
        estrella_4 = new EstrellaFija(x_e4, y_e4, r_e4, Color.RED);
        objetos_espaciales[3] = estrella_4;

        // Estrella 5
        float x_e5 = CR.pcApxX(90);
        float y_e5 = CR.pcApxY(90);
        float r_e5 = CR.pcApxL(2);
        estrella_5 = new EstrellaFija(x_e5, y_e5, r_e5, Color.BLACK);
        objetos_espaciales[4] = estrella_5;

        // Marciano 1
        float x_m1 = CR.pcApxX(10);
        float y_m1 = CR.pcApxY(75);
        marciano_1 = new Marciano(x_m1, y_m1);
        marciano_1.setColor(Color.GREEN); // Start Green
        objetos_espaciales[5] = marciano_1;

        // Selenita 1
        float x_s1 = CR.pcApxX(10);
        float y_s1 = CR.pcApxY(50);
        selenita_1 = new Selenita(x_s1, y_s1);
        selenita_1.setColor(Color.RED); // Set Red
        objetos_espaciales[6] = selenita_1;

        // Venusiano 1
        float x_v1 = CR.pcApxX(10);
        float y_v1 = CR.pcApxY(30);
        venusiano_1 = new Venusiano(x_v1, y_v1);
        venusiano_1.setColor(Color.BLUE); // Set Blue
        objetos_espaciales[7] = venusiano_1;

        pizarra.setEstadoEscena(objetos_espaciales);
    }

    private void cambiarEstadosEscenaPizarra(float tiempo) {
        // Marciano 1 - Parabolic
        float desplazamiento_x_1 = CR.pcApxX(5 * tiempo);
        float desplazamiento_y_1 = CR.pcApxY(-20 * tiempo + 4.9f * tiempo * tiempo);
        marciano_1.mover(desplazamiento_x_1, desplazamiento_y_1);
        aumento_1 = 1 + 0.05f * tiempo;
        marciano_1.setMagnificar(aumento_1);
        
        // Change Marciano color from Green to Red after ~1.5 seconds
        if (tiempo > 1.5f) {
            marciano_1.setColor(Color.RED);
        }

        // Selenita 1 - Horizontal + Rotation
        float desplazamiento_x_s1 = CR.pcApxX(8 * tiempo);
        selenita_1.mover(desplazamiento_x_s1, 0);
        float teta_s1 = 100 * tiempo;
        selenita_1.mover(teta_s1);

        // Venusiano 1 - Horizontal + Vertical SHM
        float desplazamiento_x_v1 = CR.pcApxX(10 * tiempo);
        float fase_en_radianes = (float) (2 * Math.PI * 0.5f * tiempo);
        float desplazamiento_y_v1 = CR.pcApxY((float) (10 * Math.sin(fase_en_radianes)));
        venusiano_1.mover(desplazamiento_x_v1, desplazamiento_y_v1);

        pizarra.postInvalidate();
    }
}
