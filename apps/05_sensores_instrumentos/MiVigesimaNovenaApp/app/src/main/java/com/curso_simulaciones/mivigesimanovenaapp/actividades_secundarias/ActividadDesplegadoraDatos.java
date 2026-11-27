package com.curso_simulaciones.mivigesimanovenaapp.actividades_secundarias;

import android.app.Activity;
import android.graphics.Color;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;

import com.curso_simulaciones.mivigesimanovenaapp.R;
import com.curso_simulaciones.mivigesimanovenaapp.datos.AlmacenDatosRAM;
import com.curso_simulaciones.mivigesimanovenaapp.utilidades.Boton;
import com.curso_simulaciones.mivigesimanovenaapp.utilidades.Gaussimetro;
import com.curso_simulaciones.mivigesimanovenaapp.utilidades.Graficador;

public class ActividadDesplegadoraDatos extends Activity {


    private Boton bx, by, bz, b;

    private Gaussimetro gaussimetro;
    public Graficador graficador;

    /*Hilo responsable de la animación
     El trabajo de animación es mejor manejarlo en hilo
     aparte para evitar bloqueos de la aplicación
     debido al manejo simultáneo de la GUI con la Acivity
    */
    private HiloAnimacion hilo;


    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        //para crear elementos de la GUI
        crearElementosGUI();

