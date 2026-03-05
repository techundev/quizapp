<p align="center">
  <img src="assets/banner-hero.png" alt="QuizApp Banner" width="100%"/>
</p>

<p align="center">
  <img src="https://img.shields.io/badge/Kotlin-7F52FF?style=for-the-badge&logo=kotlin&logoColor=white" alt="Kotlin"/>
  <img src="https://img.shields.io/badge/Jetpack%20Compose-4285F4?style=for-the-badge&logo=jetpackcompose&logoColor=white" alt="Jetpack Compose"/>
  <img src="https://img.shields.io/badge/Android-3DDC84?style=for-the-badge&logo=android&logoColor=white" alt="Android"/>
  <img src="https://img.shields.io/badge/Material%203-757575?style=for-the-badge&logo=material-design&logoColor=white" alt="Material 3"/>
  <img src="https://img.shields.io/badge/Licencia-Educativa-blue?style=for-the-badge" alt="Licencia"/>
</p>

<br/>

# 🧠 QuizApp — Harry Potter Edition

Una aplicación de trivia contrareloj con ranking de puntuaciones, desarrollada en Android con Jetpack Compose como proyecto de la **Carrera Técnica en Desarrollo Android** de [Techun.dev](https://github.com/TechUn-GT).

---

## 📱 Pantallas

| Pantalla | Descripción |
|---|---|
| **Home** | Pantalla principal con mensaje de bienvenida, acceso al juego, ranking, ajustes y acerca de |
| **Quiz** | 10 preguntas aleatorias con temporizador, feedback visual y sistema de puntuación |
| **Ranking** | Top 10 mejores puntuaciones guardadas de forma persistente |
| **Settings** | Configuración de modalidad, cantidad de preguntas e idioma |
| **About** | Información del desarrollador y stack tecnológico |

### 🖼️ Vista previa

<p align="center">
  <img src="assets/banner-screenshots.png" alt="QuizApp Banner" width="100%"/>
</p>


---

## 🎮 Mecánicas del Juego

- 10 preguntas aleatorias seleccionadas de un banco de 50+
- 3 modalidades de dificultad:
  - 🟢 **Relajado** — 30 segundos por pregunta
  - 🟡 **Normal** — 20 segundos por pregunta
  - 🔴 **Desafío** — 10 segundos por pregunta
- Sistema de puntuación basado en el tiempo restante al responder
- Feedback visual inmediato al responder (correcto/incorrecto)
- Ranking persistente con los 10 mejores puntajes

---

## 🏗️ Arquitectura

El proyecto implementa **Clean Architecture** con el patrón **MVVM** y **Unidirectional Data Flow (UDF)**.

```
app/
├── data/
│   ├── local/
│   │   ├── dao/          → QuestionDao, RankingDao
│   │   ├── entity/       → QuestionEntity, UserScoreEntity
│   │   └── database/     → QuizDatabase (Room)
│   ├── datastore/        → SettingsDataStore, WelcomeDataStore
│   └── repository/       → Implementaciones de repositorios
│
├── domain/
│   ├── model/            → Question, UserScore, QuizSettings
│   ├── repository/       → Interfaces de repositorios
│   └── usecase/          → Casos de uso
│
├── presentation/
│   ├── home/             → HomeScreen, HomeViewModel
│   ├── quiz/             → QuizScreen, QuizViewModel
│   ├── ranking/          → RankingScreen, RankingViewModel
│   ├── settings/         → SettingScreen, SettingViewModel
│   ├── about/            → AboutScreen
│   └── components/       → Componentes reutilizables
│
└── di/
    └── AppModule.kt      → Módulos de Koin
```

---

## 🛠️ Stack Tecnológico

| Categoría | Tecnología |
|---|---|
| **Lenguaje** | Kotlin |
| **UI** | Jetpack Compose + Material 3 |
| **Arquitectura** | MVVM + Clean Architecture + UDF |
| **Inyección de dependencias** | Koin |
| **Persistencia** | Room Database |
| **Preferencias** | DataStore Preferences |
| **Imágenes** | Coil |
| **Asincronía** | Coroutines + Flow |
| **Navegación** | Navigation 3 |

---

## 📦 Casos de Uso

| UseCase | Descripción |
|---|---|
| `GetQuestionUseCase` | Obtiene N preguntas aleatorias de Room |
| `LoadQuestionUseCase` | Carga el banco de preguntas en Room si está vacío |
| `SaveScoreUseCase` | Guarda la puntuación del jugador |
| `GetTopScoresUseCase` | Obtiene el top 10 de puntuaciones |
| `GetSettingsUseCase` | Obtiene la configuración del usuario |
| `SaveSettingsUseCase` | Guarda la configuración del usuario |
| `GetWelcomeMessageUseCase` | Determina el mensaje de bienvenida según último acceso |

---

## ⚙️ Configuración del Proyecto

### Requisitos

- Android Studio Hedgehog o superior
- Kotlin 1.9+
- minSdk 24
- targetSdk 35

### Instalación

1. Clona el repositorio:
```bash
git clone https://techundev@bitbucket.org/techundev_portfolio/quizapp.git
```

2. Abre el proyecto en **Android Studio**.

3. Sincroniza las dependencias de Gradle.

4. Ejecuta la app en un emulador o dispositivo físico con Android 7.0 (API 24) o superior.

### Dependencias principales

```kotlin
// Jetpack Compose
implementation(platform("androidx.compose:compose-bom:2024.x.x"))

// Room
implementation("androidx.room:room-runtime:2.6.x")
implementation("androidx.room:room-ktx:2.6.x")

// Koin
implementation("io.insert-koin:koin-android:3.5.x")
implementation("io.insert-koin:koin-androidx-compose:3.5.x")

// DataStore
implementation("androidx.datastore:datastore-preferences:1.1.x")

// Coil
implementation("io.coil-kt:coil-compose:2.6.x")

// Navigation 3
implementation("androidx.navigation:navigation-compose:2.x.x")
```

---

## 📥 Descarga

¿Quieres probar la app sin compilar el proyecto? Descarga directamente el APK:

<p align="center">
  <a href="https://github.com/tu-usuario/QuizApp/releases/latest">
    <img src="https://img.shields.io/badge/⬇️%20Descargar%20APK-4285F4?style=for-the-badge&logo=android&logoColor=white" alt="Descargar APK"/>
  </a>
</p>

> **Nota:** Es necesario habilitar la instalación de fuentes desconocidas en tu dispositivo Android.  
> `Ajustes → Seguridad → Instalar apps desconocidas`

---

## 🌍 Idiomas soportados

- 🇪🇸 Español (por defecto)
- 🇺🇸 Inglés

---

## 👨‍💻 Desarrollador

Desarrollado como parte de la **Carrera Técnica en Desarrollo Android** de [Techun.dev](https://github.com/TechUn-GT).

---

## 📄 Licencia

Este proyecto es de uso educativo y forma parte del material de la **Carrera Técnica en Desarrollo Android** de [Techun.dev](https://github.com/TechUn-GT).
