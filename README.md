# IoT Simulations for Android

Android apps built for the **Simulaciones** course (Universidad Nacional de Colombia,
2026‑2). The course goes from custom 2D drawing to animated physics simulations, then to
virtual instruments that read the phone's sensors, log data and finally share
measurements over **Bluetooth** and **MQTT**. The result is a small IoT node running on a smartphone.

All apps are native Android, mostly in **Java** (the first two in **Kotlin**). The GUI is
built **in code**, without XML layouts: views and layout managers are created and
positioned programmatically so they scale with screen resolution.

## Repository layout

```
apps/
├── 01_fundamentos_canvas_kotlin/     first apps in Kotlin: custom View + Canvas
├── 02_dibujo_orientado_a_objetos/    object‑oriented drawing and animation threads
├── 03_actividades_y_navegacion/      multiple Activities, Intents, shared state, custom widgets
├── 04_simulaciones_fisicas/          mechanics simulations with a physics library
├── 05_sensores_instrumentos/         virtual instruments for the phone's sensors
├── 06_archivos_y_registro_datos/     storage, data logging and plotting from files
├── 07_bluetooth/                     sensor data shared phone‑to‑phone over Bluetooth
└── 08_mqtt_iot/                      sensor node publishing/subscribing through an MQTT broker
recursos/iconos/                      launcher icon artwork
```

Each folder under `apps/` is an independent Gradle project (some contain several app
modules or product flavors).

## The apps

### 01. Kotlin and Canvas fundamentals
| Project | App | Content |
|---|---|---|
| `Tarea1` | MiQuintaApp | A custom `View` subclass that draws a gauge (`GaugeSimple`) with `Canvas` |
| `Tarea2` | MiNovenaApp | A "Pizarra" (drawing board) with rigid bodies such as wheels, animated by a thread |

### 02. Object‑oriented drawing
| Project | App | Content |
|---|---|---|
| `ActividadesReunion3` | MiDécima … MiDécimaTercera | One project with four source sets. It builds a class hierarchy of drawable lab objects (`Dibujable` → `ObjetoLaboratorio` → `CuerpoRigido`, `Rueda`, `Polea`, `Resorte`, `Flecha`) on a shared board |
| `Tarea3` | MiDécimaCuartaApp | A space scene that uses inheritance and polymorphism (`ObjetoEspacial`, `Extraterrestre`, `Marciano`, `Venusiano`, `Selenita`, `EstrellaFija`) |

### 03. Activities and navigation
| Project | App | Content |
|---|---|---|
| `ActividadesReunion4` | MiDécimaQuintaApp | Main and secondary Activities that share data through a static RAM store (`AlmacenDatosRAM`) |
| `AppsModulo8` | MiDécimaSexta … MiDécimaNovena | Intents with input forms, custom buttons and gauges, and an instruments Activity |

### 04. Physics simulations
Built on the course's `simulphysics` library (bodies, ropes, pulleys, springs, rulers), with
the **model–view–controller** split into `ModeloFisico`, `Pizarra` (view),
`ActividadControladora` and an animation thread (`HiloAnimacion`).

| Project | Content |
|---|---|
| `MiVigesimaApp` | Embeds the library as a module. Includes a 2nd‑order Runge–Kutta integrator (`RungeKuttaOrdenDos`) for the particle state |
| `MiVigesimaPrimeraApp`, `MiVigesimaSegundaApp` | Using the library as a `.jar`, plus resolution‑independent GUI layout |
| `MiVigesimaTerceraApp` | Two masses joined by a rope over a pulley (M₁, M₂ from 5 to 25 kg set with `SeekBar`s). Rope tension and accelerations computed live |
| `MiVigesimaCuartaApp` | Kinematics with configurable initial velocities and accelerations |
| `MiVigesimaQuintaApp` | Pulley and rope system. `MiVigesimaQuintaApp_documento/` has a LaTeX analysis of the model (hypotheses, rope constraints, dynamics) |
| `MiExamenPracticoApp` | Practical exam: three rollers that rotate, translate, or translate and rotate, driven by an angular frequency |

