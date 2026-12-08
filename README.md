# 🍿 PopMatch

**PopMatch** es una aplicación móvil nativa para Android que fusiona un **gestor y tracker personal de películas y series** (seguimiento por temporadas y episodios, valoraciones y estadísticas) con un **sistema social de coincidencias (*matches*) entre amigos**.

Desarrollado como Proyecto Intermodular de 2º de DAM (Desarrollo de Aplicaciones Multiplataforma).

---

## Características Principales

* **🔍 Exploración y Catálogo Real:** Búsqueda y filtrado de películas y series en tendencia mediante la API de TMDB.
* **📚 Biblioteca y Seguimiento (Estilo TVShow Time):** Control de estados (*Quiero ver*, *Viendo*, *Completada*, *Abandonada*), progreso por episodios (`+1 Ep`), puntuaciones y reseñas.
* **🔥 Modo Swipe:** Pantalla dedicada de tarjetas deslizables para añadir títulos a tu *watchlist* o descartarlos de forma rápida.
* **🤝 Red Social y Motor de Matches:** Gestión de amigos, perfiles con privacidad configurable y detección automática en tiempo real cuando dos amigos coinciden en querer ver o estar viendo el mismo título.
* **🎨 Diseño Cinematográfico:** Interfaz oscura inspirada en el etalonaje *Teal & Orange* (tonos *Steel Blue* `#0F171E` con acentos cálidos en ámbar `#FF7A3D` y dorado `#FFB84D`).

---

## Stack Tecnológico

### Cliente Móvil (`/android-app`)
* **Lenguaje:** Kotlin
* **UI:** Jetpack Compose + Material Design 3
* **Arquitectura:** MVVM (Model-View-ViewModel)
* **Red:** Retrofit / Ktor + Coroutines

### Backend y Base de Datos (`/backend-api`)
* **Lenguaje:** Python 3
* **Framework API:** FastAPI + Uvicorn
* **Base de Datos:** SQLite
* **API Externa:** The Movie Database (TMDB)

---

## 🚀 Hoja de Ruta (Sprints)

- [ ] **Sprint 1:** Arquitectura base, autenticación de usuarios, tema *Steel & Warmth* y catálogo TMDB.
- [ ] **Sprint 2:** CRUD completo de biblioteca personal, puntuaciones, reseñas y ficha de detalle.
- [ ] **Sprint 3:** Seguimiento por temporadas/episodios (`+1 Ep`), privacidad de perfil y estadísticas de visionado.
- [ ] **Sprint 4:** Red social de amigos, pantalla dedicada de *Swipe* y motor SQL de detección de *Matches*.

---

## ⚙️ Instalación y Puesta en Marcha

Sigue estos pasos en orden para ejecutar el proyecto en local:

1. **Configurar la clave de TMDB en Android Studio:**
   * Abre la carpeta `android-app/` en **Android Studio** y espera a que finalice la primera sincronización de Gradle (esto generará automáticamente el archivo `local.properties` con la ruta de tu SDK).
   * Abre el archivo `android-app/local.properties` y añade al final la clave proporcionada en la **memoria PDF de la entrega** (por seguridad no se incluye en el repositorio público):
     ```properties
     TMDB_API_KEY="pega_aqui_la_clave_del_pdf"
     ```

2. **Encender el emulador Android:**
   * Inicia tu dispositivo virtual (AVD) desde Android Studio y espera a que cargue por completo antes de arrancar el servidor.

3. **Arrancar el Backend (FastAPI + Túnel ADB):**
   * **En Windows (automático):** Haz doble clic en el archivo `iniciar_popmatch.bat` situado en la raíz del proyecto.
   * **En cualquier sistema (manual):** Abre una terminal dentro de `backend-api/` y ejecuta estos tres comandos:
     ```bash
     pip install -r requirements.txt
     adb reverse tcp:8000 tcp:8000
     uvicorn main:app --reload --host 0.0.0.0 --port 8000
     ```

4. **Ejecutar la aplicación móvil:**
   * Vuelve a **Android Studio** y pulsa **Run 'app'** (`Shift + F10`).
