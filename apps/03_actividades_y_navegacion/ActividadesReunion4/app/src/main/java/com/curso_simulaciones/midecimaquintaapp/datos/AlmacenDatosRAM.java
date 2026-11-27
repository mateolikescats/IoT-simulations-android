package com.curso_simulaciones.midecimaquintaapp.datos;

/**
 * Pequeña "base de datos" no persistente en memoria RAM.
 * Se borra al cerrar/destruir definitivamente la app.
 * Almacena, de forma pública y estática, el historial de
 * los métodos del ciclo de vida por los que ha pasado la app.
 */
public class AlmacenDatosRAM {
    public static String mensaje = "Ciclo de Vida de una app Android";
}
