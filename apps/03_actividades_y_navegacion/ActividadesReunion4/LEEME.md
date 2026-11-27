# MiDecimaQuintaApp — Instrucciones

⚠️ **Importante:** este proyecto contiene el **código fuente completo** (Java + XML)
tal como lo pide el módulo 7, y los **íconos ya procesados con fondo transparente**.
No fue compilado ni ejecutado aquí porque este entorno no tiene Android SDK, emulador
ni acceso a internet — eso solo se puede hacer en tu Android Studio local.

## Qué incluye

```
MiDecimaQuintaApp/
└── app/src/main/
    ├── AndroidManifest.xml
    ├── java/com/curso_simulaciones/midecimaquintaapp/
    │   ├── ActividadPrincipalMiDecimaQuintaApp.java
    │   ├── actividades_secundarias/ActividadSecundariaMiDecimaQuintaApp.java
    │   └── datos/AlmacenDatosRAM.java
    └── res/
        ├── values/strings.xml
        └── mipmap-{mdpi,hdpi,xhdpi,xxhdpi,xxxhdpi}/
            ├── ic_launcher.png        ← lanzador_15.png (icono del módulo), ya usado como lanzador
            ├── ic_launcher_round.png  ← idem, versión redonda
            └── ic_launcher_mateo.png  ← tu icono (icon.png), con fondo blanco ya vuelto transparente
```

También en la raíz: `ic_launcher_play_store_512.png` y `ic_launcher_mateo_play_store_512.png`
(versión 512×512 de cada ícono, tamaño que exige la Play Store si algún día publicas la app).

## Cómo usarlo en Android Studio

1. Abre Android Studio → **New Project → Empty Views Activity** (o el asistente que uses)
   y créalo con el mismo `package name`: `com.curso_simulaciones.midecimaquintaapp`
   y el mismo nombre: `MiDecimaQuintaApp`.
2. Reemplaza los archivos generados por defecto con los de esta carpeta (o copia y pega
   el contenido de cada `.java`/`.xml` en el archivo correspondiente que ya creó el asistente).
3. Copia las carpetas `mipmap-*` completas dentro de `app/src/main/res/`, sobrescribiendo
   cuando te lo pida.
4. Sincroniza Gradle (**Sync Now**) y ejecuta la app en un emulador o dispositivo.

## Sobre los dos íconos

- **`ic_launcher` (lanzador_15.png):** es el que el módulo pide dejar como ícono oficial
  de la app (el que usarás normalmente vía `android:icon="@mipmap/ic_launcher"`, ya
  configurado así en el Manifest). Ya tenía el fondo transparente correctamente.
- **`ic_launcher_mateo` (icon.png):** tu diseño con el nombre de la app y tu autoría.
  Le quité el fondo blanco y quedó transparente. Está incluido como recurso alterno
  por si prefieres usarlo como ícono principal en vez del anterior — para eso solo
  cambia en el Manifest:
  ```xml
  android:icon="@mipmap/ic_launcher_mateo"
  android:roundIcon="@mipmap/ic_launcher_mateo"
  ```

## Recuerda verificar (tarea del módulo)

Al ejecutar la app, revisa en qué estado del ciclo de vida se encuentra en cada momento
y compáralo con el orden esperado (documentado en el `.md` de estructura que ya te generé).
