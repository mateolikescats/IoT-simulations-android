package com.curso_simulaciones.mitrigesimacuartaapp.utilidades;

import android.content.Context;
import android.graphics.Color;
import android.util.TypedValue;
import android.view.Gravity;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TableLayout;
import android.widget.TableRow;
import android.widget.TextView;

import com.curso_simulaciones.mitrigesimacuartaapp.datos.AlmacenDatosRAM;

public class TablaSimple extends LinearLayout {

    private ScrollView panelScroll;
    private TableLayout table;
    private int tamanoLetraResolucionIncluida;
    private int dimensionReferencia;
    private Context context;
    private boolean hayEncabezado = false;
    private String[] etiquetas = {"# Dato", "t (s)", "ax (m/s2)", "ay (m/s2)", "az (m/s2)", "a (m/s2)"};
    private int[] coloresColumnas = {Color.YELLOW, Color.CYAN, Color.RED, Color.GREEN, Color.rgb(120, 170, 255), Color.WHITE};


    /**
     * Cosntructor de TablaSimple
     *
     * @param context
     */
    public TablaSimple(Context context) {
        super(context);
        this.context = context;
        gestionarResolucion();
        this.setLayoutParams(new LayoutParams(LayoutParams.MATCH_PARENT, LayoutParams.MATCH_PARENT));
        gui();

    }


    private void gestionarResolucion() {

        /*
        El alto en la actividad principal (PORTRAI)
        corresponde al ancho aquí (LANSCAPE
        */
        dimensionReferencia = (int) (0.5f * AlmacenDatosRAM.alto);
        tamanoLetraResolucionIncluida = (int) (0.5 * AlmacenDatosRAM.tamanoLetraResolucionIncluida);

    }//fin método gestionarResolucion()


    private void gui() {

        panelScroll = new ScrollView(context);
        table = new TableLayout(context);
        LinearLayout linearLayoutPrincipal = new LinearLayout(context);
        linearLayoutPrincipal.setOrientation(LinearLayout.VERTICAL);
        linearLayoutPrincipal.setBackgroundColor(Color.BLACK);
        LinearLayout.LayoutParams parametroPegado = new LinearLayout.LayoutParams(LayoutParams.MATCH_PARENT, LayoutParams.MATCH_PARENT);

        panelScroll.addView(table);
        linearLayoutPrincipal.addView(panelScroll);
        this.addView(linearLayoutPrincipal, parametroPegado);

    }


    /**
     * Modifica las etiquetas de las seis columnas
     *
     * @param etiquetas
     */
    public void setEtiquetaColumnas(String[] etiquetas) {

        this.etiquetas = etiquetas;

    }


    /**
     * Envía una fila de datos a la tabla
     *
     * @param numeroDato
     * @param tiempo
     * @param ax
     * @param ay
     * @param az
     * @param a
     */
    public void enviarDatos(int numeroDato, float tiempo, float ax, float ay, float az, float a) {

        //la primera fila es el título y no consume ningún dato
        if (!hayEncabezado) {
            incrementarFila(etiquetas);
            hayEncabezado = true;
        }

        incrementarFila(new String[]{"" + numeroDato, "" + tiempo, "" + ax, "" + ay, "" + az, "" + a});

    }


    /**
     * Borra los datos enviados a la tabla
     */
    public void borrar() {

        removerFilas();

    }


    /**
     * Modifica los colores de las seis columnas
     *
     * @param coloresColumnas
     */
    public void setColorColumnas(int[] coloresColumnas) {

        this.coloresColumnas = coloresColumnas;

    }


    private void incrementarFila(String[] textos) {

        //crear nueva TableRow
        TableRow fila = new TableRow(context);
        fila.setGravity(Gravity.CENTER_HORIZONTAL);
        TableRow.LayoutParams layoutTexto = new TableRow.LayoutParams((int) (dimensionReferencia / 6f), TableRow.LayoutParams.WRAP_CONTENT);

        //adicionar las seis columnas a la fila
        for (int i = 0; i < textos.length; i = i + 1) {

            TextView texto = new TextView(context);
            texto.setTextSize(TypedValue.COMPLEX_UNIT_SP, tamanoLetraResolucionIncluida);
            texto.setLayoutParams(layoutTexto);
            texto.setText(textos[i]);
            texto.setTextColor(coloresColumnas[i]);
            texto.setGravity(Gravity.CENTER_HORIZONTAL);
            fila.addView(texto);

        }

        //Adicionar TabRow a la Tabla
        table.addView(fila, new TableLayout.LayoutParams(LayoutParams.WRAP_CONTENT, LayoutParams.WRAP_CONTENT));

    }


    private void removerFilas() {

        table.removeAllViews();
        hayEncabezado = false;

    }

}
