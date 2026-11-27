package com.curso_simulaciones.mitrigesimaquintaapp.actividades_secundarias;

import android.app.Activity;
import android.os.Bundle;

import com.curso_simulaciones.mitrigesimaquintaapp.datos.AlmacenDatosRAM;
import com.example.comunicaciones.ScannerBluetooth;

public class ActividadEscaneoDispositivos extends Activity {

    ScannerBluetooth scanear;


    //@Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        scanear = new ScannerBluetooth(this);
        scanear.descubriendoDispositivos();

    }


    @Override
    public void onPause() {

        super.onPause();

        //si se sale sin escoger dispositivo se conserva la dirección anterior
        if (scanear.direccion != null)
            AlmacenDatosRAM.direccion = scanear.direccion;

    }

}
