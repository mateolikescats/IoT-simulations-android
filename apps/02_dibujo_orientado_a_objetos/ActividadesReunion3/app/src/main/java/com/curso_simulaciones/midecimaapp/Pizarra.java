package com.curso_simulaciones.midecimaapp;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;

public class Pizarra extends View {
    private Polea[] poleas;
    private Rueda[] ruedas;
    private CuerpoRectangular[] cuerposRect;
    private ObjetoLaboratorio[] objetosLab;

    /**
     * Constructor
     * @param context
     */
    public Pizarra(Context context) {
        super(context);
    }

    public void setEstadoEscena(Polea[] poleas, Rueda[] ruedas, CuerpoRectangular[] cuerposRect) {
        this.poleas = poleas;
        this.ruedas = ruedas;
        this.cuerposRect = cuerposRect;
        this.objetosLab = null;
    }

    public void setEstadoEscena(ObjetoLaboratorio[] cuerpos) {
        this.objetosLab = cuerpos;
        this.poleas = null;
        this.ruedas = null;
        this.cuerposRect = null;
    }

    // Método para dibujar la escena
    private void dibujarEscena(Canvas canvas, Paint pincel) {
        if (objetosLab != null) {
            // dibujar los objetos de laboratorio
            for (int i = 0; i < objetosLab.length; i++) {
                if (objetosLab[i] != null) {
                    objetosLab[i].dibujese(canvas, pincel);
                }
            }
        } else {
            // dibujar las poleas
            if (poleas != null) {
                for (int i = 0; i < poleas.length; i++) {
                    if (poleas[i] != null) {
                        poleas[i].dibujese(canvas, pincel);
                    }
                }
            }
            // dibujar las ruedas
            if (ruedas != null) {
                for (int i = 0; i < ruedas.length; i++) {
                    if (ruedas[i] != null && ruedas.length > 0) {
                        ruedas[i].dibujese(canvas, pincel);
                    }
                }
            }
            // dibujar los cuerpos rectangulares
            if (cuerposRect != null) {
                for (int i = 0; i < cuerposRect.length; i++) {
                    if (cuerposRect[i] != null && cuerposRect.length > 0) {
                        cuerposRect[i].dibujese(canvas, pincel);
                    }
                }
            }
        }
    }

    // método para dibujar
    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        Paint pincel = new Paint();
        // evita efecto sierra
        pincel.setAntiAlias(true);

        dibujarEscena(canvas, pincel);

        // necesario para actualizar los dibujos en animaciones
        invalidate();
    }
}
