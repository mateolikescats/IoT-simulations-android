package com.curso_simulaciones.mitrigesimacuartaapp.actividades_secundarias;

import android.app.Activity;
import android.content.DialogInterface;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;

import com.curso_simulaciones.mitrigesimacuartaapp.datos.AlmacenDatosRAM;
import com.curso_simulaciones.mitrigesimacuartaapp.datos.GuardarDatosPersistentesTXT;
import com.curso_simulaciones.mitrigesimacuartaapp.gui_auxiliares.DialogoSalir;
import com.curso_simulaciones.mitrigesimacuartaapp.utilidades.Acelerometro;
import com.curso_simulaciones.mitrigesimacuartaapp.utilidades.TablaSimple;

public class ActividadDesplegadoraDatos extends Activity {

    private Acelerometro acelerometro;
    private TablaSimple tabla;
    private Button botonGuardar, botonEmpezar;

    //hilo
    private HiloAnimacion hilo;

    //hilo para actualizar tabla
    //esto evita que se reviente la app
    private final Handler myHandler = new Handler(Looper.getMainLooper());

    //para guardar los datos en un documento txt
    private GuardarDatosPersistentesTXT archivoTxt;

    private int tamanoLetraResolucionIncluida;


    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        gestionandoResolucion();

        //para crear elementos de la GUI
        crearElementosGUI();

