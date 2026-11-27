package com.curso_simulaciones.mitrigesimacuartaapp.datos;

public class AlmacenDatosRAM {

    public static int dimensioReferencia, alto, ancho;
    public static int tamanoLetraResolucionIncluida;
    /*
     Última medida del acelerómetro: {ax, ay, az, a} en m/s2.
     Se reemplaza el arreglo completo en cada evento del sensor para
     que el hilo de muestreo siempre lea las cuatro de la misma medida.
     */
    public static volatile float[] aceleracionActual = new float[4];
    public static boolean configurar;
    public static int periodoMuestreo = 500;//en ms
    public static int nDatos = 50;
    public static String path;

}
