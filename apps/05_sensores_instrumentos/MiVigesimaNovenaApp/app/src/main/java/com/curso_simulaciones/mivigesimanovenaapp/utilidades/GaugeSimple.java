package com.curso_simulaciones.mivigesimanovenaapp.utilidades;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.view.View;

/*
 Gauge personal (Figura 12 del taller): carátula circular con
 bisel oscuro, escala de 240°, aguja en forma de flecha y
 display digital con la medida en dos decimales.
 */
public class GaugeSimple extends View {

    private float largo;
    private float minimo = 0;
    private float maximo = 100f;
    private float medida = 0.0f;//tomar como medida inicial
    private String unidades = "UNIDADES";
    private String marca = "Gauge M. Quiceno Z.";

    //color de los sectores
    private int colorPrimerTercio = Color.rgb(30, 120, 220);
    private int colorSegundoTercio = Color.rgb(0, 180, 0);
    private int colorTercerTercio = Color.rgb(220, 30, 30);
    //color del marco
    private int colorFondoTacometro = Color.rgb(250, 250, 245);
    private int colorBordeTacometro = Color.rgb(50, 50, 60);

    //color franja dinámica
    private int colorFranjaDinamica = Color.rgb(255, 140, 0);

    private int angPrimertercio = 80;
    private int angSegundoTercio = 80;
    private int angTercerTercio = 80;

    private int colorLineas = Color.BLACK;
    private int colorNumeros = Color.BLACK;
    private int colorAguja = Color.rgb(200, 0, 0);

    private int colorNumerosDesplieggue = Color.rgb(0, 90, 0);

    private int numeroDivisiones = 20;
    private int separacionDivisionesGrandes = 5;


    /**
     * Constructor de GaugeSimple
     */
    public GaugeSimple(Context context) {

        super(context);

        this.setLayerType(View.LAYER_TYPE_SOFTWARE, null);

    }

    /**
     * Modifica el rango de medicion
     * desde minimo hasta maximo
     */
    public void setRango(float minimo, float maximo) {

        this.minimo = minimo;
        this.maximo = maximo;

    }

    public void setSeparacionesDivisionesGrandes(int separacionDivisionesGrandes) {

        this.separacionDivisionesGrandes = separacionDivisionesGrandes;

    }

    public void setNumeroDivisiones(int numeroDivisiones) {

        this.numeroDivisiones = numeroDivisiones;

    }

    /**
     * Modifica el valor medido
     */
    public void setMedida(float medida) {

        this.medida = medida;

    }

    /**
     * Regresa el valor medido
     */
    public float getMedida() {

        return medida;
    }

    /**
     * Modifica las unidades del instrumento virtual
     */
    public void setUnidades(String unidades) {

        this.unidades = unidades;

    }

    /**
     * Modifica el texto (marca) que aparece en la parte inferior
     */
    public void setMarca(String marca) {

        this.marca = marca;

    }

    public void setColorBordeTacometro(int colorBordeMarco) {

        this.colorBordeTacometro = colorBordeMarco;

    }

    /**
     * Modifica los colores de los sectores circulares
     */
    public void setColorSectores(int colorPrimerTercio, int colorSegundoTercio, int colorTercerTercio) {

        this.colorPrimerTercio = colorPrimerTercio;
        this.colorSegundoTercio = colorSegundoTercio;
        this.colorTercerTercio = colorTercerTercio;

    }

    /**
     * Modifica los angulos de los sectores circulares
     * Deben sumar 240 grados
     */
    public void setAngulosSectores(int angPrimerTercio, int angSegundoTercio, int angTercerTercio) {
        this.angPrimertercio = angPrimerTercio;
        this.angSegundoTercio = angSegundoTercio;
        this.angTercerTercio = angTercerTercio;

    }

    public void setColorFondoTacometro(int colorFondoTacometro) {

        this.colorFondoTacometro = colorFondoTacometro;

    }

    public void setColorLineasTacometro(int color_lineas) {

        this.colorLineas = color_lineas;

    }

    public void setColorNumeros(int colorNumeros) {

        this.colorNumeros = colorNumeros;

    }

    public void setColorAguja(int colorAguja) {

        this.colorAguja = colorAguja;

    }

    public void setColorNumeroDespliegue(int colorNumerosDesplieggue) {

        this.colorNumerosDesplieggue = colorNumerosDesplieggue;

    }

    public void setColorFranjaDinamica(int colorFranjaDinamica) {

        this.colorFranjaDinamica = colorFranjaDinamica;

    }


    //número de la escala sin decimales innecesarios
    private String formatoMarca(float valor) {

        if (Math.abs(valor - Math.round(valor)) < 1e-3) {
            return "" + Math.round(valor);
        }
        return String.format("%.1f", valor);

    }

