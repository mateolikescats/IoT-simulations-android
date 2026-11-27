package com.curso_simulaciones.miquintaapp

import android.app.Activity
import android.content.pm.ActivityInfo
import android.graphics.Color
import android.os.Bundle
import android.view.Gravity
import android.view.ViewGroup
import android.widget.LinearLayout
import com.curso_simulaciones.miquintaapp.componentes.GaugeSimple

/**
 * Actividad Principal de MiQuintaApp (Tarea 1) en Kotlin.
 * Despliega 3 tacómetros responsivos basados en el diseño de la Figura 46.
 */
class ActividadPrincipalMiQuintaApp : Activity() {

    private lateinit var tacometro1: GaugeSimple
    private lateinit var tacometro2: GaugeSimple
    private lateinit var tacometro3: GaugeSimple

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Orientación horizontal fija
        requestedOrientation = ActivityInfo.SCREEN_ORIENTATION_LANDSCAPE

        // Crear instancias de los elementos
        crearElementosGui()

        // Parámetro de ajuste a pantalla completa
        val parametroLayoutPrincipal = ViewGroup.LayoutParams(
            ViewGroup.LayoutParams.MATCH_PARENT,
            ViewGroup.LayoutParams.MATCH_PARENT
        )

        // Asignar contenido
        setContentView(crearGui(), parametroLayoutPrincipal)
    }

    private fun crearElementosGui() {
        // =========================================================================
        // --- Tacómetro 1: IDÉNTICO A LA FIGURA 46 (Campo Magnético en Gauss) ---
        // =========================================================================
        tacometro1 = GaugeSimple(this).apply {
            setBackgroundColor(Color.BLACK)
            setColorFondo(Color.BLACK)
            setColorBordeExterior(Color.RED)
            setColorAguja(Color.RED)
            setColorNumeros(Color.WHITE)
            setColorCero(Color.RED)
            setColorLineas(Color.WHITE)
            // Sectores: Verde (izq), Amarillo (centro), Azul (der)
            setColorEscala(
                Color.rgb(0, 200, 0),      // Verde
                Color.YELLOW,               // Amarillo
                Color.rgb(0, 100, 255)      // Azul
            )
            setAngulosSectores(60, 40, 170)
            setUnidades("Gauss")
            setRango(-20f, 40f)
            setMedida(32f)
            // Insignia digital amarilla
            setColorBordeInsignia(Color.rgb(230, 215, 0))
            setColorFondoInsignia(Color.BLACK)
            setColorNumeroDespliegue(Color.rgb(230, 215, 0))
            setColorUnidades(Color.rgb(230, 215, 0))
        }

        // =========================================================================
        // --- Tacómetro 2: Humedad Relativa (% HR) ---
        // =========================================================================
        tacometro2 = GaugeSimple(this).apply {
            setBackgroundColor(Color.BLACK)
            setColorFondo(Color.BLACK)
            setColorBordeExterior(Color.rgb(0, 180, 255)) // Borde Cian/Azul
            setColorAguja(Color.rgb(0, 220, 255))
            setColorNumeros(Color.WHITE)
            setColorCero(Color.rgb(0, 220, 255))
            setColorLineas(Color.WHITE)
            // Sectores
            setColorEscala(
                Color.rgb(0, 120, 255),     // Azul
                Color.rgb(0, 220, 100),     // Verde
                Color.rgb(255, 120, 0)      // Naranja
            )
            setAngulosSectores(80, 100, 90)
            setUnidades("HR %")
            setRango(0f, 100f)
            setMedida(75f)
            // Insignia digital en cian
            setColorBordeInsignia(Color.rgb(0, 220, 255))
            setColorFondoInsignia(Color.BLACK)
            setColorNumeroDespliegue(Color.rgb(0, 220, 255))
            setColorUnidades(Color.WHITE)
        }

        // =========================================================================
        // --- Tacómetro 3: Aceleración (ax en m/s²) ---
        // =========================================================================
        tacometro3 = GaugeSimple(this).apply {
            setBackgroundColor(Color.BLACK)
            setColorFondo(Color.BLACK)
            setColorBordeExterior(Color.rgb(255, 140, 0)) // Borde Naranja
            setColorAguja(Color.rgb(255, 200, 0))        // Aguja Amarilla
            setColorNumeros(Color.WHITE)
            setColorCero(Color.rgb(255, 140, 0))
            setColorLineas(Color.WHITE)
            // Sectores
            setColorEscala(
                Color.rgb(50, 205, 50),     // Verde Lima
                Color.rgb(255, 140, 0),     // Naranja
                Color.rgb(220, 20, 60)      // Carmesí / Rojo
            )
            setAngulosSectores(90, 90, 90)
            setUnidades("ax (m/s²)")
            setRango(0f, 10f)
            setMedida(6.5f)
            // Insignia digital en naranja/oro
            setColorBordeInsignia(Color.rgb(255, 140, 0))
            setColorFondoInsignia(Color.BLACK)
            setColorNumeroDespliegue(Color.rgb(255, 215, 0))
            setColorUnidades(Color.WHITE)
        }
    }

    private fun crearGui(): LinearLayout {
        // Contenedor principal horizontal
        val linearPrincipal = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER
            setBackgroundColor(Color.rgb(15, 15, 15))
            weightSum = 3f
        }

        // Parámetros para cada columna
        val paramsColumna = LinearLayout.LayoutParams(
            0,
            ViewGroup.LayoutParams.MATCH_PARENT
        ).apply {
            weight = 1.0f
            setMargins(10, 10, 10, 10)
        }

        // Parámetros de ajuste para cada tacómetro
        val paramsGauge = LinearLayout.LayoutParams(
            ViewGroup.LayoutParams.MATCH_PARENT,
            ViewGroup.LayoutParams.MATCH_PARENT
        ).apply {
            setMargins(8, 8, 8, 8)
        }

        // Columnas contenedoras
        val contenedor1 = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setBackgroundColor(Color.BLACK)
            addView(tacometro1, paramsGauge)
        }

        val contenedor2 = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setBackgroundColor(Color.BLACK)
            addView(tacometro2, paramsGauge)
        }

        val contenedor3 = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setBackgroundColor(Color.BLACK)
            addView(tacometro3, paramsGauge)
        }

        // Añadir columnas al layout principal
        linearPrincipal.addView(contenedor1, paramsColumna)
        linearPrincipal.addView(contenedor2, paramsColumna)
        linearPrincipal.addView(contenedor3, paramsColumna)

        return linearPrincipal
    }
}
