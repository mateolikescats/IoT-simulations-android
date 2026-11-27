package com.curso_simulaciones.miexamenpracticoapp.controlador;

import android.app.Activity;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.SeekBar;
import android.widget.TextView;

import com.curso_simulaciones.miexamenpracticoapp.datos.AlmacenDatosRAM;
import com.curso_simulaciones.miexamenpracticoapp.objetos.Rodillo;
import com.curso_simulaciones.miexamenpracticoapp.vista.CR;
import com.curso_simulaciones.miexamenpracticoapp.vista.Pizarra;
import com.curso_simulaciones.simulphysics.objetos_laboratorio.CuerpoRectangular;
import com.curso_simulaciones.simulphysics.objetos_laboratorio.Marca;
import com.curso_simulaciones.simulphysics.objetos_laboratorio.ObjetoLaboratorio;

public class ActividadControladora extends Activity {

    //variable tamaño de las letras basado en resolución de pantalla
    private int tamanoLetraResolucionIncluida;

    //Objetos GUI necesarios
    private TextView textFrecuencia;
    private SeekBar seekBarFrecuencia;
    private Button botonEmpezar, botonPausar;
    private Pizarra pizarra;

    //los tres rodillos
    private Rodillo rodillo_1, rodillo_2, rodillo_3;

    //piso sobre el que rueda el rodillo 3
    private CuerpoRectangular piso;

    private Marca marca_1, marca_2, marca_3;

    //colección de los objetos
    private ObjetoLaboratorio[] objetos = new ObjetoLaboratorio[10];

    /*Hilo responsable de la animación
     El trabajo de animación es mejor manejarlo en hilo
     aparte para evitar bloqueos de la aplicación
     debido al manejo simultáneo de la GUI con la Acivity
    */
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

        //hilo que administrador los cálculos
        hilo = new HiloAnimacion(this);
        hilo.start();

