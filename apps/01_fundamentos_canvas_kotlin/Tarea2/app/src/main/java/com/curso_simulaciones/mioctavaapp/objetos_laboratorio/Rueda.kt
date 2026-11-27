package com.curso_simulaciones.mioctavaapp.objetos_laboratorio

import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint

/**
 * Clase Rueda en Kotlin basada en el diseño de la Figura 44 del Módulo 5.
 * Posee cuerpo circular, borde perimetral, pivote central y radios con perillas esféricas.
 */
class Rueda {
    var radio: Float = 20f
    var posicionInicialX: Float = 0f
    var posicionInicialY: Float = 0f
    var posicionX: Float = 0f
    var posicionY: Float = 0f
    var posicionAngular: Float = 0f

    // Colores personalizables
    var colorBorde: Int = Color.BLACK
    var colorCuerpo: Int = Color.RED
    var colorCentro: Int = Color.WHITE
    var colorRadios: Int = Color.WHITE

    /**
     * Constructor por defecto
     */
    constructor() {
        this.radio = 40f
    }

    /**
     * Constructor de Rueda centrada en (posicionInicialX, posicionInicialY) con radio específico.
     */
    constructor(posicionInicialX: Float, posicionInicialY: Float, radio: Float) {
        this.posicionInicialX = posicionInicialX
        this.posicionInicialY = posicionInicialY
        this.posicionX = posicionInicialX
        this.posicionY = posicionInicialY
        this.radio = radio
    }

    /**
     * Sobrecarga 1: Traslación pura (sin rotación).
     */
    fun moverRueda(desplazamientoX: Float, desplazamientoY: Float) {
        this.posicionX = this.posicionInicialX + desplazamientoX
        this.posicionY = this.posicionInicialY + desplazamientoY
    }

    /**
     * Sobrecarga 2: Rotación pura (sin traslación).
     */
    fun moverRueda(posicionAngular: Float) {
        this.posicionX = this.posicionInicialX
        this.posicionY = this.posicionInicialY
        this.posicionAngular = posicionAngular
    }

    /**
     * Sobrecarga 3: Traslación y rotación simultánea.
     */
    fun moverRueda(desplazamientoX: Float, desplazamientoY: Float, posicionAngular: Float) {
        this.posicionX = this.posicionInicialX + desplazamientoX
        this.posicionY = this.posicionInicialY + desplazamientoY
        this.posicionAngular = posicionAngular
    }

    /**
     * Dibuja la rueda en el canvas siguiendo exactamente la Figura 44.
     */
    fun dibujese(canvas: Canvas, pincel: Paint) {
        canvas.save()

        // 1. Dibujar el borde perimetral exterior grueso (Negro)
        pincel.style = Paint.Style.FILL
        pincel.color = colorBorde
        canvas.drawCircle(posicionX, posicionY, radio, pincel)

        // 2. Dibujar el cuerpo interno de la rueda (Rojo u otro color)
        val radioCuerpo = radio * 0.88f
        pincel.color = colorCuerpo
        canvas.drawCircle(posicionX, posicionY, radioCuerpo, pincel)

        // Aplicar rotación alrededor del centro de la rueda (posicionX, posicionY)
        canvas.rotate(posicionAngular, posicionX, posicionY)

        // 3. Dibujar los radios con perillas esféricas (8 radios a 45° cada uno)
        val numRadios = 8
        val longitudRadio = radioCuerpo * 0.70f
        val radioPerilla = radio * 0.08f

        pincel.color = colorRadios
        pincel.style = Paint.Style.FILL_AND_STROKE
        pincel.strokeWidth = radio * 0.04f

        for (i in 0 until numRadios) {
            val anguloRad = Math.toRadians((i * (360.0 / numRadios)))
            val cosA = Math.cos(anguloRad).toFloat()
            val sinA = Math.sin(anguloRad).toFloat()

            val pX2 = posicionX + longitudRadio * cosA
            val pY2 = posicionY + longitudRadio * sinA

            // Línea del radio desde el centro hacia afuera
            canvas.drawLine(posicionX, posicionY, pX2, pY2, pincel)

            // Perilla esférica al final de cada radio
            canvas.drawCircle(pX2, pY2, radioPerilla, pincel)
        }

        // 4. Dibujar el pivote central (Círculo blanco)
        val radioCentro = radio * 0.28f
        pincel.style = Paint.Style.FILL
        pincel.color = colorCentro
        canvas.drawCircle(posicionX, posicionY, radioCentro, pincel)

        canvas.restore()
    }
}
