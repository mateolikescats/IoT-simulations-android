package com.curso_simulaciones.mitrigesimacuartaapp.datos;

import android.app.Activity;
import android.os.Environment;
import android.widget.Toast;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Vector;

public class GuardarDatosPersistentesTXT {

    /*
     El vector es similar a un arreglo []
     con la diferencia que el mismo se redimensiona
     al doble de su tamaño cuando se llena (se duplica).
     Además, proporciona métodos adicionales
     para añadir, eliminar elementos, e insertar
     elementos entre otros dos existentes.
     Se pueden guardar objetos de diferentes tipo.
    */
    private Vector almacen_datos = new Vector();


    /**
     * Constructor del Manejador de   Archivos
     */
    public GuardarDatosPersistentesTXT() {

    }


    /**
     * Para recibir los datos que se grabarán
     * en archivo .txt en una carpeta definida
     * por el usuario en un documento.
     * Serán seis columnas: # del dato, tiempo, ax, ay, az, a.
     *
     * @param numeroDato
     * @param tiempo
     * @param ax
     * @param ay
     * @param az
     * @param a
     */
    public void llenarDatos(int numeroDato, float tiempo, float ax, float ay, float az, float a) {

        almacen_datos.addElement(numeroDato + "\t" + tiempo + "\t" + ax + "\t" + ay + "\t" + az + "\t" + a + "\r\n");

    }


    /**
     * Para borrar los datos. Estos no serán
     * guardados en el arcivo .txt.
     */
    public void borrarDatos() {

        almacen_datos.removeAllElements();

    }


    /**
     * Para guradar los datos en formato .txt
     *
     * @param actividad
     * @param carpeta
     */
    public void guardar(Activity actividad, String carpeta) {

        Date date = new Date();
        /*
         El nombre del archivo no lleva ":" (dos puntos):
         el almacenamiento externo de Android no acepta ese
         carácter en los nombres de archivo
         */
        DateFormat hora_fecha = new SimpleDateFormat("yy-MM-dd_HH-mm-ss");

        try {
            /*
              Paso 1 y Paso 2: Crear y abrir flujo de salida
              Esto es, crear y abrir el canal de salida
            */
            String marca = hora_fecha.format(date).toString();
            String nombre_archivo = "datos_" + marca + ".txt";

            File file = null;
            File path = null;

            if (android.os.Build.VERSION.SDK_INT < android.os.Build.VERSION_CODES.Q) {
                //versiones inferiores a Android 10
                path = new File(Environment.getExternalStorageDirectory(), carpeta);

            } else {
                //versiones desde Android 10 en adelante
                path = new File(actividad.getExternalFilesDir(null), carpeta);
            }

            file = new File(path, nombre_archivo);
            FileOutputStream flujoSalida = new FileOutputStream(file);

            /*
             Agregar filtro. En este caso se le pasa a
             OutputStreamWriter para que escriba
           */
            OutputStreamWriter escritor = new OutputStreamWriter(flujoSalida);//fos);

            /*
              Paso 3: Escribir información mientras haya
            */
            // Escribimos el String en el archivo
            for (int i = 0; i < almacen_datos.size(); i = i + 1) {

                escritor.write((String) almacen_datos.get(i));

            }

            /*
            Paso 4: cerrar canal
           */
            escritor.flush();
            escritor.close();

            // Mostramos que se ha guardado
            String aviso = "Los datos fueron guardados en la carpeta:" + "\n" +
                    "Mis archivos/" + carpeta + "\n" + nombre_archivo;
            Toast.makeText(actividad, aviso, Toast.LENGTH_LONG).show();

        } catch (IOException ex) {

            ex.printStackTrace();
            Toast.makeText(actividad, "No se pudo guardar el archivo", Toast.LENGTH_LONG).show();

        }

    }

}
