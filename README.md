# Convertidor de unidades para Android

![Java](https://img.shields.io/badge/Java-ED8B00?logo=openjdk&logoColor=white) ![Android](https://img.shields.io/badge/Android-3DDC84?logo=android&logoColor=white) ![minSdk 24](https://img.shields.io/badge/minSdk-24-lightgrey)

App Android sencilla que convierte **metros a kilómetros**, **gramos a kilos** y **grados Celsius a Fahrenheit**, y guarda el último resultado en el dispositivo.

Proyecto del ciclo de **Desarrollo de Aplicaciones Multiplataforma (DAM)**.

## Qué demuestra

- Interfaz con `EditText`, `RadioGroup` y botones, definida en XML.
- Gestión de eventos con *listeners* (expresiones lambda).
- Validación de la entrada antes de calcular, con aviso mediante `Toast`.
- Persistencia local con **SharedPreferences** (guardar y recuperar el último resultado).

## Funcionalidades

- **Calcular**: aplica la conversión elegida al valor introducido.
- **Borrar**: limpia el campo y el resultado.
- **Guardar**: almacena el último resultado.
- **Mostrar**: recupera el resultado guardado, aunque se cierre la app.

## Cómo ejecutarlo

1. Abre la carpeta del proyecto con **Android Studio**.
2. Espera a que Gradle sincronice.
3. Ejecuta la app en un emulador o un móvil con Android 7.0 (API 24) o superior.

## Ideas de mejora

- Añadir más conversiones (y en ambos sentidos).
- Pruebas unitarias de la lógica de conversión.
