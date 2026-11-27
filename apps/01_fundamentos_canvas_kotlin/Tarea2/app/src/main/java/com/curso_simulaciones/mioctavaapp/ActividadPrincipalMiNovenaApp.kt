package com.curso_simulaciones.mioctavaapp

import android.app.Activity
import android.content.pm.ActivityInfo
import android.graphics.Color
import android.os.Bundle
import android.view.ViewGroup
import android.widget.LinearLayout
import com.curso_simulaciones.mioctavaapp.objetos_laboratorio.Rueda
import com.curso_simulaciones.mioctavaapp.vista.CR
import com.curso_simulaciones.mioctavaapp.vista.Pizarra

/**
 * Actividad Principal de MiNovenaApp (Tarea 2) en Kotlin.
 * Implementa 4 instancias responsivas de Rueda (Figura 44) con diferentes tamaños,
 * colores y comportamientos cinemáticos (rotación y traslación).
 */
class ActividadPrincipalMiNovenaApp : Activity(), Runnable {

    private lateinit var pizarra: Pizarra
    private val ruedas = arrayOfNulls<Rueda>(4)
    private val periodoMuestreo: Long = 50
    private var tiempo: Float = 0f
    private var hilo: Thread? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Forzar orientación horizontal (landscape)
        requestedOrientation = ActivityInfo.SCREEN_ORIENTATION_LANDSCAPE

        // Crear elementos de interfaz
        crearElementosGui()

        // Parámetro de ajuste a pantalla completa
        val parametroLayoutPrincipal = ViewGroup.LayoutParams(
            ViewGroup.LayoutParams.MATCH_PARENT,
            ViewGroup.LayoutParams.MATCH_PARENT
        )

        // Establecer la vista principal
        setContentView(crearGui(), parametroLayoutPrincipal)

        // Hilo que controla la animación
        hilo = Thread(this)
        hilo?.start()
    }

    private fun crearElementosGui() {
        pizarra = Pizarra(this).apply {
            setBackgroundColor(Color.WHITE)
        }
    }

    private fun crearGui(): LinearLayout {
        val linearPrincipal = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setBackgroundColor(Color.BLACK)
            weightSum = 10.0f
        }

        val linearArriba = LinearLayout(this)
        val linearAbajo = LinearLayout(this).apply {
            setBackgroundColor(Color.rgb(255, 215, 0)) // Amarillo/Dorado abajo
        }

        val parametrosPegadoArriba = LinearLayout.LayoutParams(
            ViewGroup.LayoutParams.MATCH_PARENT, 0
        ).apply {
            weight = 8.5f
            setMargins(30, 30, 30, 30)
        }

        val parametrosPegadoAbajo = LinearLayout.LayoutParams(
            ViewGroup.LayoutParams.MATCH_PARENT, 0
        ).apply {
            weight = 1.5f
        }

        linearPrincipal.addView(linearArriba, parametrosPegadoArriba)
        linearPrincipal.addView(linearAbajo, parametrosPegadoAbajo)

        linearArriba.addView(pizarra)

        return linearPrincipal
    }

    override fun run() {
        var primeraVez = true

        while (true) {
            try {
                Thread.sleep(periodoMuestreo)
            } catch (e: InterruptedException) {
                e.printStackTrace()
            }

            // Inicialización de responsividad solo cuando Pizarra tenga dimensiones válidas
            if (pizarra.width != 0 && primeraVez) {
                crearRuedasConResponsividad()
                primeraVez = false
            }

            if (!primeraVez) {
                tiempo += 0.05f
                cambiarEstadosEscenaPizarra(tiempo)
            }
        }
    }

    private fun crearRuedasConResponsividad() {
        CR.anchoPizarra = pizarra.width.toFloat()
        CR.altoPizarra = pizarra.height.toFloat()
        crearObjetosLaboratorio()
    }

    private fun crearObjetosLaboratorio() {
        // --- RUEDA 1: Esquina inferior derecha, SOLO ROTACIÓN ---
        val radio1 = CR.pcApxL(12f)
        val x1 = CR.pcApxX(100f)
        val y1 = CR.pcApxY(100f)
        ruedas[0] = Rueda(x1, y1, radio1).apply {
            colorBorde = Color.BLACK
            colorCuerpo = Color.RED // Rojo idéntico a Figura 44
            colorCentro = Color.WHITE
            colorRadios = Color.WHITE
        }

        // --- RUEDA 2: Centro de la pizarra, SOLO ROTACIÓN ---
        val radio2 = CR.pcApxL(16f)
        val x2 = CR.pcApxX(50f)
        val y2 = CR.pcApxY(50f)
        ruedas[1] = Rueda(x2, y2, radio2).apply {
            colorBorde = Color.BLACK
            colorCuerpo = Color.rgb(0, 120, 255) // Azul
            colorCentro = Color.WHITE
            colorRadios = Color.YELLOW
        }

        // --- RUEDA 3: 25% de la altura, SOLO TRASLACIÓN HORIZONTAL ---
        val radio3 = CR.pcApxL(10f)
        val x3 = CR.pcApxX(0f)
        val y3 = CR.pcApxY(25f)
        ruedas[2] = Rueda(x3, y3, radio3).apply {
            colorBorde = Color.BLACK
            colorCuerpo = Color.rgb(0, 200, 100) // Verde Esmeralda
            colorCentro = Color.WHITE
            colorRadios = Color.WHITE
        }

        // --- RUEDA 4: 75% de la altura, TRASLACIÓN Y ROTACIÓN SIMULTÁNEA ---
        val radio4 = CR.pcApxL(14f)
        val x4 = CR.pcApxX(0f)
        val y4 = CR.pcApxY(75f)
        ruedas[3] = Rueda(x4, y4, radio4).apply {
            colorBorde = Color.BLACK
            colorCuerpo = Color.rgb(255, 140, 0) // Naranja
            colorCentro = Color.WHITE
            colorRadios = Color.WHITE
        }

        pizarra.setEstadoEscena(ruedas)
    }

    private fun cambiarEstadosEscenaPizarra(t: Float) {
        // Rueda 1: Rotación pura a W1 = 150 deg/s
        val teta1 = 150f * t
        ruedas[0]?.moverRueda(teta1)

        // Rueda 2: Rotación pura a W2 = -200 deg/s (sentido antihorario)
        val teta2 = -200f * t
        ruedas[1]?.moverRueda(teta2)

        // Rueda 3: Traslación pura con velocidad Vx = 5% por segundo
        val desplazamientoX3 = CR.pcApxX(5f * t)
        ruedas[2]?.moverRueda(desplazamientoX3, 0f)

        // Rueda 4: Traslación (Vx = 5%/s) + Rotación (W4 = 180 deg/s)
        val desplazamientoX4 = CR.pcApxX(5f * t)
        val teta4 = 180f * t
        ruedas[3]?.moverRueda(desplazamientoX4, 0f, teta4)
    }
}
