package com.curso_simulaciones.midecimanovenaapp.actividades_secundarias;

import android.app.Activity;
import android.graphics.Color;
import android.os.Bundle;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.curso_simulaciones.midecimanovenaapp.datos.AlmacenDatosRAM;

public class ActividadSecundaria_3 extends Activity {

    private int tamanoLetraResolucionIncluida, margenesResolucionIncluida;
    private TextView aviso;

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
        tamanoLetraResolucionIncluida =
                (int) (0.8f * AlmacenDatosRAM.tamanoLetraResolucionIncluida);
        margenesResolucionIncluida = (int) (1.2f * AlmacenDatosRAM.tamanoLetraResolucionIncluida);
    }//fin método gestionarResolucion()

    /*método responsable de la creación de los elementos de la GUI*/
    private void crearElementosGUI() {

        aviso = new TextView(this);
        aviso.setTextSize(tamanoLetraResolucionIncluida);
        //texto en negro explícitamente: con el tema DayNight, si el dispositivo
        //está en modo oscuro el color de texto por defecto puede volverse casi
        //blanco y quedar invisible sobre el fondo blanco.
        aviso.setTextColor(Color.BLACK);

        String nombreImagenUno = AlmacenDatosRAM.nombreImagenUno;
        String nombreImagenDos = AlmacenDatosRAM.nombreImagenDos;

        String componer_cadena = "La imagen de la AplicacionSecundaria_1 se denomina " + nombreImagenUno +
                " y la de la AplicacionSecundaria_2 se denomina " + nombreImagenDos;

        aviso.setText(componer_cadena);

    }//fin método crearElementosGUI

    /*método responsable de administrar el diseño de la GUI*/
    private LinearLayout crearGUI() {

        LinearLayout linearPrincipal = new LinearLayout(this);
        linearPrincipal.setOrientation(LinearLayout.VERTICAL);
        linearPrincipal.setBackgroundColor(Color.WHITE);
        linearPrincipal.setWeightSum(1.0f);

        LinearLayout.LayoutParams parametros_aviso = new LinearLayout.LayoutParams(android.view.ViewGroup.LayoutParams.MATCH_PARENT, 0);
        parametros_aviso.weight = 1.0f;
        parametros_aviso.setMargins(margenesResolucionIncluida, margenesResolucionIncluida, margenesResolucionIncluida, 0);
        linearPrincipal.addView(aviso, parametros_aviso);

        return linearPrincipal;

    }//fin método crearGUI

    /*Administra los eventos de la GUI*/
    private void eventos() {

    }//fin método eventos

}//fin Actividad
