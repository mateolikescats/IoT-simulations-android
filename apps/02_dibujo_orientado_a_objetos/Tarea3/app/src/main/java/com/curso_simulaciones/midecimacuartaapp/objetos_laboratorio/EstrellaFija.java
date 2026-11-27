package com.curso_simulaciones.midecimacuartaapp.objetos_laboratorio;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;

public class EstrellaFija extends ObjetoEspacial {
    private float x, y, radio;
    private int color;

    public EstrellaFija(float x, float y, float radio, int color) {
        this.x = x;
        this.y = y;
        this.radio = radio;
        this.color = color;
    }

    @Override
    public void dibujese(Canvas canvas, Paint pincel) {
        pincel.setStyle(Paint.Style.FILL);
        pincel.setColor(color);
        
        Path path = new Path();
        // Drawing a 5-pointed star
        float angle = (float) (Math.PI / 2 * 3); // Start at the top
        float step = (float) (Math.PI * 2 / 5);
        float innerRadius = radio / 2.5f;
        
        path.moveTo(x + (float) Math.cos(angle) * radio, y + (float) Math.sin(angle) * radio);
        for (int i = 0; i < 5; i++) {
            // Outer point
            path.lineTo(x + (float) Math.cos(angle) * radio, y + (float) Math.sin(angle) * radio);
            angle += step / 2;
            // Inner point
            path.lineTo(x + (float) Math.cos(angle) * innerRadius, y + (float) Math.sin(angle) * innerRadius);
            angle += step / 2;
        }
        path.close();
        canvas.drawPath(path, pincel);
    }
}
