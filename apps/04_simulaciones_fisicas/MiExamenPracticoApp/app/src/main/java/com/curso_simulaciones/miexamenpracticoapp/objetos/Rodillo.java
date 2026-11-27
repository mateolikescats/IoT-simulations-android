package com.curso_simulaciones.miexamenpracticoapp.objetos;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;

import com.curso_simulaciones.simulphysics.objetos_laboratorio.CuerpoRigido;

/*
 Rodillo: cuerpo rígido circular con comportamiento
 polimórfico en su movimiento (método mover sobrecargado):

   mover(teta)          -> sólo rotar
   mover(dx, dy)        -> sólo trasladar
   mover(dx, dy, teta)  -> trasladar y rotar

 La rotación siempre se realiza alrededor del eje que
 pasa por el centroide del rodillo.
*/
public class Rodillo extends CuerpoRigido {

    protected float radio;
    private int colorInterior = Color.YELLOW;

    /**
     * Constructor
     *
     * @param posicionCentroMasaX abscisa del centroide en pixeles
     * @param posicionCentroMasaY ordenada del centroide en pixeles
     * @param radio               radio del rodillo en pixeles
     */
    public Rodillo(float posicionCentroMasaX, float posicionCentroMasaY, float radio) {

        super(posicionCentroMasaX, posicionCentroMasaY);
        this.radio = radio;

        //el eje de rotación inicialmente pasa por el centroide
        posicionEjeRotacionX = posicionCentroMasaX;
        posicionEjeRotacionY = posicionCentroMasaY;

    }

    public void setRadio(float radio) {

        this.radio = radio;

    }

    public float getRadio() {

        return radio;

    }

    public void setColorInterior(int colorInterior) {

        this.colorInterior = colorInterior;

    }

    /*
     mover: rotar
     teta en grados. El eje pasa por el centroide (que no se traslada)
    */
    @Override
    public void mover(float teta) {

        posicionCentroMasaX = posicionInicialCentroMasaX;
        posicionCentroMasaY = posicionInicialCentroMasaY;
        posicionEjeRotacionX = posicionCentroMasaX;
        posicionEjeRotacionY = posicionCentroMasaY;
        posicionAngularRotacionEjeXY = teta;

    }

    /*
     mover: trasladar
     desplazamiento_x y desplazamiento_y en pixeles medidos
     desde la posición inicial del centroide
    */
    @Override
    public void mover(float desplazamiento_x, float desplazamiento_y) {

        posicionCentroMasaX = posicionInicialCentroMasaX + desplazamiento_x;
        posicionCentroMasaY = posicionInicialCentroMasaY + desplazamiento_y;
        //el eje acompaña al centroide pero no hay rotación
        posicionEjeRotacionX = posicionCentroMasaX;
        posicionEjeRotacionY = posicionCentroMasaY;

    }

    /*
     mover: trasladar y rotar
     desplazamientos en pixeles y teta en grados.
     El eje de rotación se traslada con el centroide
    */
    @Override
    public void mover(float desplazamiento_x, float desplazamiento_y, float teta) {

        posicionCentroMasaX = posicionInicialCentroMasaX + desplazamiento_x;
        posicionCentroMasaY = posicionInicialCentroMasaY + desplazamiento_y;
        posicionEjeRotacionX = posicionCentroMasaX;
        posicionEjeRotacionY = posicionCentroMasaY;
        posicionAngularRotacionEjeXY = teta;

    }

    //dibujar el rodillo
    public void dibujese(Canvas canvas, Paint pincel) {

        float x = posicionCentroMasaX;
        float y = posicionCentroMasaY;

        canvas.save();
        //rotar alrededor del eje que pasa por el centroide
        canvas.rotate(posicionAngularRotacionEjeXY, posicionEjeRotacionX, posicionEjeRotacionY);

        pincel.setStyle(Paint.Style.FILL);

        //disco exterior
        pincel.setColor(color);
        canvas.drawCircle(x, y, radio, pincel);

        //cuatro agujeros blancos en el borde del disco exterior
        pincel.setColor(Color.WHITE);
        for (int i = 0; i < 4; i++) {
            canvas.rotate(i * 90, x, y);
            canvas.drawCircle(x, y - 0.85f * radio, 0.17f * radio, pincel);
            canvas.rotate(-i * 90, x, y);
        }

        //anillo blanco delgado
        canvas.drawCircle(x, y, 0.62f * radio, pincel);

        //anillo interior
        pincel.setColor(colorInterior);
        canvas.drawCircle(x, y, 0.57f * radio, pincel);

        //disco central blanco
        pincel.setColor(Color.WHITE);
        canvas.drawCircle(x, y, 0.36f * radio, pincel);

        //ocho puntos negros sobre el anillo interior
        pincel.setColor(Color.BLACK);
        for (int i = 0; i < 8; i++) {
            canvas.rotate(i * 45, x, y);
            canvas.drawCircle(x, y - 0.46f * radio, 0.06f * radio, pincel);
            canvas.rotate(-i * 45, x, y);
        }

        //punto central (centroide)
        canvas.drawCircle(x, y, 0.07f * radio, pincel);

        //contornos
        pincel.setStyle(Paint.Style.STROKE);
        pincel.setStrokeWidth(0.02f * radio);
        pincel.setColor(Color.DKGRAY);
        canvas.drawCircle(x, y, radio, pincel);
        canvas.drawCircle(x, y, 0.57f * radio, pincel);
        canvas.drawCircle(x, y, 0.36f * radio, pincel);

        canvas.restore();
        pincel.reset();
        pincel.setAntiAlias(true);

    }
}
