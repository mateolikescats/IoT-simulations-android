package com.curso_simulaciones.mitrigesimaterceraapp.datos;

public class AlmacenDatosRAM {

    public static int dimensioReferencia, alto, ancho;
    public static int tamanoLetraResolucionIncluida;
    public static String path;
    public static int n;
    /*
     MiTrigesimaSegundaApp permite tomar hasta 2 000 datos
     (más la primera fila), por eso los arreglos tienen
     espacio para todos
     */
    public static double[] x = new double[2100];
    public static double[] y = new double[2100];

}
