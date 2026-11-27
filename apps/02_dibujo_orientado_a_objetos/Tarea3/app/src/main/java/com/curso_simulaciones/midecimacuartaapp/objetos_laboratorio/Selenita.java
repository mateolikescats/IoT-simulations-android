package com.curso_simulaciones.midecimacuartaapp.objetos_laboratorio;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;

public class Selenita extends Extraterrestre {

    public Selenita(float x, float y) {
        super(x, y);
        this.color = Color.RED;
    }

    @Override
    public void dibujese(Canvas canvas, Paint pincel) {
        pincel.setStyle(Paint.Style.FILL);
        pincel.setColor(color);
        canvas.save();
        
        canvas.scale(magnificacion, magnificacion, posicionCentroideX, posicionCentroideY);
        canvas.rotate(posicionAngularRotacionEjeXY, posicionEjeRotacionX, posicionEjeRotacionY);
        
        float ancho = 60f;
        float alto = 90f;
        
        // Rectangular body
        canvas.drawRect(posicionCentroideX - ancho/2, posicionCentroideY - alto/2, 
                        posicionCentroideX + ancho/2, posicionCentroideY + alto/2, pincel);
        
        // Red semi-circle on top
        RectF headTop = new RectF(posicionCentroideX - ancho/4, posicionCentroideY - alto/2 - ancho/4, 
                                 posicionCentroideX + ancho/4, posicionCentroideY - alto/2 + ancho/4);
        canvas.drawArc(headTop, 180, 180, true, pincel);
        
        // Square eyes (white)
        pincel.setColor(Color.WHITE);
        float eyeSize = 12f;
        canvas.drawRect(posicionCentroideX - 15f - eyeSize/2, posicionCentroideY - 20f - eyeSize/2,
                        posicionCentroideX - 15f + eyeSize/2, posicionCentroideY - 20f + eyeSize/2, pincel);
        canvas.drawRect(posicionCentroideX + 15f - eyeSize/2, posicionCentroideY - 20f - eyeSize/2,
                        posicionCentroideX + 15f + eyeSize/2, posicionCentroideY - 20f + eyeSize/2, pincel);
        
        // Nose (black dot)
        pincel.setColor(Color.BLACK);
        canvas.drawCircle(posicionCentroideX, posicionCentroideY - 5f, 3.5f, pincel);

        // Rectangular mouth (white, slightly wider)
        pincel.setColor(Color.WHITE);
        float mouthWidth = 20f;
        float mouthHeight = 12f;
        canvas.drawRect(posicionCentroideX - mouthWidth/2, posicionCentroideY + 20f - mouthHeight/2,
                        posicionCentroideX + mouthWidth/2, posicionCentroideY + 20f + mouthHeight/2, pincel);
        
        canvas.restore();
    }
}
