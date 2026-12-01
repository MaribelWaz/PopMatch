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

### 1. Backend (Python + FastAPI)
```bash
cd backend-api
pip install -r requirements.txt
uvicorn main:app --reload