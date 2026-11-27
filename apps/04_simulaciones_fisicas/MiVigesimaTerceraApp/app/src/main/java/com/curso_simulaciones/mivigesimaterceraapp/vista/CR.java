package com.curso_simulaciones.mivigesimaterceraapp.vista;

public class CR {
    public static float anchoPizarra;
    public static float altoPizarra;

    public CR() {

    }

    public static float pcApxX(float pcX) {

        float pxX = pcX * anchoPizarra / 100f;

        return pxX;

    }

    public static float pcApxY(float pcY) {

        float pxY = pcY * altoPizarra / 100f;

        return pxY;

    }

    public static float pcApxL(float pcL) {

        float pxL = 0;

        if (anchoPizarra > altoPizarra) {

            pxL = pcL * altoPizarra / 100f;

        } else {

            pxL = pcL * anchoPizarra / 100f;
        }

        return pxL;

    }

    public static float pxXApc(float pxX) {

        float pcX = pxX * 100f / anchoPizarra;

        return pcX;

    }

    public static float pxYApc(float pxY) {

        float pcY = pxY * 100f / altoPizarra;

        return pcY;

    }

    public static float pxApcL(float pxL) {

        float pcL = 0;

        if (CR.anchoPizarra > altoPizarra) {

            pcL = pxL * 100f / altoPizarra;

        } else {

            pcL = pxL * 100f / anchoPizarra;
        }

        return pcL;

    }
}