        /*
        Para informar cómo se debe pegar el administrador de
        diseño LinearLayout obtenido con el método crearGui()
        */
        ViewGroup.LayoutParams parametro_layout_principal = new ViewGroup.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT);


        //pegar el contenedor con la GUI
        this.setContentView(crearGUI(), parametro_layout_principal);


        eventos();

        iniciarHilo();

    }//fin del método onCreate

    private void crearElementosGUI() {


        //botones
        bx = new Boton(this);
        bx.setImagen(R.drawable.bx);
        by = new Boton(this);
        by.setImagen(R.drawable.by);
        bz = new Boton(this);
        bz.setImagen(R.drawable.bz);
        b = new Boton(this);
        b.setImagen(R.drawable.b);

        //gauge personal
        gaussimetro = new Gaussimetro(this);

        //graficador
        graficador = new Graficador(this);
        //se está muestreando cada medio segundo (500 ms)
        graficador.setTituloEjeX("Tiempo (s)");
        graficador.setTituloEjeY("Campo Bx (µT)");
        graficador.setGrosorLinea(2f);
        graficador.setColorLinea(Color.CYAN);
        graficador.setColorValores(Color.YELLOW);
        graficador.setColorMarcadores(Color.GREEN);
        graficador.setColorFondo(Color.BLACK);
        graficador.setColorTextoEjes(Color.WHITE);

    }


    /*método responsable de administrar el diseño de la GUI*/
    private LinearLayout crearGUI() {


        LinearLayout linear_layout_principal = new LinearLayout(this);
        linear_layout_principal.setOrientation(LinearLayout.HORIZONTAL);
        linear_layout_principal.setGravity(Gravity.FILL);
        linear_layout_principal.setBackgroundColor(Color.WHITE);
        linear_layout_principal.setPadding(20, 20, 20, 20);
        linear_layout_principal.setWeightSum(10);


        //LinearLayout primera columna (50 %): gauge personal
        LinearLayout linear_layout_primera_columna = new LinearLayout(this);
        linear_layout_primera_columna.setOrientation(LinearLayout.HORIZONTAL);
        linear_layout_primera_columna.setGravity(Gravity.FILL);
        linear_layout_primera_columna.setBackgroundColor(Color.rgb(245, 245, 245));
        LinearLayout.LayoutParams parametros_primera_columna = new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.MATCH_PARENT);
        parametros_primera_columna.weight = 5.0f;
        parametros_primera_columna.setMargins(10, 10, 5, 10);
        linear_layout_primera_columna.setLayoutParams(parametros_primera_columna);


        //LinearLayout segunda columna (40 %): gráfica
        LinearLayout linear_layout_segunda_columna = new LinearLayout(this);
        linear_layout_segunda_columna.setOrientation(LinearLayout.HORIZONTAL);
        linear_layout_segunda_columna.setGravity(Gravity.FILL);
        linear_layout_segunda_columna.setBackgroundColor(Color.rgb(245, 245, 245));
        linear_layout_segunda_columna.setWeightSum(1.0f);
        LinearLayout.LayoutParams parametros_segunda_columna = new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.MATCH_PARENT);
        parametros_segunda_columna.weight = 4.0f;
        parametros_segunda_columna.setMargins(5, 10, 5, 10);
        linear_layout_segunda_columna.setLayoutParams(parametros_segunda_columna);

        //LinearLayout tercera columna (10 %): botones
        LinearLayout linear_layout_tercera_columna = new LinearLayout(this);
        linear_layout_tercera_columna.setOrientation(LinearLayout.VERTICAL);
        linear_layout_tercera_columna.setGravity(Gravity.FILL);
        linear_layout_tercera_columna.setBackgroundColor(Color.rgb(245, 245, 245));
        linear_layout_tercera_columna.setWeightSum(4.0f);
        LinearLayout.LayoutParams parametros_tercera_columna = new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.MATCH_PARENT);
        parametros_tercera_columna.weight = 1.0f;
        parametros_tercera_columna.setMargins(5, 10, 10, 10);
        linear_layout_tercera_columna.setLayoutParams(parametros_tercera_columna);


        //pegado de las tres columnas al principal
        linear_layout_principal.addView(linear_layout_primera_columna);
        linear_layout_principal.addView(linear_layout_segunda_columna);
        linear_layout_principal.addView(linear_layout_tercera_columna);


        //pegar gauge primera columna
        linear_layout_primera_columna.addView(gaussimetro);

        //pegar grafico en segunda columna
        LinearLayout.LayoutParams parametros_grafica = new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.MATCH_PARENT);
        parametros_grafica.weight = 1.0f;
        linear_layout_segunda_columna.addView(graficador, parametros_grafica);

        //pegar botones tercera columna
        LinearLayout.LayoutParams parametros_pegado_boton = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, 0);
        parametros_pegado_boton.weight = 1.0f;
        linear_layout_tercera_columna.addView(bx, parametros_pegado_boton);
        linear_layout_tercera_columna.addView(by, parametros_pegado_boton);
        linear_layout_tercera_columna.addView(bz, parametros_pegado_boton);
        linear_layout_tercera_columna.addView(b, parametros_pegado_boton);


        return linear_layout_principal;


    }


    private void eventos() {

        bx.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                lanzarDatos(1, "Campo Bx (µT)");
            }
        });

        by.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                lanzarDatos(2, "Campo By (µT)");
            }
        });

        bz.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                lanzarDatos(3, "Campo Bz (µT)");
            }
        });

        b.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                lanzarDatos(4, "Campo B (µT)");
            }
        });


    }

    /*
     componente: 1 = Bx, 2 = By, 3 = Bz, 4 = magnitud B
     El rango del gauge lo ajusta el Gaussimetro según la medida
     */
    private void lanzarDatos(int componente, String tituloEjeY) {

        resetear();
        gaussimetro.setComponenteCampo(componente);
        graficador.setTituloEjeY(tituloEjeY);
        iniciarHilo();

    }


    /*
     Un hilo que ya terminó (después de 21 datos o de una pausa)
     no puede volver a arrancar: se crea uno nuevo
     */
    private void iniciarHilo() {

        hilo = new HiloAnimacion(this);
        hilo.start();

    }


    protected void onPause() {

        resetear();
        super.onPause();
    }

    @Override
    public void onRestart() {
        super.onRestart();
        iniciarHilo();
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        resetear();
        gaussimetro.detenerSensor();
    }


    private void resetear() {

        hilo.corriendo = false;
        hilo.interrupt();
        AlmacenDatosRAM.datos.clear();
        hilo.tiempo = 0;
        hilo.contador = 0;

    }

}
