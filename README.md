# FanCollector · Android

Aplicación Android para gestionar colecciones e ítems mediante una API REST, con favoritos almacenados en el dispositivo.

## Tecnologías utilizadas

![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Android](https://img.shields.io/badge/Android-3DDC84?style=for-the-badge&logo=android&logoColor=white)
![Retrofit](https://img.shields.io/badge/Retrofit-48B983?style=for-the-badge)
![Room](https://img.shields.io/badge/Room-4285F4?style=for-the-badge)
![OpenStreetMap](https://img.shields.io/badge/OpenStreetMap-7EBC6F?style=for-the-badge&logo=openstreetmap&logoColor=white)
![Gradle](https://img.shields.io/badge/Gradle-02303A?style=for-the-badge&logo=gradle&logoColor=white)

## Funcionalidades

- Consulta, creación, edición y eliminación de colecciones e ítems.
- Guardado y consulta de colecciones favoritas con Room.
- Selección de foto de perfil desde el dispositivo.
- Mapa con ubicación GPS y guardado local de coordenadas.
- Preferencias de idioma, tema y zoom del mapa.

## Organización

Arquitectura MVP con vistas, presentadores, modelos y contratos. Consumo de la API con Retrofit y Gson, persistencia local con Room y preferencias con SharedPreferences. Interfaz con vistas XML y RecyclerView.

## Instalación y ejecución

1. Clona el repositorio:

   ```bash
   git clone https://github.com/NereaTM/FanCollector-Android.git
   ```

2. Abre el proyecto en Android Studio y sincroniza Gradle.
3. Configura la dirección de la API en `ColeccionApi.java` e `ItemApi.java`. Por defecto utilizan `http://10.0.2.2:8080/` para acceder al servidor local desde el emulador.
4. Inicia una API compatible con los endpoints del proyecto.
5. Ejecuta la aplicación en un emulador o dispositivo con Android 9 o superior.

Para utilizar FanCollector-mock, cambia el puerto de ambas URLs a `8089`. Sus respuestas son simuladas y no conservan los cambios.
