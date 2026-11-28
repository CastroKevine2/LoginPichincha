# LoginPichincha · Acceso responsivo

[![Android](https://img.shields.io/badge/Android-API%2026%2B-3DDC84?logo=android&logoColor=white)](https://developer.android.com)
[![Java](https://img.shields.io/badge/Java-11-007396?logo=openjdk&logoColor=white)](https://openjdk.org)
[![ConstraintLayout](https://img.shields.io/badge/ConstraintLayout-2.1.4-1B75BB)](https://developer.android.com/develop/ui/views/layout/constraint-layout)
[![Material 3](https://img.shields.io/badge/Material%203-1.10.0-FFD100)](https://m3.material.io)

Repositorio público: **https://github.com/CastroKevine2/LoginPichincha**

Diseño académico y responsivo de la pantalla de acceso de la aplicación móvil de
**Banco Pichincha**, construido con **Android nativo (Java)**, layouts **XML** y
**ConstraintLayout**. El proyecto reproduce la estructura visual de la pantalla
original (selección de método de acceso y formulario de usuario/contraseña) sin
conectarse a ningún servicio real del banco.

---

## Objetivo

Demostrar el uso de `ConstraintLayout` para construir una interfaz móvil que se
adapte correctamente a pantallas pequeñas, teléfonos de tamaño medio y tablets,
manteniendo la identidad visual de Banco Pichincha (amarillo `#FFD100`, azul
institucional `#0B2A5B`), una jerarquía clara y accesibilidad básica.

El resultado es un proyecto Android Studio compilable que incluye:

- Dos pantallas funcionales: selección de método de acceso y formulario de login.
- Layouts 100 % XML en `app/src/main/res/layout/`.
- Recursos alternativos para tablets (`values-sw600dp`).
- Capturas en tres configuraciones de pantalla.
- Informe PDF con el análisis, el código completo y las evidencias.

> **Aviso:** este proyecto es únicamente un ejercicio de diseño. No realiza
> autenticación, no envía datos y no se comunica con Banco Pichincha.

---

## Aplicación seleccionada

**Banco Pichincha – App Móvil (pantalla de acceso).** La aplicación real permite
elegir entre usuario/contraseña, huella o Face ID, y PIN de 6 dígitos; además
ofrece accesos rápidos a ubicaciones, clave digital y contacto telefónico.

En este rediseño académico se replican esos elementos:

| Elemento original | Implementación |
|---|---|
| Logotipo y nombre del banco | `ImageView` + `TextView` en cadena horizontal |
| Versión de la app | `TextView` bajo el encabezado |
| Ilustración principal | `ImageView` con relación 4:3 y ancho máximo |
| Aviso «Cuida tus contraseñas» | `TextView` centrado |
| Usuario y contraseña | `MaterialCardView` que abre el formulario |
| Huella / Face ID | `MaterialCardView` con mensaje demostrativo |
| PIN de 6 dígitos | `MaterialCardView` con mensaje demostrativo |
| Ubícanos / Clave digital / Llámanos | Tres accesos rápidos en cadena |
| Tarjeta «Tu seguridad es primero» | `MaterialCardView` informativa |
| Pie «¿Ingresar con otro usuario?» | `TextView` clicable |

---

## Capturas

### Teléfono medio · 1080 × 2400 px (≈ 411 × 914 dp, 420 dpi)

<p align="center">
  <img src="docs/capturas/main_medium.png" width="270" alt="Pantalla principal en teléfono medio">
  <img src="docs/capturas/login_medium.png" width="270" alt="Formulario en teléfono medio">
</p>

### Teléfono pequeño · 1080 × 1920 px (≈ 360 × 640 dp, 480 dpi)

<p align="center">
  <img src="docs/capturas/main_small.png" width="270" alt="Pantalla principal en teléfono pequeño">
  <img src="docs/capturas/login_small.png" width="270" alt="Formulario en teléfono pequeño">
</p>

En esta configuración el contenido no cabe completo: el `ScrollView` permite
desplazarse sin recortes.

<p align="center">
  <img src="docs/capturas/main_small_scroll.png" width="270" alt="Pantalla principal desplazada en teléfono pequeño">
  <img src="docs/capturas/login_small_scroll.png" width="270" alt="Formulario desplazado en teléfono pequeño">
</p>

### Tablet · 1200 × 1920 px (≈ 800 × 1280 dp, 240 dpi)

<p align="center">
  <img src="docs/capturas/main_tablet.png" width="330" alt="Pantalla principal en tablet">
  <img src="docs/capturas/login_tablet.png" width="330" alt="Formulario en tablet">
</p>

En tablet se aplican márgenes mayores y anchos máximos para que el contenido no
se estire de forma excesiva.

---

## Componentes y estructura

```
LoginPichincha/
├── app/src/main/
│   ├── java/com/example/loginpichincha/
│   │   ├── MainActivity.java      # Pantalla de métodos de acceso
│   │   └── LoginActivity.java     # Formulario y validación local
│   ├── res/
│   │   ├── layout/
│   │   │   ├── activity_main.xml
│   │   │   └── activity_login.xml
│   │   ├── values/                # Colores, textos, dimensiones, tema
│   │   ├── values-sw600dp/        # Dimensiones para tablets
│   │   ├── drawable/              # Iconos vectoriales y logotipo
│   │   └── drawable-nodpi/        # Ilustración principal
│   └── AndroidManifest.xml
├── docs/
│   ├── capturas/                  # Evidencias en tres tamaños
│   └── informe.pdf                # Informe académico
├── build.gradle.kts
└── README.md
```

### Pantalla principal (`activity_main.xml`)

- `FrameLayout` raíz + `ScrollView` + `ConstraintLayout`.
- Encabezado con logotipo y nombre en **cadena horizontal empaquetada**.
- Ilustración con `layout_constraintDimensionRatio="4:3"` y
  `layout_constraintWidth_max`.
- Tres tarjetas de método en **cadena horizontal con pesos** (`1:1:1`).
- `Barrier` inferior para que los accesos rápidos siempre queden debajo de la
  tarjeta más alta.
- Tres accesos rápidos con pesos y textos de hasta dos líneas.
- Tarjeta de seguridad y pie con enlaces.

### Formulario (`activity_login.xml`)

- `MaterialCardView` centrada con ancho máximo de `460dp` (`560dp` en tablet).
- Dos `TextInputLayout` estilo *outlined* con iconos de inicio y alternancia de
  visibilidad de la contraseña.
- `MaterialCheckBox`, enlace de recuperación, botón principal amarillo y aviso de
  conexión segura.
- Validación local: campos vacíos muestran error; datos completos muestran un
  mensaje simulado. **No hay autenticación real.**

---

## Diseño responsivo

| Técnica | Dónde se usa | Efecto |
|---|---|---|
| Cadenas horizontales (`chainStyle`) | Encabezado, tarjetas, accesos | Distribución uniforme del ancho |
| Pesos (`layout_constraintHorizontal_weight`) | Tarjetas y accesos rápidos | Reparto proporcional del espacio |
| `layout_constraintWidth_max` | Ilustración, tarjetas, formulario | Evita que el contenido se estire en tablets |
| `Barrier` | Debajo de tarjetas y accesos | Evita solapamientos si un texto crece |
| `ScrollView` + `fillViewport` | Ambas pantallas | Contenido accesible en pantallas pequeñas o con fuente ampliada |
| `values-sw600dp/dimens.xml` | Márgenes, tipografías, iconos | Escalado específico para tablets |
| Insets edge-to-edge | `MainActivity`, `LoginActivity` | Respeta barra de estado, navegación y teclado |
| `windowSoftInputMode="adjustResize"` | Formulario | El teclado no tapa los campos |

La combinación de estos recursos permite que el mismo layout funcione en un
teléfono de 360 dp de ancho y en una tablet de 800 dp sin duplicar pantallas.

---

## Requisitos y ejecución

- Android Studio (versión compatible con AGP 9.5.1).
- JDK 11 o superior.
- Android SDK 37 (`compileSdk`/`targetSdk`), `minSdk` 26.
- Gradle 9.6.0 (incluido mediante el wrapper).

```bash
# Compilar el APK de depuración
./gradlew assembleDebug

# Instalar en un emulador o dispositivo conectado
adb install -r app/build/outputs/apk/debug/app-debug.apk

# Abrir la aplicación
adb shell am start -n com.example.loginpichincha/.MainActivity
```

También puede abrirse la carpeta del proyecto en Android Studio y ejecutar la
configuración `app` con el botón **Run**.

---

## Pruebas realizadas

| Configuración | Resolución / densidad | Resultado |
|---|---|---|
| Teléfono medio | 1080 × 2400 px · 420 dpi (≈ 411 × 914 dp) | Sin recortes; todo visible |
| Teléfono pequeño | 1080 × 1920 px · 480 dpi (≈ 360 × 640 dp) | Desplazamiento vertical correcto; sin solapamientos |
| Tablet | 1200 × 1920 px · 240 dpi (≈ 800 × 1280 dp) | Márgenes ampliados y anchos máximos respetados |

Se verificó además que la pantalla de login mantiene el formulario accesible con
el teclado abierto y que la navegación entre ambas pantallas funciona.

---

## Informe

El informe académico completo (objetivo, análisis, componentes, explicación del
diseño responsivo, código XML íntegro y capturas) está disponible en:

**https://github.com/CastroKevine2/LoginPichincha/blob/main/docs/informe.pdf**

---

## Aviso académico y marcas

Proyecto desarrollado con fines educativos. **No está afiliado, patrocinado ni
respaldado por Banco Pichincha.** No realiza autenticación ni transmite datos a
servidores bancarios. El nombre, los colores y el logotipo se usan únicamente
como referencia visual para la práctica de diseño de interfaces.

---

## Créditos

- Ilustración de portada basada en **«Mobile testing»** de
  [unDraw](https://undraw.co), recoloreada a la paleta del proyecto (licencia
  abierta de unDraw).
- Iconos vectoriales propios, inspirados en Material Symbols.
- Tipografías del sistema Android (Roboto / sans-serif).

---

## Autor

**Kevin Castro** · [@CastroKevine2](https://github.com/CastroKevine2)

Proyecto académico de diseño de interfaces móviles.
