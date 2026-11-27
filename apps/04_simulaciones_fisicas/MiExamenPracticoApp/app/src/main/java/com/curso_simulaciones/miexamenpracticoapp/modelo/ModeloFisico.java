package com.curso_simulaciones.miexamenpracticoapp.modelo;

import com.curso_simulaciones.miexamenpracticoapp.datos.AlmacenDatosRAM;

public class ModeloFisico {

    public ModeloFisico() {

    }

    /*
      Calcula el estado de los tres rodillos y lleva
      los datos a la clase AlmacenDatosRAM
    */
    public void setEstadoSistema(float tiempo) {

        float frecuencia = AlmacenDatosRAM.frecuencia;
        //frecuencia angular en rad/s
        float omega = (float) (2 * Math.PI * frecuencia);

        /*
         Rodillo 1: sólo rota con velocidad angular constante
         teta = omega*t (convertido a grados)
        */
        float teta_1 = (float) Math.toDegrees(omega * tiempo);

        /*
         Rodillo 2: sólo se traslada (oscilación horizontal)
         x = A sen(omega*t)
        */
        float desplazamiento_2 = (float) (AlmacenDatosRAM.amplitud_2 * Math.sin(omega * tiempo));

        /*
         Rodillo 3: se traslada y rota a la vez (rueda sin deslizar)
         x = A sen(omega*t)   y   teta = x/R (convertido a grados)
        */
        float desplazamiento_3 = (float) (AlmacenDatosRAM.amplitud_3 * Math.sin(omega * tiempo));
        float teta_3 = (float) Math.toDegrees(desplazamiento_3 / AlmacenDatosRAM.radio_3);

        //enviar resultados a AlmacenDatosRAM
        AlmacenDatosRAM.teta_1 = teta_1;
        AlmacenDatosRAM.desplazamiento_2_en_pixeles = desplazamiento_2;
        AlmacenDatosRAM.desplazamiento_3_en_pixeles = desplazamiento_3;
        AlmacenDatosRAM.teta_3 = teta_3;
        AlmacenDatosRAM.tiempo = tiempo;

    }
}
