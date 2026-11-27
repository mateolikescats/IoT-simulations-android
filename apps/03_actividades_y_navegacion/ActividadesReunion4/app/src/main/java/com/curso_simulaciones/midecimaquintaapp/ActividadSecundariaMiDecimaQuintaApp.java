package com.curso_simulaciones.midecimaquintaapp;

import android.app.Activity;
import android.graphics.Color;
import android.os.Bundle;
import android.widget.LinearLayout;
import android.widget.Toast;
import android.view.ViewGroup;
import com.curso_simulaciones.midecimaquintaapp.datos.AlmacenDatosRAM;

public class ActividadSecundariaMiDecimaQuintaApp extends Activity {
    private String metodo_ciclo_vida;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        metodo_ciclo_vida = "onCreate ActividadSecundaria";
        Toast.makeText(this, metodo_ciclo_vida, Toast.LENGTH_SHORT).show();
        AlmacenDatosRAM.mensaje = AlmacenDatosRAM.mensaje + "\n\n" + metodo_ciclo_vida;

        crearElementosGUI();
        ViewGroup.LayoutParams parametro_layout_principal = new ViewGroup.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.MATCH_PARENT);
        setContentView(gui(), parametro_layout_principal);
        eventos();
    }

    private void crearElementosGUI() {
        // Implement as needed
    }

    private LinearLayout gui() {
        LinearLayout linear_principal = new LinearLayout(this);
        linear_principal.setBackgroundColor(Color.YELLOW);
        return linear_principal;
    }

    private void eventos() {
        // Implement as needed
    }

    @Override
    protected void onStart() {
        super.onStart();
        metodo_ciclo_vida = "onStart ActividadSecundaria";
        Toast.makeText(this, metodo_ciclo_vida, Toast.LENGTH_SHORT).show();
        AlmacenDatosRAM.mensaje = AlmacenDatosRAM.mensaje + "\n\n" + metodo_ciclo_vida;
    }

    @Override
    protected void onRestart() {
        super.onRestart();
        metodo_ciclo_vida = "onRestart ActividadSecundaria";
        Toast.makeText(this, metodo_ciclo_vida, Toast.LENGTH_SHORT).show();
        AlmacenDatosRAM.mensaje = AlmacenDatosRAM.mensaje + "\n\n" + metodo_ciclo_vida;
    }

    @Override
    protected void onResume() {
        super.onResume();
        metodo_ciclo_vida = "onResume ActividadSecundaria";
        Toast.makeText(this, metodo_ciclo_vida, Toast.LENGTH_SHORT).show();
        AlmacenDatosRAM.mensaje = AlmacenDatosRAM.mensaje + "\n\n" + metodo_ciclo_vida;
    }

    @Override
    protected void onPause() {
        metodo_ciclo_vida = "onPause ActividadSecundaria";
        Toast.makeText(this, metodo_ciclo_vida, Toast.LENGTH_SHORT).show();
        AlmacenDatosRAM.mensaje = AlmacenDatosRAM.mensaje + "\n\n" + metodo_ciclo_vida;
        super.onPause();
    }

    @Override
    protected void onStop() {
        metodo_ciclo_vida = "onStop ActividadSecundaria";
        Toast.makeText(this, metodo_ciclo_vida, Toast.LENGTH_SHORT).show();
        AlmacenDatosRAM.mensaje = AlmacenDatosRAM.mensaje + "\n\n" + metodo_ciclo_vida;
        super.onStop();
    }

    @Override
    protected void onDestroy() {
        metodo_ciclo_vida = "onDestroy ActividadSecundaria";
        Toast.makeText(this, metodo_ciclo_vida, Toast.LENGTH_SHORT).show();
        AlmacenDatosRAM.mensaje = AlmacenDatosRAM.mensaje + "\n\n" + metodo_ciclo_vida;
        super.onDestroy();
    }
}
