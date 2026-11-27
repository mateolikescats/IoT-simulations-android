package com.curso_simulaciones.midecimanovenaapp.actividades_secundarias;

import android.app.Activity;
import android.graphics.Color;
import android.os.Bundle;
import android.view.Gravity;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.curso_simulaciones.midecimanovenaapp.R;
import com.curso_simulaciones.midecimanovenaapp.datos.AlmacenDatosRAM;

public class ActividadSecundaria_1 extends Activity {

    private int tamanoLetraResolucionIncluida, margenesResolucionIncluida;

    private TextView textNombre;
    private EditText editNombreImagen;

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

        textNombre = new TextView(this);
        textNombre.setGravity(Gravity.FILL_VERTICAL);
        textNombre.setBackgroundColor(Color.rgb(220, 156, 80));
        textNombre.setTextColor(Color.BLACK);
        textNombre.setTextSize(tamanoLetraResolucionIncluida);
        textNombre.setPadding(margenesResolucionIncluida, 0, 0, 0);
        textNombre.setText("NOMBRE");

        editNombreImagen = new EditText(this);
        editNombreImagen.setTextSize(tamanoLetraResolucionIncluida);
        editNombreImagen.setText(AlmacenDatosRAM.nombreImagenUno);

    }//fin método crearElementosGUI

    /*método responsable de administrar el diseño de la GUI*/
    private LinearLayout crearGUI() {

        LinearLayout linearPrincipal = new LinearLayout(this);
        linearPrincipal.setOrientation(LinearLayout.VERTICAL);
        linearPrincipal.setWeightSum(10.0f);

        //Imagen (90% del alto): la imagen que este formulario está nombrando
        ImageView imagen = new ImageView(this);
        imagen.setImageResource(R.drawable.imagen_uno);
        imagen.setScaleType(ImageView.ScaleType.CENTER_CROP);

        //fila con la etiqueta NOMBRE y el campo de texto (10% del alto)
        LinearLayout linearNombre = new LinearLayout(this);
        linearNombre.setOrientation(LinearLayout.HORIZONTAL);
        linearNombre.setWeightSum(3.0f);

        //pegado de las dos filas a linearPrincipal
        LinearLayout.LayoutParams parametros_imagen = new LinearLayout.LayoutParams(android.view.ViewGroup.LayoutParams.MATCH_PARENT, 0);
        parametros_imagen.weight = 9.0f;
        linearPrincipal.addView(imagen, parametros_imagen);

        LinearLayout.LayoutParams parametros_nombre = new LinearLayout.LayoutParams(android.view.ViewGroup.LayoutParams.MATCH_PARENT, 0);
        parametros_nombre.weight = 1.0f;
        linearPrincipal.addView(linearNombre, parametros_nombre);

        //pegado de la etiqueta y el campo de texto a linearNombre
        LinearLayout.LayoutParams parametros_etiqueta = new LinearLayout.LayoutParams(0, android.view.ViewGroup.LayoutParams.MATCH_PARENT);
        parametros_etiqueta.weight = 1.0f;
        LinearLayout.LayoutParams parametros_campo = new LinearLayout.LayoutParams(0, android.view.ViewGroup.LayoutParams.MATCH_PARENT);
        parametros_campo.weight = 2.0f;
        linearNombre.addView(textNombre, parametros_etiqueta);
        linearNombre.addView(editNombreImagen, parametros_campo);

        return linearPrincipal;

    }//fin método crearGUI

    /*Administra los eventos de la GUI*/
    private void eventos() {

    }//fin método eventos

    /* Este método es automático*/
    protected void onPause() {

        AlmacenDatosRAM.nombreImagenUno = editNombreImagen.getText().toString();
        AlmacenDatosRAM.habilitar_boton_tres = true;

        super.onPause();

    }

}//fin Actividad
