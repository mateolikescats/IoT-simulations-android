package com.curso_simulaciones.mivigesimasegundaapp.controlador;

import android.app.Activity;
import android.graphics.Color;
import android.os.Bundle;
import android.view.ViewGroup;
import android.widget.LinearLayout;

import com.curso_simulaciones.mivigesimasegundaapp.datos.AlmacenDatosRAM;
import com.curso_simulaciones.mivigesimasegundaapp.vista.CR;
import com.curso_simulaciones.mivigesimasegundaapp.vista.Pizarra;
import com.curso_simulaciones.simulphysics.objetos_laboratorio.CuerpoRectangular;
import com.curso_simulaciones.simulphysics.objetos_laboratorio.Cuerda;
import com.curso_simulaciones.simulphysics.objetos_laboratorio.Marca;
import com.curso_simulaciones.simulphysics.objetos_laboratorio.Masa;
import com.curso_simulaciones.simulphysics.objetos_laboratorio.ObjetoLaboratorio;
import com.curso_simulaciones.simulphysics.objetos_laboratorio.Polea;

public class ActividadControladora extends Activity {

    private Pizarra pizarra;

    private ObjetoLaboratorio[] objetos = new ObjetoLaboratorio[17];

    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        gestionarResolucion();

        crearElementosGUI();

