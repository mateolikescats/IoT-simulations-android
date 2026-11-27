package com.curso_simulaciones.mioctavaapp.vista

/**
 * Helper de Canvas Responsivo (CR) en Kotlin.
 * Convierte porcentajes de pantalla a píxeles.
 */
object CR {
    @JvmField
    var anchoPizarra: Float = 0f

    @JvmField
    var altoPizarra: Float = 0f

    /**
     * Convierte porcentaje de posición en X a píxeles.
     */
    @JvmStatic
    fun pcApxX(pcX: Float): Float {
        return pcX * anchoPizarra / 100f
    }

    /**
     * Convierte porcentaje de posición en Y a píxeles.
     */
    @JvmStatic
    fun pcApxY(pcY: Float): Float {
        return pcY * altoPizarra / 100f
    }

    /**
     * Convierte porcentaje de longitud referido al menor lado de Pizarra a píxeles.
     */
    @JvmStatic
    fun pcApxL(pcL: Float): Float {
        return if (anchoPizarra > altoPizarra) {
            pcL * altoPizarra / 100f
        } else {
            pcL * anchoPizarra / 100f
        }
    }

    @JvmStatic
    fun pxXApc(pxX: Float): Float {
        return pxX * 100f / anchoPizarra
    }

    @JvmStatic
    fun pxYApc(pxY: Float): Float {
        return pxY * 100f / altoPizarra
    }

    @JvmStatic
    fun pxApcL(pxL: Float): Float {
        return if (anchoPizarra > altoPizarra) {
            pxL * 100f / altoPizarra
        } else {
            pxL * 100f / anchoPizarra
        }
    }
}
