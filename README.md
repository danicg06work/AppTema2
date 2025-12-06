# AppTema2DanielCazalillaGonzalez

## Descripción General

`AppTema2DanielCazalillaGonzalez` es una aplicación de Android diseñada como un proyecto de demostración para explorar y presentar diversas funcionalidades del desarrollo de aplicaciones para Android. La aplicación integra características que van desde interacciones básicas de la interfaz de usuario hasta el uso de API nativas del sistema, como la realización de llamadas telefónicas, la configuración de alarmas y la interacción con otras aplicaciones de Android a través de `Intents`.

El proyecto está estructurado para mostrar ejemplos claros y concisos de cómo implementar estas funcionalidades en un entorno de desarrollo moderno de Android utilizando Kotlin y las bibliotecas de AndroidX.

## Arquitectura y Estructura del Proyecto

La aplicación sigue una arquitectura basada en actividades, donde cada pantalla principal corresponde a una `Activity` de Android. El flujo de navegación es gestionado a través de `Intents` explícitos, y los datos se persisten localmente mediante `SharedPreferences`.

### Componentes Principales

*   **`SettingsActivity`**: Es la actividad de inicio de la aplicación. Permite a los usuarios configurar un número de teléfono que se utilizará en otras partes de la aplicación. También incluye un selector de fecha y un spinner de opciones como demostración de componentes de la interfaz de usuario.
*   **`CargandoActivity`**: Actúa como una pantalla de bienvenida (`splash screen`) que se muestra durante un segundo antes de redirigir al usuario a la `MainActivity`.
*   **`MainActivity`**: Es el panel de control principal de la aplicación, desde donde los usuarios pueden acceder a todas las funcionalidades principales.
*   **`ChisteActivity`**: Una actividad que utiliza la funcionalidad de `TextToSpeech` para leer chistes en voz alta. Demuestra la gestión de eventos de toque (simple y doble) para diferentes acciones.
*   **`CartasActivity`**: Implementa una funcionalidad de juego de dados (aunque el nombre sugiera cartas).

### Estructura de Ficheros

```
/app
|-- /src
|   |-- /main
|   |   |-- /java/com/example/apptema1danielcazalillagonzalez
|   |   |   |-- CargandoActivity.kt
|   |   |   |-- CartasActivity.kt
|   |   |   |-- ChisteActivity.kt
|   |   |   |-- MainActivity.kt
|   |   |   |-- SettingsActivity.kt
|   |   |-- /res
|   |   |-- AndroidManifest.xml
|-- build.gradle.kts
```

## Características Detalladas

### Módulo de Configuración (`SettingsActivity`)

*   **Entrada de Usuario**: Permite a los usuarios introducir y guardar un número de teléfono, que se persiste en `SharedPreferences`.
*   **Selección de Fecha**: Incluye un `DatePickerDialog` para seleccionar una fecha.
*   **Spinner de Opciones**: Muestra un `Spinner` con opciones predefinidas.

### Pantalla de Carga (`CargandoActivity`)

*   **Experiencia de Usuario**: Proporciona una transición suave al inicio de la aplicación, mejorando la experiencia de usuario inicial.

### Panel Principal (`MainActivity`)

*   **Llamada Telefónica**: Utiliza un `Intent` con `ACTION_CALL` para iniciar una llamada. Gestiona los permisos de `CALL_PHONE` en tiempo de ejecución, guiando al usuario a la configuración de la aplicación si el permiso es denegado permanentemente.
*   **Navegación Web**: Abre una URL predefinida en el navegador web del dispositivo.
*   **Integración con Mapas**: Inicia una aplicación de mapas para mostrar una ubicación específica utilizando un `Intent` con `ACTION_VIEW` y un URI `geo:`.
*   **Configuración de Alarma**: Utiliza `AlarmClock.ACTION_SET_ALARM` para programar una alarma en la aplicación de reloj del sistema.

### Módulo de Chistes (`ChisteActivity`)

*   **Text-to-Speech (TTS)**: Convierte texto a voz para leer chistes. La configuración del idioma se adapta a la configuración regional del dispositivo.
*   **Gestión de Eventos Táctiles**: Diferencia entre un solo toque y un doble toque para proporcionar diferentes funcionalidades.

## Cómo Empezar

Para compilar y ejecutar este proyecto, necesitarás Android Studio y un dispositivo o emulador de Android.

1.  **Clonar el Repositorio**

    ```bash
    git clone https://URL_DEL_REPOSITORIO/AppTema2DanielCazalillaGonzalez.git
    ```

2.  **Abrir en Android Studio**

    *   Abre Android Studio.
    *   Selecciona `File > Open` y navega hasta el directorio del proyecto clonado.

3.  **Sincronizar y Ejecutar**

    *   Android Studio sincronizará automáticamente el proyecto con los archivos de Gradle.
    *   Una vez sincronizado, puedes ejecutar la aplicación seleccionando un dispositivo y haciendo clic en el botón `Run`.

## Dependencias y Librerías

El proyecto utiliza las siguientes dependencias clave:

*   `androidx.core:core-ktx`: Proporciona extensiones de Kotlin para las API de Android.
*   `androidx.appcompat:appcompat`: Biblioteca de compatibilidad para la interfaz de usuario.
*   `com.google.android.material:material`: Componentes de Material Design.
*   `androidx.constraintlayout:constraintlayout`: Para la creación de layouts complejos y flexibles.
*   `androidx.activity:activity-ktx`: Extensiones de Kotlin para la clase `Activity`.

## Permisos Requeridos

La aplicación solicita los siguientes permisos en el `AndroidManifest.xml`:

*   `android.permission.INTERNET`: Para acceder a internet (ej. abrir páginas web).
*   `com.android.alarm.permission.SET_ALARM`: Para configurar alarmas.
*   `android.permission.CALL_PHONE`: Para realizar llamadas telefónicas directamente desde la aplicación.

## Contribuciones

Las contribuciones a este proyecto son bienvenidas. Si deseas contribuir, por favor, sigue estos pasos:

1.  Haz un `fork` del repositorio.
2.  Crea una nueva rama para tu `feature` (`git checkout -b feature/nueva-caracteristica`).
3.  Realiza tus cambios y haz `commit` de ellos (`git commit -m 'Añadir nueva característica'`).
4.  Haz `push` a tu rama (`git push origin feature/nueva-caracteristica`).
5.  Abre un `Pull Request`.

## Licencia

Este proyecto se distribuye bajo la Licencia MIT. Consulta el archivo `LICENSE` para más detalles.
