package com.curso_simulaciones.mivigesimaquintaapp.controlador;

import android.app.Activity;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.SeekBar;
import android.widget.TextView;

import com.curso_simulaciones.mivigesimaquintaapp.datos.AlmacenDatosRAM;
import com.curso_simulaciones.mivigesimaquintaapp.vista.CR;
import com.curso_simulaciones.mivigesimaquintaapp.vista.Pizarra;
import com.curso_simulaciones.simulphysics.objetos_laboratorio.CuerpoRectangular;
import com.curso_simulaciones.simulphysics.objetos_laboratorio.Cuerda;
import com.curso_simulaciones.simulphysics.objetos_laboratorio.Masa;
import com.curso_simulaciones.simulphysics.objetos_laboratorio.ObjetoLaboratorio;
import com.curso_simulaciones.simulphysics.objetos_laboratorio.Polea;

public class ActividadControladora extends Activity {

    //rango de las masas en kg
    private static final int MASA_MINIMA = 1;
    private static final int MASA_MAXIMA = 20;

    /*
     Casos de estudio (ver documento del modelo físico):
     {m1, m2, m3} en kg
    */
    private static final int[][] CASOS = {
            {10, 5, 5},   //caso 1: m1 > m2 = m3
            {5, 10, 5},   //caso 2: m2 > m1 = m3
            {5, 5, 8},    //caso 3a: m3 > m1 = m2 con m3 < 2 m1 (m3 sube)
            {5, 5, 15},   //caso 3b: m3 > m1 = m2 con m3 > 2 m1 (m3 baja)
            {5, 5, 5},    //caso 4: m1 = m2 = m3
            {5, 5, 10}    //equilibrio: m3 = 2 m1 = 2 m2
    };
    private static final String[] NOMBRES_CASOS = {"CASO 1", "CASO 2", "CASO 3a", "CASO 3b", "CASO 4", "EQUILIBRIO"};
    private int caso_actual = -1;

    //variable tamaño de las letras basado en resolución de pantalla
    private int tamanoLetraResolucionIncluida;

    private Pizarra pizarra;
    //Objetos GUI necesarios
    private TextView text_m1, text_m2, text_m3;
    private SeekBar seek_bar_m1, seek_bar_m2, seek_bar_m3;
    private Button boton_caso, boton_empezar, boton_pausar;

    //valores de las variables (kg)
    private float m1 = 10;
    private float m2 = 5;
    private float m3 = 5;

    /*
     Geometría de la escena EN METROS (eje Y hacia abajo,
     origen a la altura de los ejes de las poleas fijas)
    */
    private final float radio_m = 0.08f;          //poleas fijas
    private final float radio_P_m = 0.06f;        //polea móvil P
    private final float ancho_bloque_m = 0.09f;
    private final float alto_bloque_m = 0.12f;
    private final float x_polea_derecha_m = 0.60f;//la polea izquierda está en x = 0
    private final float y_piso_m = 1.56f;
    private final float grosor_piso_m = 0.12f;
    private final float borde_izquierdo_escena_m = -0.24f;
    private final float ancho_escena_m = 1.16f;

    //posiciones iniciales (m)
    private final float yiP_m = 0.60f;
    private final float yi3_m = 0.60f;
    private final float yi1_m = 0.84f;
    private final float yi2_m = 1.00f;

    //valores en pixeles
    private float radio, radio_P, ancho_bloque, alto_bloque;
    private float xP, x1, x2, x3;

    private Masa masa_1, masa_2, masa_3;
    private Polea polea_izquierda, polea_derecha, polea_P;
    private CuerpoRectangular torre, piso;
    private Cuerda cuerda_superior, cuerda_A_izquierda, cuerda_A_derecha, cuerda_B_1, cuerda_B_2;

    private ObjetoLaboratorio[] objetos = new ObjetoLaboratorio[20];

    //hilo responsable de controlar la animación
    private HiloAnimacion hilo;

    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        gestionarResolucion();

        //para crear elementos de la GUI
        crearElementosGUI();

