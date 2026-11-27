package com.curso_simulaciones.miexamenpracticoapp.vista;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.view.View;

import com.curso_simulaciones.simulphysics.objetos_laboratorio.ObjetoLaboratorio;

public class Pizarra extends View {

    private ObjetoLaboratorio objetosLab[];

    private float origen_x, origen_y;
    private float m_x = 1;
    private float m_y = 1;

    /**
     * Constructor
     *
     * @param context
     */
    public Pizarra(Context context) {
        super(context);

    }

    public void setSistemaCoordenadas(float origen_x, float origen_y, float m_x, float m_y) {

        this.origen_x = origen_x;
        this.origen_y = origen_y;
        this.m_x = m_x;
        this.m_y = m_y;

    }

    public void setEstadoEscena(ObjetoLaboratorio[] cuerpos) {

        this.objetosLab = cuerpos;

    }

    //Método para dibujar la escena
    private void dibujarEscena(Canvas canvas, Paint pincel) {

        //dibujar las objetos de laboratorio
        for (int i = 0; i < objetosLab.length; i++) {
            if (objetosLab[i] != null) {
                objetosLab[i].dibujese(canvas, pincel);
            }
        }

    }

    //método para dibujar
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);

        Paint pincel = new Paint();
        //evita efecto sierra
        pincel.setAntiAlias(true);

        canvas.save();
        //cambio de sistema de coordenadas
        canvas.translate(origen_x, origen_y);
        canvas.scale(m_x, m_y);

        //dibujar objetos
        if (objetosLab != null)
            dibujarEscena(canvas, pincel);

        canvas.restore();

        //dibujar letreros
        dibujarLetreros(canvas, pincel);

        //necesario para actualizar los dibujos en animaciones
        invalidate();

    }

    private void dibujarLetreros(Canvas canvas, Paint pincel) {

        //título centrado en la parte superior
        pincel.setTextSize(CR.pcApxL(6f));
        pincel.setTypeface(Typeface.DEFAULT_BOLD);
        pincel.setColor(Color.BLACK);
        String titulo = "MiExamenPracticoApp";
        float ancho_titulo = pincel.measureText(titulo);
        canvas.drawText(titulo, (CR.pcApxX(100f) - ancho_titulo) / 2, CR.pcApxY(10f), pincel);

    }
}