        ViewGroup.LayoutParams parametro_layout_principal = new ViewGroup.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT);

        this.setContentView(crearGUI(), parametro_layout_principal);

    }

    /*Método auxiliar para asuntos de resolución*/
    private void gestionarResolucion() {

        CR.anchoPizarra = AlmacenDatosRAM.ancho_pantalla;
        CR.altoPizarra = AlmacenDatosRAM.alto_pantalla;

    }

    /*método responsable de la creación de los elementos de la GUI*/
    private void crearElementosGUI() {

        pizarra = new Pizarra(this);
        pizarra.setBackgroundColor(Color.WHITE);

        crearObjetosLaboratorio();

    }

    /*método responsable de administrar el diseño de la GUI*/
    private LinearLayout crearGUI() {

        LinearLayout linear_principal = new LinearLayout(this);
        linear_principal.setOrientation(LinearLayout.VERTICAL);
        linear_principal.addView(pizarra);

        return linear_principal;

    }

    /*
     Escena física de la Tarea #6. Todas las coordenadas están en porcentaje
     del ancho (X) y del alto (Y) de la pantalla, y las longitudes en porcentaje
     del menor entre ambos, de modo que la escena se adapta a cada dispositivo.
    */
    private void crearObjetosLaboratorio() {

        //bloque amarillo grande (centro y dimensiones en %)
        CuerpoRectangular bloque = new CuerpoRectangular(CR.pcApxX(50.8f), CR.pcApxY(47.7f), CR.pcApxX(38.4f), CR.pcApxY(62f));
        bloque.setColor(Color.rgb(250, 210, 20));
        objetos[0] = bloque;

        //base negra sobre la que descansa el bloque
        CuerpoRectangular base = new CuerpoRectangular(CR.pcApxX(49.65f), CR.pcApxY(84.15f), CR.pcApxX(77.5f), CR.pcApxY(10.9f));
        base.setColor(Color.BLACK);
        objetos[1] = base;

        //cuerdas rojas (superior, laterales y las que sostienen las masas)
        float radioPolea = CR.pcApxL(4.4f);
        float radioPoleaP = CR.pcApxL(3.8f);
        float yPoleas = CR.pcApxY(13.9f);
        float xPoleaIzq = CR.pcApxX(27.1f);
        float xPoleaDer = CR.pcApxX(75.1f);
        float yP = CR.pcApxY(43.7f);
        float xP = CR.pcApxX(22.7f);

        Cuerda cuerdaSuperior = new Cuerda(xPoleaIzq, yPoleas - radioPolea, xPoleaDer, yPoleas - radioPolea);
        Cuerda cuerdaIzquierda = new Cuerda(xPoleaIzq - radioPolea, yPoleas, xP, yP - radioPoleaP);
        Cuerda cuerdaDerecha = new Cuerda(xPoleaDer + radioPolea, yPoleas, CR.pcApxX(79.5f), CR.pcApxY(40.6f));
        Cuerda cuerdaM1 = new Cuerda(CR.pcApxX(18.9f), CR.pcApxY(43.7f), CR.pcApxX(18.9f), CR.pcApxY(50.6f));
        Cuerda cuerdaM2 = new Cuerda(CR.pcApxX(26.5f), CR.pcApxY(43.7f), CR.pcApxX(26.5f), CR.pcApxY(59.6f));
        Cuerda[] cuerdas = {cuerdaSuperior, cuerdaIzquierda, cuerdaDerecha, cuerdaM1, cuerdaM2};
        for (int i = 0; i < cuerdas.length; i++) {
            cuerdas[i].setColor(Color.RED);
            cuerdas[i].setGrosorLinea(CR.pcApxL(0.6f));
            objetos[2 + i] = cuerdas[i];
        }

        //poleas azules fijas en las esquinas superiores del bloque
        //el eje (soporte) de 0° es la vertical (eje y); el ángulo positivo gira en sentido horario
        Polea poleaIzquierda = new Polea(xPoleaIzq, yPoleas, radioPolea);
        poleaIzquierda.setColor(Color.BLUE);
        poleaIzquierda.setGrosorLinea(CR.pcApxL(0.5f));
        poleaIzquierda.setSoportePolea(true);
        poleaIzquierda.rotarEje(-45);
        objetos[7] = poleaIzquierda;

        Polea poleaDerecha = new Polea(xPoleaDer, yPoleas, radioPolea);
        poleaDerecha.setColor(Color.BLUE);
        poleaDerecha.setGrosorLinea(CR.pcApxL(0.5f));
        poleaDerecha.setSoportePolea(true);
        poleaDerecha.rotarEje(45);
        objetos[8] = poleaDerecha;

        //polea verde móvil que sostiene m1 y m2
        Polea poleaP = new Polea(xP, yP, radioPoleaP);
        poleaP.setColor(Color.rgb(0, 150, 0));
        poleaP.setGrosorLinea(CR.pcApxL(0.5f));
        objetos[9] = poleaP;

        //masas m1, m2 y m3
        Masa m1 = new Masa(CR.pcApxX(18.9f), CR.pcApxY(54.3f), CR.pcApxX(2.7f), CR.pcApxY(7.4f));
        m1.setColor(Color.BLACK);
        objetos[10] = m1;

        Masa m2 = new Masa(CR.pcApxX(26.2f), CR.pcApxY(63.3f), CR.pcApxX(2.7f), CR.pcApxY(7.4f));
        m2.setColor(Color.BLACK);
        objetos[11] = m2;

        Masa m3 = new Masa(CR.pcApxX(79.6f), CR.pcApxY(44.3f), CR.pcApxX(2.7f), CR.pcApxY(7.4f));
        m3.setColor(Color.BLACK);
        objetos[12] = m3;

        //etiquetas
        Marca etiquetaP = new Marca("P", CR.pcApxX(15.5f), CR.pcApxY(38.5f));
        etiquetaP.setColor(Color.BLACK);
        etiquetaP.setTamano(CR.pcApxL(3.2f));
        objetos[13] = etiquetaP;

        Marca etiquetaM1 = new Marca("m1", CR.pcApxX(9f), CR.pcApxY(55f));
        etiquetaM1.setColor(Color.BLACK);
        etiquetaM1.setTamano(CR.pcApxL(3.2f));
        objetos[14] = etiquetaM1;

        Marca etiquetaM2 = new Marca("m2", CR.pcApxX(19.5f), CR.pcApxY(64.5f));
        etiquetaM2.setColor(Color.BLACK);
        etiquetaM2.setTamano(CR.pcApxL(3.2f));
        objetos[15] = etiquetaM2;

        Marca etiquetaM3 = new Marca("m3", CR.pcApxX(71.8f), CR.pcApxY(45.5f));
        etiquetaM3.setColor(Color.BLACK);
        etiquetaM3.setTamano(CR.pcApxL(3.2f));
        objetos[16] = etiquetaM3;

        pizarra.setEstadoEscena(objetos);

    }

}