### 05. Virtual sensor instruments
| Project | Content |
|---|---|
| `MiVigesimaSextaApp` | Lists the device's sensors (`TYPE_ALL`) and reports which ones are available: accelerometer, gyroscope, magnetic field, light, pressure, humidity, temperature, proximity, gravity… |
| `MiVigesimaSeptimaApp` | **Light meter** (lux): analog gauge plus a time plot with MPAndroidChart |
| `MiVigesimaOctavaApp` | **Accelerometer**: three‑axis gauge and plot |
| `MiVigesimaNovenaApp` | **Gaussmeter** using the magnetic field sensor |

### 06. Files and data logging
| Project | Content |
|---|---|
| `MiTrigesimaApp`, `MiTrigesimaPrimeraApp` | Writing text files to internal and external storage, with runtime storage permissions |
| `MiTrigesimaSegundaApp` | Light meter that logs samples to a file at a configurable rate, shows them in a table and has a settings screen and exit dialog |
| `MiTrigesimaTerceraApp` | File explorer (`ListView`) that opens a logged `.txt` file, parses it and plots it |
| `MiTrigesimaCuartaApp` | Accelerometer data logger, same architecture as the light meter |

### 07. Bluetooth
| Project | Content |
|---|---|
| `MiTrigesimaQuintaApp` | Light and acceleration readings sent between two phones over **Bluetooth RFCOMM**: device scanning, server mode and client mode (`BluetoothSocket`, course `comunicaciones.aar`) |
| `MiTrigesimaSextaApp` | Same communication stack, streaming magnetic field and acceleration |

### 08. MQTT / IoT
| Project | Content |
|---|---|
| `MiCuadragesimaPrimeraApp` | The phone acts as an **IoT sensor node**: it publishes light and acceleration to an MQTT broker and has a subscriber client that displays remote readings. Broker URL, user, password and topic are set in a settings screen and stored in `SharedPreferences`, never hard‑coded (Eclipse Paho Android client) |

## Technologies

- **Languages:** Java, Kotlin
- **Android SDK:** Activities and Intents, custom `View`s with `Canvas`/`Paint`, `SensorManager`
  and `SensorEventListener` (including high‑sampling‑rate sensors), runtime permissions,
  internal and external storage, `SharedPreferences`, `Handler`/`Runnable`, `AlertDialog`
- **Connectivity:** Bluetooth Classic (RFCOMM client and server, discovery with location and
  `BLUETOOTH_SCAN`/`CONNECT` permissions), MQTT over TCP (`paho.mqtt.android`)
- **Libraries:** Material Components, MPAndroidChart, course libraries `simulphysics.jar` and
  `comunicaciones.aar`
- **Build:** Gradle with the Kotlin DSL (`build.gradle.kts`), local `.jar`/`.aar` dependencies,
  multiple source sets and modules

## Design approaches used

- **Object‑oriented modeling:** class hierarchies and interfaces (`Dibujable`) for
  drawable and physical objects, with polymorphic `dibujar()`.
- **Model–View–Controller** in the simulations: the model integrates the equations of motion,
  the board only draws, and the controller handles the GUI.
- **Concurrency:** dedicated animation and communication threads, with UI updates sent back to the
  main thread through `Handler`.
- **Numerical integration** of equations of motion (Runge–Kutta) in real time.
- **Event‑driven sensing:** sensor callbacks feed a shared data store that gauges, plots and
  loggers read.
- **Publish/subscribe IoT:** MQTT topics decouple the sensor node from its consumers.
- **Resolution‑independent UI** built programmatically.

## Building

Open any project folder under `apps/` in Android Studio (for example
`apps/05_sensores_instrumentos/MiVigesimaSeptimaApp`) and let Gradle sync. Android Studio
creates `local.properties` with your SDK path. The sensor apps need a physical device. The
Bluetooth apps need two phones. The MQTT app needs a broker (for example a public test
broker or a local Mosquitto instance).

---

Author: Mateo Quiceno Zapata