        //para administrar los eventos
        eventos();

    }//fin onCreate

    /*Método auxiliar para asuntos de resolución*/
    private void gestionarResolucion() {

        //independencia de la resolución de la pantalla
        DisplayMetrics displayMetrics = this.getApplicationContext().getResources().getDisplayMetrics();
        int alto = displayMetrics.heightPixels;
        int ancho = displayMetrics.widthPixels;

        /*
        La actividad está en posición landscape: el lado mayor
        de la pantalla es el ancho y el menor es el alto. Se toman
        así para no depender del momento en que se haga la rotación
        */
        int lado_mayor = Math.max(alto, ancho);
        int lado_menor = Math.min(alto, ancho);

        //guardar en almacen ancho y alto de pantalla (en landscape)
        AlmacenDatosRAM.ancho_pantalla = lado_mayor;
        AlmacenDatosRAM.alto_pantalla = lado_menor;

        //una estimación de un buen tamaño de letra
        int tamanoLetra = lado_menor / 20;
        //tamano de letra para usar acomodado a la resolución de pantalla
        AlmacenDatosRAM.tamanoLetraResolucionIncluida = (int) (tamanoLetra / displayMetrics.scaledDensity);
        tamanoLetraResolucionIncluida = (int) (0.6f * AlmacenDatosRAM.tamanoLetraResolucionIncluida);

        /*
        Según el diseño de la GUI se puede anticipar cuál es la
        dimensión de la pizarra. En este caso es el 85% del ancho
        de la pantalla y el 100% del alto de la misma
        */
        CR.anchoPizarra = 0.85f * AlmacenDatosRAM.ancho_pantalla;
        CR.altoPizarra = AlmacenDatosRAM.alto_pantalla;

    }

    /*método responsable de la creación de los elementos de la GUI*/
    private void crearElementosGUI() {

        textFrecuencia = new TextView(this);
        textFrecuencia.setTextSize(TypedValue.COMPLEX_UNIT_SP, tamanoLetraResolucionIncluida);
        textFrecuencia.setGravity(Gravity.CENTER);
        textFrecuencia.setTextColor(Color.BLACK);
        textFrecuencia.setText("FRECUENCIA \n 0.05 a 1.00 Hz");//con salto de línea

        seekBarFrecuencia = new SeekBar(this);
        seekBarFrecuencia.setMax(19);
        seekBarFrecuencia.setProgress(4);//frecuencia inicial 0.25 Hz
        seekBarFrecuencia.setScaleY(0.5f);
        AlmacenDatosRAM.frecuencia = 0.05f * (seekBarFrecuencia.getProgress() + 1);

        botonEmpezar = new Button(this);
        botonEmpezar.setTextSize(TypedValue.COMPLEX_UNIT_SP, tamanoLetraResolucionIncluida);
        botonEmpezar.setText("EMPEZAR");
        botonEmpezar.getBackground().setColorFilter(Color.argb(180, 250, 170, 50), PorterDuff.Mode.MULTIPLY);

        botonPausar = new Button(this);
        botonPausar.setTextSize(TypedValue.COMPLEX_UNIT_SP, tamanoLetraResolucionIncluida);
        botonPausar.setText("PAUSAR");
        botonPausar.getBackground().setColorFilter(Color.argb(180, 250, 170, 50), PorterDuff.Mode.MULTIPLY);
        botonPausar.setEnabled(false);

        //creación del objeto Pizarra
        pizarra = new Pizarra(this);
        //color del tablero
        pizarra.setBackgroundColor(Color.WHITE);
        //origen en la esquina superior izquierda, eje y hacia abajo
        pizarra.setSistemaCoordenadas(0, 0, 1, 1);

        crearObjetosLaboratorio();

    }

    /*método responsable de administrar el diseño de la GUI*/
    private LinearLayout crearGUI() {

        LinearLayout linearPrincipal = new LinearLayout(this);
        linearPrincipal.setOrientation(LinearLayout.HORIZONTAL);
        linearPrincipal.setBackgroundColor(Color.BLACK);
        linearPrincipal.setWeightSum(10.0f);

        //linear secudario izquierda
        LinearLayout linearIzquierda = new LinearLayout(this);

        //linear secudario derecha
        LinearLayout linearDerecha = new LinearLayout(this);
        linearDerecha.setOrientation(LinearLayout.VERTICAL);
        linearDerecha.setBackgroundColor(Color.YELLOW);
        linearDerecha.setWeightSum(6.0f);

        //pegar estos secundarios al principal
        LinearLayout.LayoutParams parametrosPegadoIzquierda = new LinearLayout.LayoutParams(0, android.view.ViewGroup.LayoutParams.MATCH_PARENT);
        parametrosPegadoIzquierda.setMargins(0, 5, 0, 5);
        //ocupará el 85% de linear_principal
        parametrosPegadoIzquierda.weight = 8.5f;
        linearPrincipal.addView(linearIzquierda, parametrosPegadoIzquierda);

        //pegar la pizarra al linearIzquierdo
        linearIzquierda.addView(pizarra);

        //pegar estos secundarios al princial
        LinearLayout.LayoutParams parametrosPegadoDerecha = new LinearLayout.LayoutParams(0, android.view.ViewGroup.LayoutParams.MATCH_PARENT);
        parametrosPegadoDerecha.setMargins(0, 5, 0, 5);
        //ocupará el 15% de linear_principal
        parametrosPegadoDerecha.weight = 1.5f;
        linearPrincipal.addView(linearDerecha, parametrosPegadoDerecha);

        //pegar componentes a linearDerecha
        LinearLayout.LayoutParams parametrosPegadoComponentes = new LinearLayout.LayoutParams(android.view.ViewGroup.LayoutParams.MATCH_PARENT, 0);
        parametrosPegadoComponentes.setMargins(5, 5, 5, 5);
        parametrosPegadoComponentes.weight = 1.0f;

        linearDerecha.addView(textFrecuencia, parametrosPegadoComponentes);
        linearDerecha.addView(seekBarFrecuencia, parametrosPegadoComponentes);
        linearDerecha.addView(botonEmpezar, parametrosPegadoComponentes);
        linearDerecha.addView(botonPausar, parametrosPegadoComponentes);

        return linearPrincipal;

    }//fin gui

    private void eventos() {

        //evento botones
        botonEmpezar.setOnClickListener(new View.OnClickListener() {

            public void onClick(View v) {

                if (botonEmpezar.getText() == "EMPEZAR") {

                    hilo.tiempo = 0;
                    hilo.pausa = false;
                    botonEmpezar.setText("NUEVO");
                    seekBarFrecuencia.setEnabled(false);
                    botonPausar.setEnabled(true);
                    botonPausar.setText("PAUSAR");

                } else {

                    hilo.pausa = true;
                    botonEmpezar.setText("EMPEZAR");
                    seekBarFrecuencia.setEnabled(true);
                    botonPausar.setEnabled(false);
                    estadoInicial();

                }
            }

        });

        //evento del boton pausar
        botonPausar.setOnClickListener(new View.OnClickListener() {

            public void onClick(View v) {

                if (botonPausar.getText() == "PAUSAR") {

                    botonPausar.setText("CONTINUAR");
                    hilo.pausa = true;

                } else {

                    botonPausar.setText("PAUSAR");
                    hilo.pausa = false;

                }

            }

        });

        // seek_bar_frecuencia
        seekBarFrecuencia.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {

            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {

                //0.05 Hz será el valor mínimo y 1.00 Hz el máximo
                AlmacenDatosRAM.frecuencia = 0.05f * (progress + 1);

            }

            public void onStartTrackingTouch(SeekBar seekBar) {

            }

            public void onStopTrackingTouch(SeekBar seekBar) {

            }

        });

    }

    /*
    Crea los objetos con su estado inicial
    -X esta en porcentaje del ancho del canvas
    -Y está en porcentaje del alto del canvas
    -Cualquier otra dimensión está en porcentaje del menor
     entre el alto y el ancho del canvas
    */
    private void crearObjetosLaboratorio() {

        //radios diferentes para cada rodillo
        float radio_1 = CR.pcApxL(13f);
        float radio_2 = CR.pcApxL(8f);
        float radio_3 = CR.pcApxL(10f);
        AlmacenDatosRAM.radio_1 = radio_1;
        AlmacenDatosRAM.radio_2 = radio_2;
        AlmacenDatosRAM.radio_3 = radio_3;

        //amplitudes de las traslaciones
        AlmacenDatosRAM.amplitud_2 = CR.pcApxX(22f);
        AlmacenDatosRAM.amplitud_3 = CR.pcApxX(25f);

        //rodillo 1: sólo rota
        rodillo_1 = new Rodillo(CR.pcApxX(15f), CR.pcApxY(50f), radio_1);
        rodillo_1.setColor(Color.rgb(230, 60, 40));
        rodillo_1.setColorInterior(Color.YELLOW);
        objetos[0] = rodillo_1;

        //rodillo 2: sólo se traslada
        rodillo_2 = new Rodillo(CR.pcApxX(60f), CR.pcApxY(38f), radio_2);
        rodillo_2.setColor(Color.rgb(40, 90, 220));
        rodillo_2.setColorInterior(Color.rgb(150, 220, 255));
        objetos[1] = rodillo_2;

        //piso sobre el que rueda el rodillo 3
        piso = new CuerpoRectangular(CR.pcApxX(60f), CR.pcApxY(76f) + radio_3 + CR.pcApxL(1f), CR.pcApxX(70f), CR.pcApxL(2f));
        piso.setColor(Color.GRAY);
        objetos[2] = piso;

        //rodillo 3: se traslada y rota (rueda sin deslizar)
        rodillo_3 = new Rodillo(CR.pcApxX(60f), CR.pcApxY(76f), radio_3);
        rodillo_3.setColor(Color.rgb(30, 150, 60));
        rodillo_3.setColorInterior(Color.rgb(255, 160, 0));
        objetos[3] = rodillo_3;

        //marcas
        marca_1 = new Marca("Rodillo 1: rota", CR.pcApxX(4f), CR.pcApxY(72f));
        marca_1.setColor(Color.BLACK);
        marca_1.setTamano(CR.pcApxL(3f));
        objetos[4] = marca_1;

        marca_2 = new Marca("Rodillo 2: traslada", CR.pcApxX(50f), CR.pcApxY(54f));
        marca_2.setColor(Color.BLACK);
        marca_2.setTamano(CR.pcApxL(3f));
        objetos[5] = marca_2;

        marca_3 = new Marca("Rodillo 3: traslada y rota", CR.pcApxX(45f), CR.pcApxY(63f));
        marca_3.setColor(Color.BLACK);
        marca_3.setTamano(CR.pcApxL(3f));
        objetos[6] = marca_3;

        //estado inicial de la escena
        pizarra.setEstadoEscena(objetos);

    }

    /*
     Cambia el estado de movimiento de los rodillos.
     Aquí se aprecia el comportamiento polimórfico del
     método mover de la clase Rodillo
    */
    public void cambiarEstadosEscenaPizarra() {

        //mover: rotar
        rodillo_1.mover(AlmacenDatosRAM.teta_1);

        //mover: trasladar
        rodillo_2.mover(AlmacenDatosRAM.desplazamiento_2_en_pixeles, 0);

        //mover: trasladar y rotar
        rodillo_3.mover(AlmacenDatosRAM.desplazamiento_3_en_pixeles, 0, AlmacenDatosRAM.teta_3);

    }

    private void estadoInicial() {

        AlmacenDatosRAM.tiempo = 0;
        AlmacenDatosRAM.teta_1 = 0;
        AlmacenDatosRAM.desplazamiento_2_en_pixeles = 0;
        AlmacenDatosRAM.desplazamiento_3_en_pixeles = 0;
        AlmacenDatosRAM.teta_3 = 0;

        cambiarEstadosEscenaPizarra();

    }

    @Override
    protected void onDestroy() {
        //detener el hilo de la animación
        hilo.detener();
        estadoInicial();
        super.onDestroy();
    }
}
