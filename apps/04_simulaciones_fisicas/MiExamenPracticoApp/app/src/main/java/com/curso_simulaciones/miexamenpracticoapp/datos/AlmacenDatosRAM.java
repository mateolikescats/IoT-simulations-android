package com.curso_simulaciones.miexamenpracticoapp.datos;

public class AlmacenDatosRAM {
    public static float ancho_pantalla, alto_pantalla;
    public static int tamanoLetraResolucionIncluida;

    //frecuencia del movimiento en Hz (vueltas o ciclos por segundo)
    public static float frecuencia = 0.25f;

    public static float tiempo;//en s

    //radios de los rodillos en pixeles
    public static float radio_1, radio_2, radio_3;

    //amplitud de las traslaciones en pixeles
    public static float amplitud_2, amplitud_3;

    //rodillo 1: sólo rota (grados)
    public static float teta_1;

    //rodillo 2: sólo se traslada (pixeles)
    public static float desplazamiento_2_en_pixeles;

    //rodillo 3: se traslada (pixeles) y rota (grados)
    public static float desplazamiento_3_en_pixeles;
    public static float teta_3;
}