        //para informar cómo se debe pegar el adminitrador de
        //diseño obtenido con el método GUI
        ViewGroup.LayoutParams parametro_layout_principal = new ViewGroup.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT);

        //pegar el contenedor con la GUI
        this.setContentView(crearGUI(), parametro_layout_principal);

        //hilo que administra los cálculos
        hilo = new HiloAnimacion(this);
        actualizarValoresIniciales();
        hilo.start();

        //para administrar los eventos
        eventos();

    }//fin onCreate

    /*Método auxiliar para asuntos de resolución*/
    private void gestionarResolucion() {

        tamanoLetraResolucionIncluida = (int) (0.7f * AlmacenDatosRAM.tamanoLetraResolucionIncluida);
        /*
        Según el diseño de la GUI se puede anticipar cuál es la
        dimensión de la pizarra. En este caso es el 80% del ancho
        de la pantalla y el 100% del alto de la misma
        El cálculo del alto y el ancho de la pantalla
        se hizo en la clase principal con el móvil
        en portrait y aquí estamos en posición lanscape.
        Por tanto troquemos alto por ancho y viceversa
        */
        CR.anchoPizarra = 0.80f * AlmacenDatosRAM.alto_pantalla;
        CR.altoPizarra = AlmacenDatosRAM.ancho_pantalla;

        //100 % del alto de la pizarra equivale a 2 m (Figura 12B)
        AlmacenDatosRAM.factorConversion_metroApixel = CR.pcApxY(100f) / 2f;
        AlmacenDatosRAM.factorConversion_pixelAmetro = 2f / CR.pcApxY(100f);

    }

    private TextView crearTexto(String texto) {

        TextView text = new TextView(this);
        text.setTextSize(TypedValue.COMPLEX_UNIT_SP, tamanoLetraResolucionIncluida);
        text.setGravity(Gravity.CENTER);
        text.setTextColor(Color.BLACK);
        text.setText(texto);
        return text;

    }

    private SeekBar crearSeekBar(float masa) {

        SeekBar seek_bar = new SeekBar(this);
        seek_bar.setMax(MASA_MAXIMA - MASA_MINIMA);
        seek_bar.setProgress((int) masa - MASA_MINIMA);
        seek_bar.setScaleY(0.6f);
        return seek_bar;

    }

    private Button crearBoton(String texto) {

        Button boton = new Button(this);
        boton.setTextSize(TypedValue.COMPLEX_UNIT_SP, tamanoLetraResolucionIncluida);
        boton.setText(texto);
        boton.setAllCaps(false);
        boton.getBackground().setColorFilter(Color.rgb(220, 156, 80), PorterDuff.Mode.MULTIPLY);
        return boton;

    }

    /*método responsable de la creación de los elementos de la GUI*/
    private void crearElementosGUI() {

        text_m1 = crearTexto("");
        text_m2 = crearTexto("");
        text_m3 = crearTexto("");

        seek_bar_m1 = crearSeekBar(m1);
        seek_bar_m2 = crearSeekBar(m2);
        seek_bar_m3 = crearSeekBar(m3);

        boton_caso = crearBoton("CASOS");
        boton_empezar = crearBoton("EMPEZAR");
        boton_pausar = crearBoton("PAUSAR");
        boton_pausar.setEnabled(false);

        actualizarTextosMasas();

        //crear pizarra sabiendo de antemano sus dimensiones
        pizarra = new Pizarra(this);
        pizarra.setBackgroundColor(Color.WHITE);

        /*
         El origen de coordenadas se ubica a la altura de los ejes de
         las poleas fijas (12 % del alto) y horizontalmente de modo que
         la escena quede centrada a la derecha del panel de valores.
        */
        float f = AlmacenDatosRAM.factorConversion_metroApixel;
        float fin_panel = CR.pcApxX(2f) + CR.pcApxL(36f);
        float espacio_libre = CR.anchoPizarra - fin_panel - ancho_escena_m * f;
        float origen_x = fin_panel + Math.max(0, 0.5f * espacio_libre) - borde_izquierdo_escena_m * f;
        pizarra.setSistemaCoordenadas(origen_x, CR.pcApxY(12f), 1, 1);

        crearObjetosLaboratorio();

    }//fin crearElementosGUI

    /*método responsable de administrar el diseño de la GUI*/
    private LinearLayout crearGUI() {

        //el linear principal
        LinearLayout linear_principal = new LinearLayout(this);
        linear_principal.setOrientation(LinearLayout.HORIZONTAL);
        linear_principal.setWeightSum(10.0f);

        //linear secudario izquierda
        LinearLayout linear_izquierda = new LinearLayout(this);
        linear_izquierda.setWeightSum(1.0f);

        //linear secudario derecha (controles)
        LinearLayout linear_derecha = new LinearLayout(this);
        linear_derecha.setBackgroundColor(Color.rgb(90, 210, 90));
        linear_derecha.setWeightSum(9.0f);

        //pegar estos secundarios al princial
        LinearLayout.LayoutParams parametros_pegado_izquierdo = new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.MATCH_PARENT);
        //ocupará el 80% de linear_principal
        parametros_pegado_izquierdo.weight = 8.0f;
        linear_principal.addView(linear_izquierda, parametros_pegado_izquierdo);

        LinearLayout.LayoutParams parametros_pegado_derecho = new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.MATCH_PARENT);
        //ocupará el 20% de linear_principal
        parametros_pegado_derecho.weight = 2.0f;
        linear_principal.addView(linear_derecha, parametros_pegado_derecho);

        //pegar componentes a linear_derecha (verticalmente)
        linear_derecha.setOrientation(LinearLayout.VERTICAL);
        LinearLayout.LayoutParams parametros_pegado_componentes = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, 0);
        parametros_pegado_componentes.setMargins(5, 5, 5, 5);
        parametros_pegado_componentes.weight = 1.0f;

        linear_derecha.addView(text_m1, parametros_pegado_componentes);
        linear_derecha.addView(seek_bar_m1, parametros_pegado_componentes);
        linear_derecha.addView(text_m2, parametros_pegado_componentes);
        linear_derecha.addView(seek_bar_m2, parametros_pegado_componentes);
        linear_derecha.addView(text_m3, parametros_pegado_componentes);
        linear_derecha.addView(seek_bar_m3, parametros_pegado_componentes);
        linear_derecha.addView(boton_caso, parametros_pegado_componentes);
        linear_derecha.addView(boton_empezar, parametros_pegado_componentes);
        linear_derecha.addView(boton_pausar, parametros_pegado_componentes);

        //pegar la pizarra al linear izquierdo
        linear_izquierda.setOrientation(LinearLayout.VERTICAL);
        linear_izquierda.addView(pizarra);

        return linear_principal;
    }//fin gui

    private void habilitarControles(boolean habilitar) {

        seek_bar_m1.setEnabled(habilitar);
        seek_bar_m2.setEnabled(habilitar);
        seek_bar_m3.setEnabled(habilitar);
        boton_caso.setEnabled(habilitar);

    }

    private void eventos() {

        //evento botones
        boton_empezar.setOnClickListener(new View.OnClickListener() {

            public void onClick(View v) {

                if (boton_empezar.getText().toString().equals("EMPEZAR")) {

                    hilo.pausa = false;
                    habilitarControles(false);
                    boton_empezar.setText("NUEVO");
                    boton_pausar.setText("PAUSAR");
                    boton_pausar.setEnabled(true);

                } else {

                    hilo.pausa = true;
                    habilitarControles(true);
                    boton_empezar.setText("EMPEZAR");
                    boton_pausar.setText("PAUSAR");
                    boton_pausar.setEnabled(false);
                    //volver al estado inicial
                    hilo.reiniciar();

                }

            }

        });

        boton_pausar.setOnClickListener(new View.OnClickListener() {

            public void onClick(View v) {

                if (boton_pausar.getText().toString().equals("PAUSAR")) {

                    boton_pausar.setText("CONTINUAR");
                    hilo.pausa = true;

                } else {

                    boton_pausar.setText("PAUSAR");
                    hilo.pausa = false;

                }

            }

        });

        //recorre los casos de estudio
        boton_caso.setOnClickListener(new View.OnClickListener() {

            public void onClick(View v) {

                caso_actual = (caso_actual + 1) % CASOS.length;
                boton_caso.setText(NOMBRES_CASOS[caso_actual]);
                //al cambiar el progreso se dispara el evento de cada seekbar
                seek_bar_m1.setProgress(CASOS[caso_actual][0] - MASA_MINIMA);
                seek_bar_m2.setProgress(CASOS[caso_actual][1] - MASA_MINIMA);
                seek_bar_m3.setProgress(CASOS[caso_actual][2] - MASA_MINIMA);

            }

        });

        //eventos seekbar (un solo oyente para las tres)
        SeekBar.OnSeekBarChangeListener oyente = new SeekBar.OnSeekBarChangeListener() {

            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {

                float masa = MASA_MINIMA + progress;
                if (seekBar == seek_bar_m1) {
                    m1 = masa;
                } else if (seekBar == seek_bar_m2) {
                    m2 = masa;
                } else {
                    m3 = masa;
                }
                if (fromUser) {
                    boton_caso.setText("CASOS");
                }
                actualizarValoresIniciales();

            }

            public void onStartTrackingTouch(SeekBar seekBar) {
            }

            public void onStopTrackingTouch(SeekBar seekBar) {
            }

        };

        seek_bar_m1.setOnSeekBarChangeListener(oyente);
        seek_bar_m2.setOnSeekBarChangeListener(oyente);
        seek_bar_m3.setOnSeekBarChangeListener(oyente);
    }

    private void actualizarTextosMasas() {

        String rango = "\n(" + MASA_MINIMA + " a " + MASA_MAXIMA + " kg)";
        text_m1.setText("MASA m1 = " + (int) m1 + " kg" + rango);
        text_m2.setText("MASA m2 = " + (int) m2 + " kg" + rango);
        text_m3.setText("MASA m3 = " + (int) m3 + " kg" + rango);

    }

    /*
     Crea los objetos de laboratorio en su estado inicial.
     Las dimensiones se definen en metros y se convierten a pixeles
     con el factor 100 % del alto = 2 m.
    */
    private void crearObjetosLaboratorio() {

        float f = AlmacenDatosRAM.factorConversion_metroApixel;
        float grosor = CR.pcApxL(0.5f);
        int color_cuerda = Color.rgb(200, 0, 40);

        //dimensiones en pixeles
        radio = f * radio_m;
        radio_P = f * radio_P_m;
        ancho_bloque = f * ancho_bloque_m;
        alto_bloque = f * alto_bloque_m;

        AlmacenDatosRAM.radio = radio;
        AlmacenDatosRAM.radio_P = radio_P;
        AlmacenDatosRAM.radio_en_metros = radio_m;
        AlmacenDatosRAM.radio_P_en_metros = radio_P_m;
        AlmacenDatosRAM.alto_bloque_en_metros = alto_bloque_m;
        AlmacenDatosRAM.y_piso_en_metros = y_piso_m;

        //centros de las poleas fijas
        float xL = 0;
        float xR = f * x_polea_derecha_m;

        //abscisas: la cuerda A baja vertical desde el borde izquierdo de la polea izquierda
        xP = xL - radio;
        x1 = xP - radio_P;
        x2 = xP + radio_P;
        x3 = xR + radio;

        AlmacenDatosRAM.xP_en_pixeles = xP;
        AlmacenDatosRAM.x1_en_pixeles = x1;
        AlmacenDatosRAM.x2_en_pixeles = x2;
        AlmacenDatosRAM.x3_en_pixeles = x3;

        //posiciones iniciales
        AlmacenDatosRAM.yi1_en_metros = yi1_m;
        AlmacenDatosRAM.yi2_en_metros = yi2_m;
        AlmacenDatosRAM.yi3_en_metros = yi3_m;
        AlmacenDatosRAM.yiP_en_metros = yiP_m;
        AlmacenDatosRAM.yi1_en_pixeles = f * yi1_m;
        AlmacenDatosRAM.yi2_en_pixeles = f * yi2_m;
        AlmacenDatosRAM.yi3_en_pixeles = f * yi3_m;
        AlmacenDatosRAM.yiP_en_pixeles = f * yiP_m;

        float y1 = AlmacenDatosRAM.yi1_en_pixeles;
        float y2 = AlmacenDatosRAM.yi2_en_pixeles;
        float y3 = AlmacenDatosRAM.yi3_en_pixeles;
        float yP = AlmacenDatosRAM.yiP_en_pixeles;
        float y_piso = f * y_piso_m;

        //torre amarilla que sostiene las poleas fijas
        float borde_torre = f * 0.05f;
        torre = new CuerpoRectangular(0.5f * (xL + xR), 0.5f * y_piso, xR - xL - 2 * borde_torre, y_piso);
        torre.setColor(Color.rgb(247, 208, 22));
        objetos[0] = torre;

        //piso
        float x_izq_piso = f * borde_izquierdo_escena_m;
        float x_der_piso = x3 + f * 0.10f;
        piso = new CuerpoRectangular(0.5f * (x_izq_piso + x_der_piso), y_piso + 0.5f * f * grosor_piso_m,
                x_der_piso - x_izq_piso, f * grosor_piso_m);
        piso.setColor(Color.BLACK);
        objetos[1] = piso;

        //cuerdas
        //cuerda A: tramo horizontal superior entre poleas fijas
        cuerda_superior = new Cuerda(xL, -radio, xR, -radio);
        //cuerda A: tramo izquierdo, hasta el gancho de P
        cuerda_A_izquierda = new Cuerda(xL - radio, 0, xP, yP - 1.2f * radio_P);
        //cuerda A: tramo derecho, hasta m3
        cuerda_A_derecha = new Cuerda(xR + radio, 0, x3, y3 - 0.5f * alto_bloque);
        //cuerda B: de P a m1 y de P a m2
        cuerda_B_1 = new Cuerda(x1, yP, x1, y1 - 0.5f * alto_bloque);
        cuerda_B_2 = new Cuerda(x2, yP, x2, y2 - 0.5f * alto_bloque);

        Cuerda[] cuerdas = {cuerda_superior, cuerda_A_izquierda, cuerda_A_derecha, cuerda_B_1, cuerda_B_2};
        for (int i = 0; i < cuerdas.length; i++) {
            cuerdas[i].setColor(color_cuerda);
            cuerdas[i].setGrosorLinea(grosor);
            objetos[2 + i] = cuerdas[i];
        }

        //poleas fijas (azules), con soporte hacia la torre
        polea_izquierda = new Polea(xL, 0, radio);
        polea_izquierda.setColor(Color.BLUE);
        polea_izquierda.setGrosorLinea(grosor);
        polea_izquierda.setSoportePolea(true);
        objetos[7] = polea_izquierda;

        polea_derecha = new Polea(xR, 0, radio);
        polea_derecha.setColor(Color.BLUE);
        polea_derecha.setGrosorLinea(grosor);
        polea_derecha.setSoportePolea(true);
        objetos[8] = polea_derecha;

        //polea móvil P (verde), con gancho hacia arriba
        polea_P = new Polea(xP, yP, radio_P);
        polea_P.setColor(Color.rgb(0, 140, 0));
        polea_P.setGrosorLinea(grosor);
        polea_P.setSoportePolea(true);
        polea_P.rotarEje(180);
        objetos[9] = polea_P;

        //masas
        masa_1 = crearMasa(x1, y1, "m1");
        objetos[10] = masa_1;
        masa_2 = crearMasa(x2, y2, "m2");
        objetos[11] = masa_2;
        masa_3 = crearMasa(x3, y3, "m3");
        objetos[12] = masa_3;

        //eje Y graduado (lo dibuja la pizarra)
        pizarra.setEjeY(x3 + f * 0.14f, y_piso, f);

        //desplegar la escena inicial
        pizarra.setEstadoEscena(objetos);

    }

    private Masa crearMasa(float x, float y, String marca) {

        Masa masa = new Masa(x, y, ancho_bloque, alto_bloque);
        masa.setColor(Color.rgb(40, 40, 40));
        masa.setColorMarca(Color.WHITE);
        masa.setMarca(marca);
        return masa;

    }

    /*
     Cambia el estado de la escena con los valores calculados
     por ModeloFisico y almacenados en AlmacenDatosRAM
    */
    public void cambiarEstadosEscenaPizarra() {

        float d1 = AlmacenDatosRAM.desplazamiento_m1_en_pixeles;
        float d2 = AlmacenDatosRAM.desplazamiento_m2_en_pixeles;
        float d3 = AlmacenDatosRAM.desplazamiento_m3_en_pixeles;
        float dP = AlmacenDatosRAM.desplazamiento_P_en_pixeles;

        float y1 = AlmacenDatosRAM.y1_en_pixeles;
        float y2 = AlmacenDatosRAM.y2_en_pixeles;
        float y3 = AlmacenDatosRAM.y3_en_pixeles;
        float yP = AlmacenDatosRAM.yP_en_pixeles;

        //poleas fijas: sólo rotan
        polea_izquierda.mover(AlmacenDatosRAM.teta_fijas);
        polea_derecha.mover(AlmacenDatosRAM.teta_fijas);

        //polea P: se traslada y rota
        polea_P.mover(0, dP, AlmacenDatosRAM.teta_P);

        //masas: sólo se trasladan
        masa_1.mover(0, d1);
        masa_2.mover(0, d2);
        masa_3.mover(0, d3);

        //cuerdas
        cuerda_A_izquierda.setPosicionFinal(xP, yP - 1.2f * radio_P);
        cuerda_A_derecha.setPosicionFinal(x3, y3 - 0.5f * alto_bloque);
        cuerda_B_1.setPosicionInicial(x1, yP);
        cuerda_B_1.setPosicionFinal(x1, y1 - 0.5f * alto_bloque);
        cuerda_B_2.setPosicionInicial(x2, yP);
        cuerda_B_2.setPosicionFinal(x2, y2 - 0.5f * alto_bloque);

    }

    private void actualizarValoresIniciales() {

        AlmacenDatosRAM.m1 = m1;
        AlmacenDatosRAM.m2 = m2;
        AlmacenDatosRAM.m3 = m3;

        actualizarTextosMasas();

        //recalcula aceleraciones y tensiones y lleva la escena a t = 0
        if (hilo != null)
            hilo.reiniciar();

    }

    @Override
    protected void onPause() {
        super.onPause();
        //congelar la animación si la app pasa a segundo plano
        if (hilo != null && !hilo.pausa) {
            hilo.pausa = true;
            boton_pausar.setText("CONTINUAR");
        }
    }

    @Override
    protected void onDestroy() {
        if (hilo != null)
            hilo.detener();
        super.onDestroy();
    }
}
