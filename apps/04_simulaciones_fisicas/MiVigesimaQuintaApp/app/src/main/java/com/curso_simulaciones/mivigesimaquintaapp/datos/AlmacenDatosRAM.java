package com.curso_simulaciones.mivigesimaquintaapp.datos;

public class AlmacenDatosRAM {

    public static float ancho_pantalla, alto_pantalla;
    public static int tamanoLetraResolucionIncluida;

    //masas en kg
    public static float m1, m2, m3;

    //radios de las poleas en pixeles
    //radio: poleas fijas (azules), radio_P: polea móvil P (verde)
    public static float radio, radio_P;

    //factor de conversión: 100 % del alto de la pizarra = 2 m
    public static float factorConversion_metroApixel, factorConversion_pixelAmetro;

    public static float tiempo;

    //aceleraciones de m1, m2, m3 y de la polea P en m/s2 (eje Y hacia abajo)
    public static float a1, a2, a3, aP;

    //velocidades en m/s
    public static float v1, v2, v3, vP;

    //tensiones en N
    //T_B: cuerda inferior (une m1 y m2 pasando por P)
    //T_A: cuerda superior (une P y m3 pasando por las poleas fijas)
    public static float T_A = 0, T_B = 0;

    /*
     desplazamiento angular (grados)
     de rotación de las poleas
     */
    public static float teta_fijas, teta_P;

    //abscisas (constantes) en pixeles respecto al origen de la pizarra
    public static float x1_en_pixeles, x2_en_pixeles, x3_en_pixeles, xP_en_pixeles;

    //posiciones iniciales
    public static float yi1_en_metros, yi2_en_metros, yi3_en_metros, yiP_en_metros;
    public static float yi1_en_pixeles, yi2_en_pixeles, yi3_en_pixeles, yiP_en_pixeles;

    //posiciones actuales
    public static float y1_en_metros, y2_en_metros, y3_en_metros, yP_en_metros;
    public static float y1_en_pixeles, y2_en_pixeles, y3_en_pixeles, yP_en_pixeles;

    //desplazamientos
    public static float desplazamiento_m1_en_metros, desplazamiento_m2_en_metros,
            desplazamiento_m3_en_metros, desplazamiento_P_en_metros;
    public static float desplazamiento_m1_en_pixeles, desplazamiento_m2_en_pixeles,
            desplazamiento_m3_en_pixeles, desplazamiento_P_en_pixeles;

    /*
     Límites geométricos en metros (para que los bloques no
     golpeen las poleas ni el piso)
     */
    public static float y_piso_en_metros;
    public static float alto_bloque_en_metros;
    public static float radio_en_metros, radio_P_en_metros;
}