        /*
        Para informar cómo se debe pegar el administrador de
        diseño LinearLayout obtenido con el método crearGui()
        */
        ViewGroup.LayoutParams parametro_layout_principal = new ViewGroup.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT);

        //pegar el contenedor con la GUI
        this.setContentView(crearGUI(), parametro_layout_principal);

        //para guardar datos
        archivoTxt = new GuardarDatosPersistentesTXT();

        eventos();

    }//fin del método onCreate


    private void gestionandoResolucion() {

        tamanoLetraResolucionIncluida = AlmacenDatosRAM.tamanoLetraResolucionIncluida;

    }//fin método gestionandoResolucion()


    private void crearElementosGUI() {

        //gauge
        acelerometro = new Acelerometro(this);
        acelerometro.setUnidades("a (m/s2)");
        acelerometro.setAngulosSectores(100, 100, 50);
        acelerometro.setColorSectores(Color.GREEN, Color.argb(100, 200, 200, 0), Color.YELLOW);
        acelerometro.setColorFranjaDinámica(Color.RED);

        //tabla: # del dato, tiempo, ax, ay, az, a
        tabla = new TablaSimple(this);

        botonGuardar = new Button(this);
        botonGuardar.setTextSize(TypedValue.COMPLEX_UNIT_SP, tamanoLetraResolucionIncluida);
        botonGuardar.getBackground().setColorFilter(Color.rgb(255, 255, 100), PorterDuff.Mode.MULTIPLY);
        botonGuardar.setText("GUARDAR");
        botonGuardar.setEnabled(false);

        botonEmpezar = new Button(this);
        botonEmpezar.setTextSize(TypedValue.COMPLEX_UNIT_SP, tamanoLetraResolucionIncluida);
        botonEmpezar.getBackground().setColorFilter(Color.rgb(255, 255, 100), PorterDuff.Mode.MULTIPLY);
        botonEmpezar.setText("EMPEZAR");

    }


    /*método responsable de administrar el diseño de la GUI*/
    private LinearLayout crearGUI() {

        LinearLayout linear_layout_principal = new LinearLayout(this);
        linear_layout_principal.setOrientation(LinearLayout.HORIZONTAL);
        linear_layout_principal.setGravity(Gravity.CENTER_HORIZONTAL);
        linear_layout_principal.setGravity(Gravity.FILL);
        linear_layout_principal.setBackgroundColor(Color.WHITE);
        linear_layout_principal.setWeightSum(10.0f);

        //LinearLayout primera columna
        LinearLayout linear_layout_primera_columna = new LinearLayout(this);
        linear_layout_primera_columna.setOrientation(LinearLayout.HORIZONTAL);
        linear_layout_primera_columna.setGravity(Gravity.FILL);
        linear_layout_primera_columna.setBackgroundColor(Color.rgb(245, 245, 245));

        //LinearLayout segunda columna
        LinearLayout linear_layout_segunda_columna = new LinearLayout(this);
        linear_layout_segunda_columna.setOrientation(LinearLayout.VERTICAL);
        linear_layout_segunda_columna.setGravity(Gravity.FILL);
        linear_layout_segunda_columna.setBackgroundColor(Color.rgb(245, 245, 245));
        linear_layout_segunda_columna.setWeightSum(10.0f);

        //LinearLayout primera fila segunda columna
        LinearLayout linear_layout_primera_fila_segunda_columna = new LinearLayout(this);
        linear_layout_primera_fila_segunda_columna.setOrientation(LinearLayout.VERTICAL);
        linear_layout_primera_fila_segunda_columna.setGravity(Gravity.FILL);

        //LinearLayout segunda fila segunda columna
        LinearLayout linear_layout_segunda_fila_segunda_columna = new LinearLayout(this);
        linear_layout_segunda_fila_segunda_columna.setOrientation(LinearLayout.HORIZONTAL);
        linear_layout_segunda_fila_segunda_columna.setGravity(Gravity.FILL);
        linear_layout_segunda_fila_segunda_columna.setWeightSum(2.0f);

        //pegar columna primera al principal
        LinearLayout.LayoutParams parametros_primera_columna = new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.MATCH_PARENT);
        parametros_primera_columna.weight = 4.0f;
        parametros_primera_columna.setMargins(20, 20, 20, 20);
        linear_layout_primera_columna.setLayoutParams(parametros_primera_columna);
        linear_layout_principal.addView(linear_layout_primera_columna);

        //pegar columna segunda al principal
        LinearLayout.LayoutParams parametros_segunda_columna = new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.MATCH_PARENT);
        parametros_segunda_columna.weight = 6.0f;
        parametros_segunda_columna.setMargins(20, 20, 20, 20);
        linear_layout_segunda_columna.setLayoutParams(parametros_segunda_columna);
        linear_layout_principal.addView(linear_layout_segunda_columna);

        //pegar acelerometro en primera columna
        linear_layout_primera_columna.addView(acelerometro);

        //pegar primera fila en segunda columna
        LinearLayout.LayoutParams parametros_primera_fila_segunda_columna = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, 0);
        parametros_primera_fila_segunda_columna.weight = 8.0f;
        parametros_primera_fila_segunda_columna.setMargins(20, 20, 20, 20);
        linear_layout_primera_fila_segunda_columna.setLayoutParams(parametros_primera_fila_segunda_columna);
        linear_layout_segunda_columna.addView(linear_layout_primera_fila_segunda_columna);

        //pegar segunda fila en segunda columna en segunda columna
        LinearLayout.LayoutParams parametros_segunda_fila_segunda_columna = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, 0);
        parametros_segunda_fila_segunda_columna.weight = 2.0f;
        parametros_segunda_fila_segunda_columna.setMargins(20, 20, 20, 20);
        linear_layout_segunda_fila_segunda_columna.setLayoutParams(parametros_segunda_fila_segunda_columna);
        linear_layout_segunda_columna.addView(linear_layout_segunda_fila_segunda_columna);

        //pegar tabla en la primera fila de la segunda columna
        linear_layout_primera_fila_segunda_columna.addView(tabla);

        //pegar los botones en la segunda fila de la segunda columna
        LinearLayout.LayoutParams parametros_botones_segunda_fila_segunda_columna = new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.MATCH_PARENT);
        parametros_botones_segunda_fila_segunda_columna.weight = 1.0f;
        botonEmpezar.setLayoutParams(parametros_botones_segunda_fila_segunda_columna);
        botonGuardar.setLayoutParams(parametros_botones_segunda_fila_segunda_columna);
        linear_layout_segunda_fila_segunda_columna.addView(botonEmpezar);
        linear_layout_segunda_fila_segunda_columna.addView(botonGuardar);

        return linear_layout_principal;

    }


    /*Administra los eventos de la GUI*/
    private void eventos() {

        botonGuardar.setOnClickListener(new View.OnClickListener() {

            public void onClick(View v) {

                guardar();

            }
        });

        botonEmpezar.setOnClickListener(new View.OnClickListener() {

            public void onClick(View v) {

                empezar();

            }
        });

    }


    private void empezar() {

        //destruir hilo si ya existía
        detenerHilo();

        borrarDatos();
        botonGuardar.setEnabled(false);
        botonEmpezar.setEnabled(false);

        ///crear nuevo hilo
        hilo = new HiloAnimacion(this);
        hilo.corriendo = true;
        hilo.start();

    }


    private void detenerHilo() {

        if (hilo != null) {
            hilo.detener();
            hilo.interrupt();
            hilo = null;
        }

    }


    private void guardar() {

        String carpeta = AlmacenDatosRAM.path;
        archivoTxt.guardar(this, carpeta);

    }


    private void borrarDatos() {

        tabla.borrar();
        //también se borran los datos de la toma anterior
        //para que no queden mezclados en el archivo .txt
        archivoTxt.borrarDatos();

    }


    /*
     Para el asunto de la table es mejor usar un
     hilo manejador para que no se reviente la aplicación
     */
    public void hacerTrabajoDuro(final int numeroDato, final float tiempo, final float[] medida, final boolean ultimoDato) {

        //Actualiza la UI usando el handler y el runnable
        myHandler.post(new Runnable() {

            public void run() {

                //tiempo con tres decimales y aceleraciones con dos decimales
                float t = Math.round(tiempo * 1000) / 1000f;
                float ax = Math.round(medida[0] * 100) / 100f;
                float ay = Math.round(medida[1] * 100) / 100f;
                float az = Math.round(medida[2] * 100) / 100f;
                float a = Math.round(medida[3] * 100) / 100f;

                tabla.enviarDatos(numeroDato, t, ax, ay, az, a);

                //guardar los datos en documento .txt
                archivoTxt.llenarDatos(numeroDato, t, ax, ay, az, a);

                if (ultimoDato) {
                    botonGuardar.setEnabled(true);
                    botonEmpezar.setEnabled(true);
                }

            }

        });

    }


    /*
      Se deben borrar los datos cuando se sale de la aplicación.
      Se detiene la toma para que la tabla y el archivo no queden incompletos.
     */
    protected void onPause() {

        super.onPause();
        detenerHilo();
        myHandler.removeCallbacksAndMessages(null);
        borrarDatos();
        botonGuardar.setEnabled(false);
        botonEmpezar.setEnabled(true);

    }


    @Override
    protected void onDestroy() {

        detenerHilo();
        myHandler.removeCallbacksAndMessages(null);
        acelerometro.detenerSensor();
        super.onDestroy();

    }


    /*
      Desplegar diálogo de advertencia para decidir si se
      sale de la actividad o no. Esto cuando se presiona
      el botón hacia atrás del dispositivo móvil
     */
    public void onClick(DialogInterface arg0, int arg1) {

        throw new UnsupportedOperationException("Not supported yet.");

    }


    public boolean onKeyDown(int keyCode, KeyEvent event) {

        if (keyCode == KeyEvent.KEYCODE_BACK) {

            // Esto es lo que hace mi botón al pulsar ir a atrás
            DialogoSalir dialogo_salir = new DialogoSalir(this);
            dialogo_salir.mostrarPopMenu();
            return true;

        }

        return super.onKeyDown(keyCode, event);

    }

}
