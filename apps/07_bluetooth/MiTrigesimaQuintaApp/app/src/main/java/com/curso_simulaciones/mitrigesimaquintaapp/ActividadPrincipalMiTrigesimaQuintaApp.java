package com.curso_simulaciones.mitrigesimaquintaapp;

import android.Manifest;
import android.annotation.TargetApi;
import android.app.Activity;
import android.bluetooth.BluetoothAdapter;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.core.app.ActivityCompat;

import com.curso_simulaciones.mitrigesimaquintaapp.actividades_secundarias.ActividadComunicacion;
import com.curso_simulaciones.mitrigesimaquintaapp.datos.AlmacenDatosRAM;
import com.curso_simulaciones.mitrigesimaquintaapp.utilidades.Boton;

public class ActividadPrincipalMiTrigesimaQuintaApp extends Activity {

    private Boton entrar, salir;
    private BluetoothAdapter BA;
    LinearLayout linear_layout_segunda_fila;


    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        gestionarResolucion();

        //para crear elementos de la GUI
        crearElementosGUI();

        /*
        Para informar cómo se debe pegar el administrador de
        diseño LinearLayout obtenido con el método crearGui()
        */
        ViewGroup.LayoutParams parametro_layout_principal = new ViewGroup.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT);

        //pegar el contenedor con la GUI
        this.setContentView(crearGUI(), parametro_layout_principal);

        eventos();

        //permisos
        verificacionPermisos();

    }//fin del método onCreate


    /*Método auxiliar para asuntos de resolución*/
    private void gestionarResolucion() {

        //independencia de la resolución de la pantalla
        DisplayMetrics displayMetrics = this.getApplicationContext().getResources().getDisplayMetrics();
        int alto = displayMetrics.heightPixels;
        int ancho = displayMetrics.widthPixels;
        AlmacenDatosRAM.ancho = ancho;
        AlmacenDatosRAM.alto = alto;

        int dimensionReferencia;

        //tomar el menor valor entre alto y ancho de pantalla
        if (alto > ancho) {
            dimensionReferencia = ancho;
        } else {
            dimensionReferencia = alto;
        }

        AlmacenDatosRAM.dimensionReferencia = dimensionReferencia;

        //una estimación de un buen tamaño
        int tamanoLetra = dimensionReferencia / 20;

        //tamano de letra para usar acomodado a la resolución de pantalla
        int tamanoLetraResolucionIncluida = (int) (tamanoLetra / displayMetrics.scaledDensity);

        //guardar en el almacen de datos para que otras clases la accedan fácilmente
        AlmacenDatosRAM.tamanoLetraResolucionIncluida = tamanoLetraResolucionIncluida;

    }


    private void crearElementosGUI() {

        entrar = new Boton(this);
        entrar.setImagen(R.drawable.entrar);

        salir = new Boton(this);
        salir.setImagen(R.drawable.salir);

    }


    /*método responsable de administrar el diseño de la GUI*/
    private LinearLayout crearGUI() {

        LinearLayout linear_layout_principal = new LinearLayout(this);
        linear_layout_principal.setOrientation(LinearLayout.VERTICAL);
        linear_layout_principal.setGravity(Gravity.CENTER_HORIZONTAL);
        linear_layout_principal.setGravity(Gravity.FILL);
        linear_layout_principal.setBackgroundColor(Color.WHITE);
        linear_layout_principal.setWeightSum(10);

        //LinearLayout primera fila
        LinearLayout linear_layout_primera_fila = new LinearLayout(this);
        linear_layout_primera_fila.setOrientation(LinearLayout.HORIZONTAL);
        linear_layout_primera_fila.setGravity(Gravity.FILL);
        linear_layout_primera_fila.setBackgroundColor(Color.WHITE);
        LinearLayout.LayoutParams parametros_primera_fila = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, 0);//ViewGroup.LayoutParams.WRAP_CONTENT);
        parametros_primera_fila.weight = 8.0f;
        linear_layout_primera_fila.setLayoutParams(parametros_primera_fila);

        //fondo primera fila
        Drawable fondo = getResources().getDrawable(R.drawable.comunicacion_cliente_servidor);
        linear_layout_primera_fila.setBackgroundDrawable(fondo);

        //LinearLayout segunda fila
        linear_layout_segunda_fila = new LinearLayout(this);
        linear_layout_segunda_fila.setOrientation(LinearLayout.HORIZONTAL);
        linear_layout_segunda_fila.setGravity(Gravity.FILL);
        LinearLayout.LayoutParams parametros_segunda_fila = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, 0);
        parametros_segunda_fila.weight = 2.0f;
        linear_layout_segunda_fila.setWeightSum(1.0f);
        linear_layout_segunda_fila.setLayoutParams(parametros_segunda_fila);

        LinearLayout.LayoutParams parametros_pegado_boton = new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.MATCH_PARENT);
        parametros_pegado_boton.weight = 1.0f;
        entrar.setLayoutParams(parametros_pegado_boton);
        salir.setLayoutParams(parametros_pegado_boton);
        linear_layout_segunda_fila.addView(entrar);
        //linear_layout_segunda_fila.addView(salir);

        linear_layout_principal.addView(linear_layout_primera_fila);
        linear_layout_principal.addView(linear_layout_segunda_fila);

        return linear_layout_principal;

    }


    private void eventos() {

        entrar.setOnClickListener(new View.OnClickListener() {

            public void onClick(View v) {

                if (!permisosBluetoothConcedidos()) {
                    Toast.makeText(ActividadPrincipalMiTrigesimaQuintaApp.this, "Primero conceda los permisos de Bluetooth", Toast.LENGTH_LONG).show();
                    verificacionPermisos();
                    return;
                }

                lanzarActividadComunicacion();
                //después de lanzar la actividad para que el aviso del sistema quede encima
                activarBluetooth();
                linear_layout_segunda_fila.removeAllViews();
                linear_layout_segunda_fila.addView(salir);

            }
        });

        salir.setOnClickListener(new View.OnClickListener() {

            public void onClick(View v) {

                finish();

            }
        });

    }


    /*
     Desde Android 13 BluetoothAdapter.enable() ya no enciende el Bluetooth:
     se le pide al usuario que lo encienda con el aviso del sistema
     (ACTION_REQUEST_ENABLE), que funciona en todas las versiones.
     */
    private void activarBluetooth() {

        BA = BluetoothAdapter.getDefaultAdapter();

        if (BA == null) {
            Toast.makeText(this, "SU DISPOSITIVO NO TIENE BLUETOOTH", Toast.LENGTH_LONG).show();
            return;
        }

        try {
            //activar bluetooth si está desactivado
            if (!BA.isEnabled()) {
                Intent intent = new Intent(BluetoothAdapter.ACTION_REQUEST_ENABLE);
                startActivity(intent);
            }
        } catch (SecurityException e) {
            Toast.makeText(this, "Permiso de Bluetooth denegado", Toast.LENGTH_LONG).show();
        }

    }


    private void lanzarActividadComunicacion() {

        Intent intent = new Intent(this, ActividadComunicacion.class);
        startActivity(intent);

    }


    protected void onPause() {

        super.onPause();

    }


    protected void onDestroy() {

        super.onDestroy();

        /*
         Se apaga el Bluetooth al salir, como en el módulo.
         Desde Android 13 el sistema ya no permite que una app lo apague:
         en esas versiones el usuario lo apaga si lo desea.
         */
        if (BA != null && Build.VERSION.SDK_INT < Build.VERSION_CODES.TIRAMISU) {
            try {
                BA.disable();
            } catch (SecurityException e) {
            }
        }

        AlmacenDatosRAM.conexion_bluetooth = "   ";
        finish();

    }


    private boolean permisosBluetoothConcedidos() {

        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.S)
            return true;

        return checkSelfPermission(Manifest.permission.BLUETOOTH_CONNECT) == PackageManager.PERMISSION_GRANTED
                && checkSelfPermission(Manifest.permission.BLUETOOTH_SCAN) == PackageManager.PERMISSION_GRANTED;

    }


    /*
    A partir de Android 12 es necesario agregar estos permisos para usar el Bluetooth.
    En Android 6 a 11 la búsqueda de dispositivos nuevos exige el permiso de ubicación.
     */
    private void verificacionPermisos() {

        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.S) {

            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M
                    && checkSelfPermission(Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED) {

                ActivityCompat.requestPermissions(ActividadPrincipalMiTrigesimaQuintaApp.this,
                        new String[]{Manifest.permission.ACCESS_FINE_LOCATION},
                        101);

            }

        } else {

            int hasReadWritePermission = checkSelfPermission(Manifest.permission.BLUETOOTH_CONNECT);
            int hasBluetoothScan = checkSelfPermission(Manifest.permission.BLUETOOTH_SCAN);

            if (hasReadWritePermission != PackageManager.PERMISSION_GRANTED || hasBluetoothScan != PackageManager.PERMISSION_GRANTED) {

                /* Request user permissions in runtime */
                ActivityCompat.requestPermissions(ActividadPrincipalMiTrigesimaQuintaApp.this,
                        new String[]{
                                Manifest.permission.BLUETOOTH_ADVERTISE,
                                Manifest.permission.BLUETOOTH_SCAN,
                                Manifest.permission.BLUETOOTH_CONNECT
                        },
                        100);

            }
        }
    }


    @TargetApi(23)
    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);

        switch (requestCode) {

            case 100:

                boolean todos = grantResults.length > 0;
                for (int resultado : grantResults)
                    todos = todos && resultado == PackageManager.PERMISSION_GRANTED;

                if (!todos) {
                    Toast.makeText(ActividadPrincipalMiTrigesimaQuintaApp.this, "Permiso denegado.", Toast.LENGTH_SHORT).show();
                    finish();
                }
                return;

            case 101:

                if (grantResults.length == 0 || grantResults[0] != PackageManager.PERMISSION_GRANTED) {
                    Toast.makeText(ActividadPrincipalMiTrigesimaQuintaApp.this,
                            "Sin permiso de ubicación sólo se verán los dispositivos ya emparejados", Toast.LENGTH_LONG).show();
                }
                return;
        }
    }

}
