package com.curso_simulaciones.mivigesimaquintaapp.vista;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.view.View;

import com.curso_simulaciones.mivigesimaquintaapp.datos.AlmacenDatosRAM;
import com.curso_simulaciones.simulphysics.objetos_laboratorio.ObjetoLaboratorio;

public class Pizarra extends View {

    private ObjetoLaboratorio objetosLab[];

    private float origen_x, origen_y;
    private float m_x = 1;
    private float m_y = 1;

    //eje Y graduado (en pixeles respecto al origen)
    private float x_eje, y_fin_eje, factor_metroApixel;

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

    public void setEjeY(float x_eje, float y_fin_eje, float factor_metroApixel) {

        this.x_eje = x_eje;
        this.y_fin_eje = y_fin_eje;
        this.factor_metroApixel = factor_metroApixel;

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

    //eje Y hacia abajo con origen en los ejes de las poleas fijas (Figura 12B)
    private void dibujarEjeY(Canvas canvas, Paint pincel) {

        if (factor_metroApixel == 0)
            return;

        pincel.setStyle(Paint.Style.FILL);
        pincel.setColor(Color.BLACK);
        pincel.setStrokeWidth(CR.pcApxL(0.3f));
        canvas.drawLine(x_eje, 0, x_eje, y_fin_eje, pincel);

        //punta de flecha
        float p = CR.pcApxL(1.5f);
        canvas.drawLine(x_eje, y_fin_eje, x_eje - 0.5f * p, y_fin_eje - p, pincel);
        canvas.drawLine(x_eje, y_fin_eje, x_eje + 0.5f * p, y_fin_eje - p, pincel);

        //marcas cada 0.2 m
        pincel.setTextSize(CR.pcApxL(2.2f));
        float marca = CR.pcApxL(0.8f);
        for (int i = 0; i * 0.2f * factor_metroApixel < y_fin_eje - p; i++) {
            float y = i * 0.2f * factor_metroApixel;
            canvas.drawLine(x_eje - marca, y, x_eje + marca, y, pincel);
            canvas.drawText(String.format("%.1f", i * 0.2f), x_eje + 1.5f * marca, y + CR.pcApxL(0.8f), pincel);
        }

        canvas.drawText("Eje y (m)", x_eje - CR.pcApxL(4f), y_fin_eje + CR.pcApxL(3.5f), pincel);

    }

    //método para dibujar
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);

        Paint pincel = new Paint();
        //evita efecto sierra
        pincel.setAntiAlias(true);

        canvas.save();
        //cambio a sistema de coordenadas tradicional
        canvas.translate(origen_x, origen_y);
        canvas.scale(m_x, m_y);

        //dibujar objetos
        if (objetosLab != null)
            dibujarEscena(canvas, pincel);

        dibujarEjeY(canvas, pincel);

        canvas.restore();

        //dibujar letreros
        dibujarLetreros(canvas, pincel);

        //necesario para actualizar los dibujos en animaciones
        invalidate();

    }

    //clasifica la combinación de masas según los casos estudiados
    private String nombreCaso(float m1, float m2, float m3) {

        if (m1 == m2 && m2 == m3)
            return "Caso 4: m1 = m2 = m3";
        if (m1 > m2 && m2 == m3)
            return "Caso 1: m1 > m2 = m3";
        if (m2 > m1 && m1 == m3)
            return "Caso 2: m2 > m1 = m3";
        if (m1 == m2 && m3 == 2 * m1)
            return "Equilibrio: m3 = 2m1 = 2m2";
        if (m3 > m1 && m1 == m2)
            return m3 < 2 * m1 ? "Caso 3a: m3 > m1 = m2" : "Caso 3b: m3 > m1 = m2";
        return "Caso general";

    }

    private void dibujarLetreros(Canvas canvas, Paint pincel) {

        pincel.setStyle(Paint.Style.FILL);
        pincel.setTextSize(CR.pcApxL(2.6f));

        float x = CR.pcApxX(2);
        float dy = CR.pcApxY(4.6f);
        float y = CR.pcApxY(5);

        float m1 = AlmacenDatosRAM.m1;
        float m2 = AlmacenDatosRAM.m2;
        float m3 = AlmacenDatosRAM.m3;

        pincel.setColor(Color.rgb(150, 0, 150));
        canvas.drawText(nombreCaso(m1, m2, m3), x, y, pincel);
        y += dy;

        pincel.setColor(Color.rgb(100, 100, 100));
        canvas.drawText(String.format("m1=%.0f  m2=%.0f  m3=%.0f kg", m1, m2, m3), x, y, pincel);
        y += dy;
        canvas.drawText(String.format("t = %.3f s", AlmacenDatosRAM.tiempo), x, y, pincel);
        y += dy;

        //aceleraciones con dos decimales
        pincel.setColor(Color.BLUE);
        canvas.drawText(String.format("a1 = %.2f m/s²", AlmacenDatosRAM.a1), x, y, pincel);
        y += dy;
        canvas.drawText(String.format("a2 = %.2f m/s²", AlmacenDatosRAM.a2), x, y, pincel);
        y += dy;
        canvas.drawText(String.format("a3 = %.2f m/s²", AlmacenDatosRAM.a3), x, y, pincel);
        y += dy;
        canvas.drawText(String.format("aP = %.2f m/s²", AlmacenDatosRAM.aP), x, y, pincel);
        y += dy;

        //tensiones
        pincel.setColor(Color.RED);
        canvas.drawText(String.format("T inf. = %.2f N", AlmacenDatosRAM.T_B), x, y, pincel);
        y += dy;
        canvas.drawText(String.format("T sup. = %.2f N", AlmacenDatosRAM.T_A), x, y, pincel);
        y += dy;

        //posiciones con tres decimales
        pincel.setColor(Color.BLACK);
        canvas.drawText(String.format("y1 = %.3f m", AlmacenDatosRAM.y1_en_metros), x, y, pincel);
        y += dy;
        canvas.drawText(String.format("y2 = %.3f m", AlmacenDatosRAM.y2_en_metros), x, y, pincel);
        y += dy;
        canvas.drawText(String.format("y3 = %.3f m", AlmacenDatosRAM.y3_en_metros), x, y, pincel);
        y += dy;
        canvas.drawText(String.format("yP = %.3f m", AlmacenDatosRAM.yP_en_metros), x, y, pincel);
        y += dy;

        //desplazamientos con tres decimales
        pincel.setColor(Color.rgb(0, 120, 0));
        canvas.drawText(String.format("Δy1 = %.3f m", AlmacenDatosRAM.desplazamiento_m1_en_metros), x, y, pincel);
        y += dy;
        canvas.drawText(String.format("Δy2 = %.3f m", AlmacenDatosRAM.desplazamiento_m2_en_metros), x, y, pincel);
        y += dy;
        canvas.drawText(String.format("Δy3 = %.3f m", AlmacenDatosRAM.desplazamiento_m3_en_metros), x, y, pincel);
        y += dy;
        canvas.drawText(String.format("ΔyP = %.3f m", AlmacenDatosRAM.desplazamiento_P_en_metros), x, y, pincel);

        //autor
        pincel.setTextSize(CR.pcApxL(2.1f));
        pincel.setColor(Color.rgb(100, 100, 100));
        canvas.drawText("Mateo Quiceno Zapata", x, CR.pcApxY(92), pincel);
        canvas.drawText("UNAL - Sede Medellín", x, CR.pcApxY(96), pincel);

    }
}
