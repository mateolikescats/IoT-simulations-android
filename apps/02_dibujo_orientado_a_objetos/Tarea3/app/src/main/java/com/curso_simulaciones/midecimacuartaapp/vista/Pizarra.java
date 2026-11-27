package com.curso_simulaciones.midecimacuartaapp.vista;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import com.curso_simulaciones.midecimacuartaapp.objetos_laboratorio.ObjetoEspacial;

public class Pizarra extends View {

    private ObjetoEspacial objetosEspaciales[];

    public Pizarra(Context context) {
        super(context);
    }

    public void setEstadoEscena(ObjetoEspacial[] objetos) {
        this.objetosEspaciales = objetos;
    }

    private void dibujarEscena(Canvas canvas, Paint pincel) {
        if (objetosEspaciales == null) return;
        for (int i = 0; i < objetosEspaciales.length; i++) {
            if (objetosEspaciales[i] != null) {
                objetosEspaciales[i].dibujese(canvas, pincel);
            }
        }
    }

    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        Paint pincel = new Paint();
        pincel.setAntiAlias(true);
        dibujarEscena(canvas, pincel);
        invalidate();
    }
}
