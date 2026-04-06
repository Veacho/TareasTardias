# Buscador de Albums

Aplicacion Android en Kotlin con Jetpack Compose para buscar albums en la API de iTunes.

## Contenido

- Pantalla inicial para introducir el termino de busqueda.
- Pantalla de resultados con lista de albums, portada e informacion principal.
- Navegacion entre pantallas con Navigation Compose.
- Top App Bar con boton Up solo en la segunda pantalla.
- Estado gestionado desde un `ViewModel` con flujo unidireccional de datos.
- Capas separadas en `data`, `model` y `ui`.

## Tecnologias

- Kotlin
- Jetpack Compose
- Navigation Compose
- ViewModel
- Retrofit
- Kotlinx Serialization
- Coil

## Compilacion

```powershell
.\gradlew.bat assembleDebug
```
