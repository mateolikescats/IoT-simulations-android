package com.curso_simulaciones.miquintaapp.componentes

import android.content.Context
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.graphics.Rect
import android.graphics.RectF
import android.os.Build
import android.util.AttributeSet
import android.view.View
import kotlin.math.cos
import kotlin.math.sin

/**
 * Componente Tacómetro/Gauge Responsivo idéntico al diseño de la Figura 46
 * con soporte de personalización total en Kotlin.
 */
class GaugeSimple @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyleAttr: Int = 0
) : View(context, attrs, defStyleAttr) {

    private var largo: Float = 0f
    private var minimo: Float = -20f
    private var maximo: Float = 40f
    private var medida: Float = 32.0f
    private var unidades: String = "Gauss"

    // Colores configurables
    private var colorFondo: Int = Color.BLACK
    private var colorBordeExterior: Int = Color.RED
    private var colorAguja: Int = Color.RED
    private var colorNumeros: Int = Color.WHITE
    private var colorCero: Int = Color.RED
    private var colorLineas: Int = Color.WHITE
    private var colorPrimerTercio: Int = Color.rgb(0, 200, 0)    // Verde
    private var colorSegundoTercio: Int = Color.YELLOW           // Amarillo
    private var colorTercerTercio: Int = Color.rgb(0, 100, 255)  // Azul
    private var colorBordeInsignia: Int = Color.rgb(220, 220, 0) // Amarillo/Dorado
    private var colorFondoInsignia: Int = Color.BLACK
    private var colorNumeroDespliegue: Int = Color.rgb(220, 220, 0)
    private var colorUnidades: Int = Color.rgb(220, 220, 0)

    // Ángulos de los sectores (suman 270 grados: de 180° a 450°/90°)
    private var angPrimerTercio: Int = 60
    private var angSegundoTercio: Int = 40
    private var angTercerTercio: Int = 170

    init {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.HONEYCOMB) {
            setLayerType(LAYER_TYPE_SOFTWARE, null)
        }
    }

    fun setRango(minimo: Float, maximo: Float) {
        this.minimo = minimo
        this.maximo = maximo
        invalidate()
    }

    fun setMedida(medida: Float) {
        this.medida = medida
        invalidate()
    }

    fun getMedida(): Float = medida

    fun setUnidades(unidades: String) {
        this.unidades = unidades
        invalidate()
    }

    fun setColorFondo(color: Int) {
        this.colorFondo = color
        invalidate()
    }

    fun setColorFondoTacometro(color: Int) = setColorFondo(color)

    fun setColorBordeExterior(color: Int) {
        this.colorBordeExterior = color
        invalidate()
    }

    fun setColorAguja(color: Int) {
        this.colorAguja = color
        invalidate()
    }

    fun setColorNumeros(color: Int) {
        this.colorNumeros = color
        invalidate()
    }

    fun setColorCero(color: Int) {
        this.colorCero = color
        invalidate()
    }

    fun setColorEscala(color1: Int, color2: Int, color3: Int) {
        this.colorPrimerTercio = color1
        this.colorSegundoTercio = color2
        this.colorTercerTercio = color3
        invalidate()
    }

    fun setColorSectores(color1: Int, color2: Int, color3: Int) = setColorEscala(color1, color2, color3)

    fun setAngulosSectores(ang1: Int, ang2: Int, ang3: Int) {
        this.angPrimerTercio = ang1
        this.angSegundoTercio = ang2
        this.angTercerTercio = ang3
        invalidate()
    }

    fun setColorLineas(color: Int) {
        this.colorLineas = color
        invalidate()
    }

    fun setColorLineasTacometro(color: Int) = setColorLineas(color)

    fun setColorBordeInsignia(color: Int) {
        this.colorBordeInsignia = color
        invalidate()
    }

    fun setColorFondoInsignia(color: Int) {
        this.colorFondoInsignia = color
        invalidate()
    }

    fun setColorNumeroDespliegue(color: Int) {
        this.colorNumeroDespliegue = color
        invalidate()
    }

    fun setColorUnidades(color: Int) {
        this.colorUnidades = color
        invalidate()
    }

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)

        canvas.save()

        val ancho = width.toFloat()
        val alto = height.toFloat()

        // Responsividad: 88% del menor lado disponible
        largo = if (ancho > alto) 0.88f * alto else 0.88f * ancho

        // Trasladar al centro del contenedor
        canvas.translate(0.5f * ancho, 0.5f * alto)

        val pincel = Paint().apply {
            isAntiAlias = true
            isFilterBitmap = true
            isDither = true
        }

        val radioTotal = 0.48f * largo

        // 1. Fondo del tacómetro
        pincel.style = Paint.Style.FILL
        pincel.color = colorFondo
        canvas.drawCircle(0f, 0f, radioTotal, pincel)

        // 2. Borde exterior grueso (Rojo en Figura 46)
        pincel.style = Paint.Style.STROKE
        val grosorBorde = 0.025f * largo
        pincel.strokeWidth = grosorBorde
        pincel.color = colorBordeExterior
        canvas.drawCircle(0f, 0f, radioTotal - grosorBorde / 2f, pincel)

        // 3. Arcos de colores de la escala (Verde, Amarillo, Azul de 180° a 450°/90°)
        val radioArco = 0.40f * largo
        val rectArco = RectF(-radioArco, -radioArco, radioArco, radioArco)
        pincel.style = Paint.Style.STROKE
        pincel.strokeWidth = 0.018f * largo
        pincel.strokeCap = Paint.Cap.BUTT

        // Sector 1 (Verde)
        pincel.color = colorPrimerTercio
        canvas.drawArc(rectArco, 180f, angPrimerTercio.toFloat(), false, pincel)

        // Sector 2 (Amarillo)
        pincel.color = colorSegundoTercio
        canvas.drawArc(rectArco, 180f + angPrimerTercio, angSegundoTercio.toFloat(), false, pincel)

        // Sector 3 (Azul)
        pincel.color = colorTercerTercio
        canvas.drawArc(rectArco, 180f + angPrimerTercio + angSegundoTercio, angTercerTercio.toFloat(), false, pincel)

        // 4. Marcas (ticks) y Números de la escala (7 marcas: -20, -10, 0, 10, 20, 30, 40)
        val numMarcas = 7
        val deltaRango = if (maximo - minimo != 0f) maximo - minimo else 1f
        val longitudTick = 0.045f * largo
        val radioTexto = 0.29f * largo

        pincel.textSize = 0.052f * largo

        for (i in 0 until numMarcas) {
            val frac = i.toFloat() / (numMarcas - 1)
            val anguloDeg = 180f + 270f * frac
            val anguloRad = Math.toRadians(anguloDeg.toDouble())

            val cosA = cos(anguloRad).toFloat()
            val sinA = sin(anguloRad).toFloat()

            // Dibujar línea del tick hacia adentro desde el arco
            val p1X = (radioArco + 0.005f * largo) * cosA
            val p1Y = (radioArco + 0.005f * largo) * sinA
            val p2X = (radioArco - longitudTick) * cosA
            val p2Y = (radioArco - longitudTick) * sinA

            pincel.style = Paint.Style.STROKE
            pincel.strokeWidth = 0.008f * largo
            pincel.color = colorLineas
            canvas.drawLine(p1X, p1Y, p2X, p2Y, pincel)

            // Dibujar número
            val valor = minimo + deltaRango * frac
            val texto = if (valor % 1f == 0f) valor.toInt().toString() else String.format("%.1f", valor)

            pincel.style = Paint.Style.FILL
            // El 0 (o punto medio) va en rojo/destacado según la Figura 46
            if (valor == 0f || (i == 2 && minimo < 0 && maximo > 0)) {
                pincel.color = colorCero
            } else {
                pincel.color = colorNumeros
            }

            val bounds = Rect()
            pincel.getTextBounds(texto, 0, texto.length, bounds)
            val tX = radioTexto * cosA - bounds.exactCenterX()
            val tY = radioTexto * sinA - bounds.exactCenterY()

            canvas.drawText(texto, tX, tY, pincel)
        }

        // 5. Aguja indicadora (Roja, apuntando a la medida)
        val fracMedida = ((medida - minimo) / deltaRango).coerceIn(0f, 1f)
        val anguloMedidaDeg = 180f + 270f * fracMedida

        canvas.save()
        canvas.rotate(anguloMedidaDeg, 0f, 0f)

        // Línea de la aguja
        pincel.style = Paint.Style.STROKE
        pincel.strokeWidth = 0.012f * largo
        pincel.color = colorAguja
        pincel.strokeCap = Paint.Cap.ROUND
        canvas.drawLine(-0.06f * largo, 0f, radioArco + 0.02f * largo, 0f, pincel)

        canvas.restore()

        // 6. Pivote central concéntrico (Anillo Rojo exterior con centro Negro)
        val radioPivoteExt = 0.065f * largo
        val radioPivoteInt = 0.032f * largo

        pincel.style = Paint.Style.FILL
        pincel.color = colorAguja
        canvas.drawCircle(0f, 0f, radioPivoteExt, pincel)

        pincel.color = colorFondo
        canvas.drawCircle(0f, 0f, radioPivoteInt, pincel)

        // 7. Insignia digital en el cuadrante inferior izquierdo (Estilo Figura 46)
        val centroInsigniaX = -0.22f * largo
        val centroInsigniaY = 0.22f * largo
        val anchoInsignia = 0.18f * largo
        val altoInsignia = 0.17f * largo
        val radioEsquinas = 0.035f * largo

        val rectInsignia = RectF(
            centroInsigniaX - anchoInsignia / 2f,
            centroInsigniaY - altoInsignia / 2f,
            centroInsigniaX + anchoInsignia / 2f,
            centroInsigniaY + altoInsignia / 2f
        )

        // Fondo de la insignia
        pincel.style = Paint.Style.FILL
        pincel.color = colorFondoInsignia
        canvas.drawRoundRect(rectInsignia, radioEsquinas, radioEsquinas, pincel)

        // Borde de la insignia (Amarillo en Figura 46)
        pincel.style = Paint.Style.STROKE
        pincel.strokeWidth = 0.005f * largo
        pincel.color = colorBordeInsignia
        canvas.drawRoundRect(rectInsignia, radioEsquinas, radioEsquinas, pincel)

        // Texto del valor medido (Arriba en la insignia)
        pincel.style = Paint.Style.FILL
        pincel.textSize = 0.062f * largo
        pincel.color = colorNumeroDespliegue
        val textoValor = if (medida % 1f == 0f) medida.toInt().toString() else String.format("%.1f", medida)
        val boundsValor = Rect()
        pincel.getTextBounds(textoValor, 0, textoValor.length, boundsValor)
        val vX = centroInsigniaX - boundsValor.exactCenterX()
        val vY = centroInsigniaY - 0.015f * largo - boundsValor.exactCenterY()
        canvas.drawText(textoValor, vX, vY, pincel)

        // Texto de unidades (Abajo en la insignia)
        pincel.textSize = 0.032f * largo
        pincel.color = colorUnidades
        val boundsUnidades = Rect()
        pincel.getTextBounds(unidades, 0, unidades.length, boundsUnidades)
        val uX = centroInsigniaX - boundsUnidades.exactCenterX()
        val uY = centroInsigniaY + 0.045f * largo - boundsUnidades.exactCenterY()
        canvas.drawText(unidades, uX, uY, pincel)

        canvas.restore()
    }
}
