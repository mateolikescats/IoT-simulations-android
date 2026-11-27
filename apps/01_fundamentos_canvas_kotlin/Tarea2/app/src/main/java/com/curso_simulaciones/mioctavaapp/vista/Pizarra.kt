package com.curso_simulaciones.mioctavaapp.vista

import android.content.Context
import android.graphics.Canvas
import android.graphics.Paint
import android.util.AttributeSet
import android.view.View
import com.curso_simulaciones.mioctavaapp.objetos_laboratorio.Rueda

/**
 * Pizarra personalizada en Kotlin para dibujar los objetos Rueda.
 */
class Pizarra @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyleAttr: Int = 0
) : View(context, attrs, defStyleAttr) {

    private var ruedas: Array<Rueda?>? = null

    /**
     * Establece el estado de la escena recibiendo el arreglo de objetos Rueda.
     */
    fun setEstadoEscena(ruedas: Array<Rueda?>) {
        this.ruedas = ruedas
        invalidate()
    }

    private fun dibujarEscena(canvas: Canvas, pincel: Paint) {
        ruedas?.let { arreglo ->
            for (rueda in arreglo) {
                rueda?.dibujese(canvas, pincel)
            }
        }
    }

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)

        val pincel = Paint().apply {
            isAntiAlias = true
        }

        if (ruedas != null) {
            dibujarEscena(canvas, pincel);
        }

        invalidate()
    }
}
