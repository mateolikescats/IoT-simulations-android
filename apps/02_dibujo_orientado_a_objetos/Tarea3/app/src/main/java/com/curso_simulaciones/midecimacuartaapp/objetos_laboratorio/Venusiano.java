package com.curso_simulaciones.midecimacuartaapp.objetos_laboratorio;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;

public class Venusiano extends Extraterrestre {

    public Venusiano(float x, float y) {
        super(x, y);
        this.color = Color.BLUE;
    }

    @Override
    public void dibujese(Canvas canvas, Paint pincel) {
        pincel.setStyle(Paint.Style.FILL);
        pincel.setColor(color);
        canvas.save();
        
        canvas.scale(magnificacion, magnificacion, posicionCentroideX, posicionCentroideY);
        canvas.rotate(posicionAngularRotacionEjeXY, posicionEjeRotacionX, posicionEjeRotacionY);
        
        float radio = 50f;
        
        // Head (changed to perfect circle)
        canvas.drawCircle(posicionCentroideX, posicionCentroideY - radio/4, radio, pincel);

        // Blue bar/oval on top (widened)
        RectF topHat = new RectF(posicionCentroideX - radio*0.8f, posicionCentroideY - radio*1.1f,
                                 posicionCentroideX + radio*0.8f, posicionCentroideY - radio*0.9f);
        canvas.drawOval(topHat, pincel);
        
        // Wide rectangular base
        float baseWidth = radio * 1.5f;
        canvas.drawRect(posicionCentroideX - baseWidth/2, posicionCentroideY + radio/2, 
                        posicionCentroideX + baseWidth/2, posicionCentroideY + radio, pincel);
        
        // Big white eyes (closer together)
        pincel.setColor(Color.WHITE);
        float eyeOffset = 20f;
        canvas.drawCircle(posicionCentroideX - eyeOffset, posicionCentroideY - 15f, 18f, pincel);
        canvas.drawCircle(posicionCentroideX + eyeOffset, posicionCentroideY - 15f, 18f, pincel);
        
        // Black pupils
        pincel.setColor(Color.BLACK);
        canvas.drawCircle(posicionCentroideX - eyeOffset, posicionCentroideY - 15f, 6f, pincel);
        canvas.drawCircle(posicionCentroideX + eyeOffset, posicionCentroideY - 15f, 6f, pincel);
        
        // White rectangular mouth
        pincel.setColor(Color.WHITE);
        RectF mouth = new RectF(posicionCentroideX - 15f, posicionCentroideY + 15f,
                                 posicionCentroideX + 15f, posicionCentroideY + 22f);
        canvas.drawRect(mouth, pincel);
        
        canvas.restore();
    }
}
