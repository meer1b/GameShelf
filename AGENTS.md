# AGENTS.md

## Project
- Single-module Android app (`:app`): Kotlin + Jetpack Compose (Material 3), namespace/app id `com.example.gameshelf`.
- Entrypoint: `app/src/main/java/com/example/gameshelf/MainActivity.kt`. La app está en fase inicial; las funcionalidades de GameShelf se implementarán por pasos.
- Only generated tests exist (`ExampleUnitTest.kt`, `ExampleInstrumentedTest.kt`). There is no README, CI, ktlint/detekt/spotless config, or custom Gradle task.

## Toolchain quirks
- Gradle 9.5 wrapper, AGP 9.3.3, Kotlin 2.2.10, Compose BOM 2026.02.01, compileSdk/targetSdk 37, minSdk 24, Java 11 target.
- AGP 9 DSL: `app/build.gradle.kts` uses `compileSdk { version = release(37) }` and `optimization { enable = false }`. Do not rewrite these into the legacy `compileSdk = 37` / `minifyEnabled` syntax.
- Kotlin is built into AGP 9; there is deliberately no `org.jetbrains.kotlin.android` plugin. Do not add one. Declare new dependencies and plugin/version coordinates in `gradle/libs.versions.toml` and reference them from `app/build.gradle.kts`.

## Commands
Run from the repo root:
- `.\gradlew.bat :app:assembleDebug` — build debug APK
- `.\gradlew.bat :app:testDebugUnitTest` — JVM unit tests
- `.\gradlew.bat :app:testDebugUnitTest --tests "com.example.gameshelf.ExampleUnitTest"` — single test class
- `.\gradlew.bat :app:lintDebug` — Android lint; report at `app/build/reports/lint-results-debug.html`
- `.\gradlew.bat :app:connectedDebugAndroidTest` — instrumented tests; requires a running emulator/device (AVDs `Medium_Phone` and `Medium_Phone_2` are configured)

## Normas del proyecto
- Idioma de respuestas y comentarios: español.
- Lenguaje: Kotlin con Jetpack Compose.
- Arquitectura: entidades y DAO de Room, repositorios, AppContainer, ViewModel con UiState y pantallas.
- Textos de la interfaz en strings.xml, nunca escritos directamente en el código.
- No añadir dependencias sin pedirlo antes.
- Los cambios deben hacerse en pasos pequeños, con un commit por paso.
- No ejecutes builds (assembleDebug, gradlew) ni hagas commits: las pruebas y los commits los hace la autora. Al terminar una tarea, avisa, di qué RF y PA cubre y cómo probarlo.
- Plataforma, género y estado son listas cerradas definidas una sola vez como string-array en strings.xml; no se escriben a mano en el código.