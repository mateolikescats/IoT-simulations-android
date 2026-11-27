package com.curso_simulaciones.midecimanovenaapp;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;

import com.curso_simulaciones.midecimanovenaapp.actividades_secundarias.ActividadSecundaria_1;
import com.curso_simulaciones.midecimanovenaapp.actividades_secundarias.ActividadSecundaria_2;
import com.curso_simulaciones.midecimanovenaapp.actividades_secundarias.ActividadSecundaria_3;
import com.curso_simulaciones.midecimanovenaapp.datos.AlmacenDatosRAM;

public class ActividadPrincipalMiDecimaNovenaApp extends Activity {

    private Button botonUno, botonDos, botonTres, botonCuatro;

    private int tamanoLetraResolucionIncluida;

    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        gestionarResolucion();

        //para crear elementos de la GUI
        crearElementosGUI();

        ViewGroup.LayoutParams parametro_layout_principal = new ViewGroup.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT);

        //pegar el contenedor con la GUI
        this.setContentView(crearGUI(), parametro_layout_principal);

        //para administrar los eventos
        eventos();

    } //fin del método onCreate

    private void gestionarResolucion() {

        //independencia de la resolución de la pantalla
        DisplayMetrics displayMetrics = this.getApplicationContext().getResources().getDisplayMetrics();
        int alto = displayMetrics.heightPixels;
        int ancho = displayMetrics.widthPixels;
        int dimensionReferencia;

        if (alto > ancho) {
            dimensionReferencia = ancho;
        } else {
            dimensionReferencia = alto;
        }

        int tamanoLetra = dimensionReferencia / 20;

        tamanoLetraResolucionIncluida = (int) (tamanoLetra / displayMetrics.scaledDensity);

        //guardar en el almacen de datos para que las actividades secundarias la accedan fácilmente
        AlmacenDatosRAM.tamanoLetraResolucionIncluida = tamanoLetraResolucionIncluida;

    }//fin método gestionarResolucion()

    /*método responsable de la creación de los elementos de la GUI*/
    private void crearElementosGUI() {

        botonUno = new Button(this);
        botonUno.setTextSize(TypedValue.COMPLEX_UNIT_SP, tamanoLetraResolucionIncluida);
        botonUno.setText("UNO");
        botonUno.setBackgroundColor(Color.rgb(230, 140, 60));

        botonDos = new Button(this);
        botonDos.setTextSize(TypedValue.COMPLEX_UNIT_SP, tamanoLetraResolucionIncluida);
        botonDos.setText("DOS");
        botonDos.setBackgroundColor(Color.rgb(210, 60, 60));

        botonTres = new Button(this);
        botonTres.setTextSize(TypedValue.COMPLEX_UNIT_SP, tamanoLetraResolucionIncluida);
        botonTres.setText("TRES");
        botonTres.setBackgroundColor(Color.rgb(50, 130, 200));
        //inicialmente desactivado, se activa al volver de la 1 o de la 2
        botonTres.setEnabled(false);

        botonCuatro = new Button(this);
        botonCuatro.setTextSize(TypedValue.COMPLEX_UNIT_SP, tamanoLetraResolucionIncluida);
        botonCuatro.setText("CUATRO");
        botonCuatro.setBackgroundColor(Color.rgb(60, 170, 90));
        //este botón no hace nada y permanece siempre inactivo
        botonCuatro.setEnabled(false);

    }//fin método crearElementosGUI

    /*método responsable de administrar el diseño de la GUI*/
    private LinearLayout crearGUI() {

        LinearLayout linearPrincipal = new LinearLayout(this);
        linearPrincipal.setOrientation(LinearLayout.VERTICAL);
        //para definir los pesos de las dos filas (70% / 30%)
        linearPrincipal.setWeightSum(10.0f);

        //Fila superior: imagen grande (70% del alto)
        ImageView imagenArriba = new ImageView(this);
        imagenArriba.setImageResource(R.drawable.imagen_arriba);
        imagenArriba.setScaleType(ImageView.ScaleType.CENTER_CROP);

        //Fila inferior (30% del alto): imagen (80%) + columna de botones (20%)
        LinearLayout linearInferior = new LinearLayout(this);
        linearInferior.setOrientation(LinearLayout.HORIZONTAL);
        linearInferior.setWeightSum(10.0f);

        ImageView imagenAbajo = new ImageView(this);
        imagenAbajo.setImageResource(R.drawable.imagen_abajo);
        imagenAbajo.setScaleType(ImageView.ScaleType.CENTER_CROP);

        LinearLayout linearBotones = new LinearLayout(this);
        linearBotones.setOrientation(LinearLayout.VERTICAL);
        linearBotones.setWeightSum(4.0f);

        //pegado de las dos filas a linearPrincipal
        LinearLayout.LayoutParams parametros_fila_arriba = new LinearLayout.LayoutParams(android.view.ViewGroup.LayoutParams.MATCH_PARENT, 0);
        parametros_fila_arriba.weight = 7.0f;
        linearPrincipal.addView(imagenArriba, parametros_fila_arriba);

        LinearLayout.LayoutParams parametros_fila_abajo = new LinearLayout.LayoutParams(android.view.ViewGroup.LayoutParams.MATCH_PARENT, 0);
        parametros_fila_abajo.weight = 3.0f;
        linearPrincipal.addView(linearInferior, parametros_fila_abajo);

        //pegado de la imagen (80%) y la columna de botones (20%) a linearInferior
        LinearLayout.LayoutParams parametros_imagen_abajo = new LinearLayout.LayoutParams(0, android.view.ViewGroup.LayoutParams.MATCH_PARENT);
        parametros_imagen_abajo.weight = 8.0f;
        linearInferior.addView(imagenAbajo, parametros_imagen_abajo);

        LinearLayout.LayoutParams parametros_botones = new LinearLayout.LayoutParams(0, android.view.ViewGroup.LayoutParams.MATCH_PARENT);
        parametros_botones.weight = 2.0f;
        linearInferior.addView(linearBotones, parametros_botones);

        //pegado de los cuatro botones a linearBotones
        LinearLayout.LayoutParams parametros_pegado_boton = new LinearLayout.LayoutParams(android.view.ViewGroup.LayoutParams.MATCH_PARENT, 0);
        parametros_pegado_boton.weight = 1.0f;
        parametros_pegado_boton.setMargins(4, 4, 4, 4);
        linearBotones.addView(botonUno, parametros_pegado_boton);
        linearBotones.addView(botonDos, parametros_pegado_boton);
        linearBotones.addView(botonTres, parametros_pegado_boton);
        linearBotones.addView(botonCuatro, parametros_pegado_boton);

        return linearPrincipal;

    }//fin método crearGUI

    /*Administra los eventos de la GUI*/
    private void eventos() {

        botonUno.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                lanzarActividadSecundaria_1();
            }
        });

        botonDos.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                lanzarActividadSecundaria_2();
            }
        });

        botonTres.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                lanzarActividadSecundaria_3();
            }
        });

        //botonCuatro no hace nada y permanece siempre inactivo: no requiere evento

    }//fin método eventos

    private void lanzarActividadSecundaria_1() {
        Intent intent = new Intent(this, ActividadSecundaria_1.class);
        startActivity(intent);
    }

    private void lanzarActividadSecundaria_2() {
        Intent intent = new Intent(this, ActividadSecundaria_2.class);
        startActivity(intent);
    }

    private void lanzarActividadSecundaria_3() {
        Intent intent = new Intent(this, ActividadSecundaria_3.class);
        startActivity(intent);
    }

    /* Métodos automáticos*/
    protected void onResume() {
        super.onResume();

        if (AlmacenDatosRAM.habilitar_boton_tres == true) {
            botonTres.setEnabled(true);
        } else {
            botonTres.setEnabled(false);
        }
    }

    protected void onDestroy() {

        //Volver los valores de los datos a su estado por defecto
        AlmacenDatosRAM.nombreImagenUno = "Xxxx";
        AlmacenDatosRAM.nombreImagenDos = "Xxxx";
        AlmacenDatosRAM.habilitar_boton_tres = false;

        this.finish();

        super.onDestroy();

    }

}//fin Actividad
