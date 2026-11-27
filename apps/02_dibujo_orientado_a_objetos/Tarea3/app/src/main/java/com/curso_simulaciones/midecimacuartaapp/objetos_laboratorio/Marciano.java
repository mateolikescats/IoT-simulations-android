package com.curso_simulaciones.midecimacuartaapp.objetos_laboratorio;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;

public class Marciano extends Extraterrestre {

    public Marciano() {
        super();
    }

    public Marciano(float posicionCentroideX, float posicionCentroideY) {
        super(posicionCentroideX, posicionCentroideY);
    }

    @Override
    public void dibujese(Canvas canvas, Paint pincel) {
        pincel.setStyle(Paint.Style.FILL);
        pincel.setColor(color);

        canvas.save();

        // scale and rotate
        canvas.scale(magnificacion, magnificacion, posicionCentroideX, posicionCentroideY);
        canvas.rotate(posicionAngularRotacionEjeXY, posicionEjeRotacionX, posicionEjeRotacionY);
        
        float radio = 50f;
        
        // Head
        canvas.drawCircle(posicionCentroideX, posicionCentroideY, radio, pincel);
        
        // Outline
        pincel.setStyle(Paint.Style.STROKE);
        pincel.setStrokeWidth(2f);
        pincel.setColor(Color.BLACK);
        canvas.drawCircle(posicionCentroideX, posicionCentroideY, radio, pincel);

        // Antennae (very wide rounded rectangles)
        pincel.setStyle(Paint.Style.FILL);
        pincel.setColor(color);
        float antAncho = 20f;
        float antLargo = 45f;
        
        // Left Antenna
        canvas.save();
        canvas.rotate(-30f, posicionCentroideX - radio * 0.5f, posicionCentroideY - radio * 0.7f);
        RectF antL = new RectF(posicionCentroideX - radio * 0.5f - antAncho/2, 
                               posicionCentroideY - radio * 0.7f - antLargo,
                               posicionCentroideX - radio * 0.5f + antAncho/2, 
                               posicionCentroideY - radio * 0.7f);
        canvas.drawRoundRect(antL, 10f, 10f, pincel);
        canvas.restore();

        // Right Antenna
        canvas.save();
        canvas.rotate(30f, posicionCentroideX + radio * 0.5f, posicionCentroideY - radio * 0.7f);
        RectF antR = new RectF(posicionCentroideX + radio * 0.5f - antAncho/2, 
                               posicionCentroideY - radio * 0.7f - antLargo,
                               posicionCentroideX + radio * 0.5f + antAncho/2, 
                               posicionCentroideY - radio * 0.7f);
        canvas.drawRoundRect(antR, 10f, 10f, pincel);
        canvas.restore();

        // Large white eyes
        float eyeOffset = 0.35f * radio;
        float eyeRadio = 0.28f * radio;
        pincel.setColor(Color.WHITE);
        canvas.drawCircle(posicionCentroideX - eyeOffset, posicionCentroideY - eyeOffset/2, eyeRadio, pincel);
        canvas.drawCircle(posicionCentroideX + eyeOffset, posicionCentroideY - eyeOffset/2, eyeRadio, pincel);
        
        // Pupils
        pincel.setColor(color);
        canvas.drawCircle(posicionCentroideX - eyeOffset, posicionCentroideY - eyeOffset/2, 0.12f * radio, pincel);
        canvas.drawCircle(posicionCentroideX + eyeOffset, posicionCentroideY - eyeOffset/2, 0.12f * radio, pincel);

        // Nose (black dot)
        pincel.setColor(Color.BLACK);
        canvas.drawCircle(posicionCentroideX, posicionCentroideY + 5f, 4f, pincel);

        // Mouth (rounded white rectangle)
        pincel.setColor(Color.WHITE);
        RectF mouthRect = new RectF(posicionCentroideX - 20f, posicionCentroideY + 25f, 
                                     posicionCentroideX + 20f, posicionCentroideY + 35f);
        canvas.drawRoundRect(mouthRect, 5f, 5f, pincel);

        canvas.restore();
    }
}
