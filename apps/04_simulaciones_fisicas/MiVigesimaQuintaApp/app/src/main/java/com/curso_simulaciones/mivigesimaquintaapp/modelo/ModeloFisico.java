package com.curso_simulaciones.mivigesimaquintaapp.modelo;

import com.curso_simulaciones.mivigesimaquintaapp.datos.AlmacenDatosRAM;
import com.curso_simulaciones.mivigesimaquintaapp.vista.CR;

/*
 Máquina de Atwood doble (Figura 12A del módulo 10).

 Sistema de coordenadas: eje Y vertical hacia ABAJO con el
 origen en la altura de los ejes de las poleas fijas.

 - Cuerda A (superior), tensión T_A: une la polea móvil P con m3
   pasando por las dos poleas fijas.
 - Cuerda B (inferior), tensión T_B: une m1 con m2 pasando por P.

 Ligaduras (cuerdas inextensibles):
     yP + y3 = constante           ->  aP = -a3
     (y1 - yP) + (y2 - yP) = cte   ->  a1 + a2 = 2 aP

 Segunda ley de Newton (poleas ideales):
     m1 a1 = m1 g - T_B
     m2 a2 = m2 g - T_B
     m3 a3 = m3 g - T_A
     0     = 2 T_B - T_A      (polea P sin masa)

 Solución, con D = 4 m1 m2 + m3 (m1 + m2):
     a1  = g (4 m1 m2 + m1 m3 - 3 m2 m3) / D
     a2  = g (4 m1 m2 + m2 m3 - 3 m1 m3) / D
     a3  = g (m3 (m1 + m2) - 4 m1 m2) / D
     aP  = -a3
     T_B = 4 g m1 m2 m3 / D
     T_A = 2 T_B
 */
public class ModeloFisico {

    //gravedad
    private float g = 9.8f;//en m/s2

    public ModeloFisico() {

    }

    /*
     Dados el tiempo y los valores de las masas calcula
     aceleraciones, tensiones, posiciones, desplazamientos
     y desplazamientos angulares de las poleas.
     Los bloques parten del reposo.
    */
    public void setCalculos(float tiempo, float m1, float m2, float m3) {

        factorConversion();

        float D = 4 * m1 * m2 + m3 * (m1 + m2);

        //aceleraciones en m/s^2
        float a1 = g * (4 * m1 * m2 + m1 * m3 - 3 * m2 * m3) / D;
        float a2 = g * (4 * m1 * m2 + m2 * m3 - 3 * m1 * m3) / D;
        float a3 = g * (m3 * (m1 + m2) - 4 * m1 * m2) / D;
        float aP = -a3;

        //tensiones en N
        float T_B = 4 * g * m1 * m2 * m3 / D;
        float T_A = 2 * T_B;

        //velocidades en m/s (parten del reposo)
        AlmacenDatosRAM.v1 = a1 * tiempo;
        AlmacenDatosRAM.v2 = a2 * tiempo;
        AlmacenDatosRAM.v3 = a3 * tiempo;
        AlmacenDatosRAM.vP = aP * tiempo;

        //desplazamientos en metros
        float d1 = 0.5f * a1 * tiempo * tiempo;
        float d2 = 0.5f * a2 * tiempo * tiempo;
        float d3 = 0.5f * a3 * tiempo * tiempo;
        float dP = 0.5f * aP * tiempo * tiempo;

        AlmacenDatosRAM.desplazamiento_m1_en_metros = d1;
        AlmacenDatosRAM.desplazamiento_m2_en_metros = d2;
        AlmacenDatosRAM.desplazamiento_m3_en_metros = d3;
        AlmacenDatosRAM.desplazamiento_P_en_metros = dP;

        //posiciones en metros
        AlmacenDatosRAM.y1_en_metros = AlmacenDatosRAM.yi1_en_metros + d1;
        AlmacenDatosRAM.y2_en_metros = AlmacenDatosRAM.yi2_en_metros + d2;
        AlmacenDatosRAM.y3_en_metros = AlmacenDatosRAM.yi3_en_metros + d3;
        AlmacenDatosRAM.yP_en_metros = AlmacenDatosRAM.yiP_en_metros + dP;

        /*
         Convertir m a pixeles
        */
        float f = AlmacenDatosRAM.factorConversion_metroApixel;
        AlmacenDatosRAM.desplazamiento_m1_en_pixeles = f * d1;
        AlmacenDatosRAM.desplazamiento_m2_en_pixeles = f * d2;
        AlmacenDatosRAM.desplazamiento_m3_en_pixeles = f * d3;
        AlmacenDatosRAM.desplazamiento_P_en_pixeles = f * dP;

        AlmacenDatosRAM.y1_en_pixeles = AlmacenDatosRAM.yi1_en_pixeles + f * d1;
        AlmacenDatosRAM.y2_en_pixeles = AlmacenDatosRAM.yi2_en_pixeles + f * d2;
        AlmacenDatosRAM.y3_en_pixeles = AlmacenDatosRAM.yi3_en_pixeles + f * d3;
        AlmacenDatosRAM.yP_en_pixeles = AlmacenDatosRAM.yiP_en_pixeles + f * dP;

        /*
         Desplazamientos angulares (grados, positivo = horario en pantalla).
         - Poleas fijas: la cuerda A avanza lo mismo que baja m3.
         - Polea P: gira según el desplazamiento de m2 RELATIVO a P.
        */
        float teta_fijas = (float) Math.toDegrees(f * d3 / AlmacenDatosRAM.radio);
        float teta_P = (float) Math.toDegrees(f * (d2 - dP) / AlmacenDatosRAM.radio_P);

        //enviar resultados a AlmacenDatosRAM
        AlmacenDatosRAM.a1 = a1;
        AlmacenDatosRAM.a2 = a2;
        AlmacenDatosRAM.a3 = a3;
        AlmacenDatosRAM.aP = aP;

        AlmacenDatosRAM.T_A = T_A;
        AlmacenDatosRAM.T_B = T_B;

        AlmacenDatosRAM.teta_fijas = teta_fijas;
        AlmacenDatosRAM.teta_P = teta_P;

        AlmacenDatosRAM.tiempo = tiempo;

    }

    private void factorConversion() {

        /*
        Para dar una equivalencia de pixeles
        en metros se asumirá que 2 m equivalen
        al ALTO de la pantalla (en posición
        LANSCAPE) en pixeles (Figura 12B). Con base
        en esto el factor de conversion de metros
        a pixeles es:

        factorConversion_metroApixel= (ALTO en pixeles/ 2 metros)
        factorConversion_pixelAmetro= (2 metros / ALTO en pixeles)

        */

        AlmacenDatosRAM.factorConversion_metroApixel = CR.pcApxY(100f) / 2f;

        AlmacenDatosRAM.factorConversion_pixelAmetro = 2f / CR.pcApxY(100f);

    }

}