    //método para dibujar
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);

        canvas.save();

        float ancho = this.getWidth();
        float alto = this.getHeight();

        //largo: 85% del menor valor entre alto y ancho
        largo = 0.85f * Math.min(ancho, alto);

        //origen en el centro de la vista
        canvas.translate(0.5f * ancho, 0.5f * alto);

        Paint pincel = new Paint();
        pincel.setAntiAlias(true);
        pincel.setLinearText(true);
        pincel.setFilterBitmap(true);
        pincel.setDither(true);

        float radio = 0.5f * largo;

        //bisel oscuro y carátula
        pincel.setStyle(Paint.Style.FILL);
        pincel.setColor(colorBordeTacometro);
        canvas.drawCircle(0, 0, radio, pincel);
        pincel.setColor(Color.rgb(140, 140, 150));
        canvas.drawCircle(0, 0, 0.95f * radio, pincel);
        pincel.setColor(colorFondoTacometro);
        canvas.drawCircle(0, 0, 0.92f * radio, pincel);

        //sectores de color (arco de 240° que empieza en 150°)
        float r = 0.72f * radio;
        RectF rect = new RectF(-r, -r, r, r);
        pincel.setStyle(Paint.Style.STROKE);
        pincel.setStrokeWidth(0.06f * radio);
        pincel.setColor(colorPrimerTercio);
        canvas.drawArc(rect, 150, angPrimertercio, false, pincel);
        pincel.setColor(colorSegundoTercio);
        canvas.drawArc(rect, 150 + angPrimertercio, angSegundoTercio, false, pincel);
        pincel.setColor(colorTercerTercio);
        canvas.drawArc(rect, 150 + angPrimertercio + angSegundoTercio, angTercerTercio, false, pincel);

        //divisiones y números
        float yExterior = -0.86f * radio;
        float indent = 0.10f * radio;
        pincel.setTextSize(0.09f * radio);
        pincel.setTypeface(Typeface.DEFAULT_BOLD);
        float salto = 240f / numeroDivisiones;
        for (int i = 0; i <= numeroDivisiones; i++) {

            float anguloRotacion = 240 + salto * i;
            canvas.save();
            canvas.rotate(anguloRotacion, 0, 0);
            pincel.setColor(colorLineas);
            pincel.setStyle(Paint.Style.FILL);

            if (i % separacionDivisionesGrandes == 0) {
                pincel.setStrokeWidth(0.02f * radio);
                canvas.drawLine(0, yExterior, 0, yExterior + indent, pincel);

                float valorMarca = minimo + (maximo - minimo) * i / numeroDivisiones;
                String numero = formatoMarca(valorMarca);
                float anchoCadenaNumero = pincel.measureText(numero);
                float yNumero = yExterior + 3.2f * indent;

                //endereza los números a orientación horizontal
                canvas.rotate(-anguloRotacion, 0, yNumero);
                pincel.setColor(colorNumeros);
                canvas.drawText(numero, -0.5f * anchoCadenaNumero, yNumero + 0.35f * pincel.getTextSize(), pincel);
            } else {
                pincel.setStrokeWidth(0.01f * radio);
                canvas.drawLine(0, yExterior, 0, yExterior + 0.6f * indent, pincel);
            }

            canvas.restore();
        }

        //ángulo de la aguja (la aguja no se sale de la escala)
        float fraccion = (medida - minimo) / (maximo - minimo);
        fraccion = Math.max(0f, Math.min(1f, fraccion));
        float anguloMedida = 240 + 240f * fraccion;

        //franja dinámica por fuera de los sectores
        float rf = 0.885f * radio;
        pincel.setStyle(Paint.Style.STROKE);
        pincel.setStrokeWidth(0.03f * radio);
        pincel.setColor(colorFranjaDinamica);
        canvas.drawArc(new RectF(-rf, -rf, rf, rf), 150, anguloMedida - 240, false, pincel);

        //unidades
        pincel.setStyle(Paint.Style.FILL);
        pincel.setTypeface(Typeface.DEFAULT_BOLD);
        pincel.setColor(colorLineas);
        pincel.setTextSize(0.14f * radio);
        float anchoUnidades = pincel.measureText(unidades);
        canvas.drawText(unidades, -0.5f * anchoUnidades, -0.25f * radio, pincel);

        //display digital con dos decimales
        String valor = String.format("%.2f", medida);
        pincel.setTypeface(Typeface.MONOSPACE);
        pincel.setTextSize(0.17f * radio);
        float anchoValor = pincel.measureText(valor);
        float anchoDisplay = Math.max(0.62f * radio, anchoValor + 0.12f * radio);
        RectF display = new RectF(-0.5f * anchoDisplay, 0.40f * radio, 0.5f * anchoDisplay, 0.64f * radio);
        pincel.setColor(Color.rgb(225, 245, 225));
        canvas.drawRoundRect(display, 0.04f * radio, 0.04f * radio, pincel);
        pincel.setStyle(Paint.Style.STROKE);
        pincel.setStrokeWidth(0.02f * radio);
        pincel.setColor(Color.RED);
        canvas.drawRoundRect(display, 0.04f * radio, 0.04f * radio, pincel);
        pincel.setStyle(Paint.Style.FILL);
        pincel.setColor(colorNumerosDesplieggue);
        canvas.drawText(valor, -0.5f * anchoValor, 0.58f * radio, pincel);

        //marca personal
        pincel.setTypeface(Typeface.DEFAULT);
        pincel.setTextSize(0.08f * radio);
        pincel.setColor(Color.rgb(90, 90, 90));
        float anchoMarca = pincel.measureText(marca);
        canvas.drawText(marca, -0.5f * anchoMarca, 0.79f * radio, pincel);

        //aguja en forma de flecha
        canvas.save();
        canvas.rotate(anguloMedida, 0, 0);
        pincel.setColor(colorAguja);
        pincel.setStrokeWidth(0.025f * radio);
        canvas.drawLine(0, 0.12f * radio, 0, -0.62f * radio, pincel);
        Path punta = new Path();
        punta.moveTo(0, -0.74f * radio);
        punta.lineTo(-0.06f * radio, -0.58f * radio);
        punta.lineTo(0.06f * radio, -0.58f * radio);
        punta.close();
        canvas.drawPath(punta, pincel);
        canvas.restore();

        //eje de la aguja
        pincel.setColor(colorBordeTacometro);
        canvas.drawCircle(0, 0, 0.06f * radio, pincel);
        pincel.setColor(colorAguja);
        canvas.drawCircle(0, 0, 0.03f * radio, pincel);

        canvas.restore();

        //para efectos de animación
        invalidate();

    }//fin onDraw


}
