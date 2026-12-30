# Alta de videojuegos RF-05

**Session ID:** ses_d38679d46ffeiR7wGnmzCaOy58
**Created:** 30/12/2026, 16:36:22
**Updated:** 30/12/2026, 17:12:26

---

## User

Vamos con la fase 3 de GameShelf: implementar el alta de videojuegos (RF-05).

Lee `AGENTS.md`, `ESPECIFICACION.md` y revisa el código actual.

Propón un plan breve indicando qué archivos modificarías, cómo implementarías el formulario y sus validaciones, y qué pruebas de aceptación cubrirías.

---

## Assistant

Voy a leer la documentación y revisar el estado actual del código antes de proponer el plan.

**Tool: read**

**Input:**
```json
{
  "path": "AGENTS.md"
}
```

Read file AGENTS.md, lines 1-29
1: # AGENTS.md
2: 
3: ## Project
4: - Single-module Android app (`:app`): Kotlin + Jetpack Compose (Material 3), namespace/app id `com.example.gameshelf`.
5: - Entrypoint: `app/src/main/java/com/example/gameshelf/MainActivity.kt`. La app está en fase inicial; las funcionalidades de GameShelf se implementarán por pasos.
6: - Only generated tests exist (`ExampleUnitTest.kt`, `ExampleInstrumentedTest.kt`). There is no README, CI, ktlint/detekt/spotless config, or custom Gradle task.
7: 
8: ## Toolchain quirks
9: - Gradle 9.5 wrapper, AGP 9.3.3, Kotlin 2.2.10, Compose BOM 2026.02.01, compileSdk/targetSdk 37, minSdk 24, Java 11 target.
10: - AGP 9 DSL: `app/build.gradle.kts` uses `compileSdk { version = release(37) }` and `optimization { enable = false }`. Do not rewrite these into the legacy `compileSdk = 37` / `minifyEnabled` syntax.
11: - Kotlin is built into AGP 9; there is deliberately no `org.jetbrains.kotlin.android` plugin. Do not add one. Declare new dependencies and plugin/version coordinates in `gradle/libs.versions.toml` and reference them from `app/build.gradle.kts`.
12: 
13: ## Commands
14: Run from the repo root:
15: - `.\gradlew.bat :app:assembleDebug` — build debug APK
16: - `.\gradlew.bat :app:testDebugUnitTest` — JVM unit tests
17: - `.\gradlew.bat :app:testDebugUnitTest --tests "com.example.gameshelf.ExampleUnitTest"` — single test class
18: - `.\gradlew.bat :app:lintDebug` — Android lint; report at `app/build/reports/lint-results-debug.html`
19: - `.\gradlew.bat :app:connectedDebugAndroidTest` — instrumented tests; requires a running emulator/device (AVDs `Medium_Phone` and `Medium_Phone_2` are configured)
20: 
21: ## Normas del proyecto
22: - Idioma de respuestas y comentarios: español.
23: - Lenguaje: Kotlin con Jetpack Compose.
24: - Arquitectura: entidades y DAO de Room, repositorios, AppContainer, ViewModel con UiState y pantallas.
25: - Textos de la interfaz en strings.xml, nunca escritos directamente en el código.
26: - No añadir dependencias sin pedirlo antes.
27: - Los cambios deben hacerse en pasos pequeños, con un commit por paso.
28: - No ejecutes builds (assembleDebug, gradlew) ni hagas commits: las pruebas y los commits los hace la autora. Al terminar una tarea, avisa, di qué RF y PA cubre y cómo probarlo.
29: - Plataforma, género y estado son listas cerradas definidas una sola vez como string-array en strings.xml; no se escriben a mano en el código.

**Tool: read**

**Input:**
```json
{
  "path": "ESPECIFICACION.md"
}
```

Read file ESPECIFICACION.md, lines 1-200
1: # Especificación: GameShelf
2: 
3: Autor: María Buceta · Versión: 1.3 · Fecha: 11/12/2026
4: | Versión | Fecha      | Cambios |
5: |---------|------------|---------|
6: | 1.0 | 07/12/2026 | Primera versión. |
7: | 1.1 | 10/12/2026 | Adaptada a la guía: IDs de requisitos, pantallas y pruebas; alcance; validaciones; arquitectura; alta en pantalla propia; perfil con nombre y edad obligatorios; decisiones abiertas cerradas. |
8: | 1.2 | 10/12/2026 | Tras los comentarios del profesor: listas cerradas como `string-array`; RF-07 y RF-08 pasan a opcionales; estadísticas con la biblioteca vacía. |
9: | 1.3 | 11/12/2026 | Se decide no implementar el filtro ni la ordenación (RF-07 y RF-08), para reducir el alcance del proyecto. |
10: 
11: ## 1. Descripción
12: 
13: GameShelf es una app Android para llevar la biblioteca personal de videojuegos: qué juegos tienes, en qué estado están, qué valoración les das y qué géneros pesan más en tu colección. Está pensada para una persona que quiere verlo todo en un solo sitio, desde el móvil y sin conexión a Internet.
14: 
15: ## 2. Alcance
16: 
17: - Imprescindible: RF-01 a RF-06 y RF-09.
18: - No se implementan RF-07 y RF-08 (filtro y ordenación), ya que son opcionales.
19: - La biblioteca muestra los juegos ordenados por nombre (A-Z).
20: 
21: ## 3. Requisitos funcionales
22: 
23: | ID    | Requisito                                                                                                                                         | Prioridad     |
24: |-------|---------------------------------------------------------------------------------------------------------------------------------------------------|---------------|
25: | RF-01 | Guardar el perfil (nombre, edad, plataforma y géneros favoritos) en DataStore, validado según el apartado 7. Al abrir Perfil se muestran los valores guardados. | Imprescindible |
26: | RF-02 | Al arrancar la app con el perfil vacío (nombre ausente o en blanco), abrir primero Perfil (P-02) en lugar de Biblioteca.                          | Imprescindible |
27: | RF-03 | Cargar los juegos de `res/raw/catalogo.csv` en Room una sola vez; la marca `juegos_cargados` de DataStore evita repetir la carga.                 | Imprescindible |
28: | RF-04 | Mostrar la Biblioteca (P-01): un resumen con el total de juegos y los terminados, y la lista de juegos con nombre, plataforma, género, estado y valoración. | Imprescindible |
29: | RF-05 | Añadir un juego en una pantalla propia (P-03) con validación (apartado 7).                                                                        | Imprescindible |
30: | RF-06 | Borrar un juego con el icono de papelera de su fila, previa confirmación (D-01).                                                                  | Imprescindible |
31: | RF-07 | Filtrar la lista por estado (Todos, Pendiente, Jugando, Terminado, Abandonado). El filtro no se guarda entre sesiones. | Descartado |
32: | RF-08 | Ordenar la lista por nombre (A-Z), valoración (5→1) o estado (Pendiente → Jugando → Terminado → Abandonado). El criterio elegido se guarda en DataStore y se restaura al abrir la app. | Descartado |
33: | RF-09 [A MANO] | Mostrar las estadísticas por género en una hoja inferior (P-04): una fila por cada género que tenga juegos, con una barra `Box` proporcional a su número de juegos. | Imprescindible |
34: 
35: RF-09 la programa la autora a mano, sin IA. El agente solo deja en Biblioteca el botón «Estadísticas» y la hoja inferior con un texto provisional.
36: 
37: ## 4. Modelo de datos
38: 
39: ### Entidad Videojuego (tabla `videojuegos`)
40: 
41: | Campo        | Tipo     | Restricciones                                                                      |
42: |--------------|----------|------------------------------------------------------------------------------------|
43: | `id`         | `Long`   | Clave primaria, autogenerada                                                       |
44: | `nombre`     | `String` | Obligatorio, de 1 a 60 caracteres, no solo espacios. Se permiten nombres repetidos |
45: | `plataforma` | `String` | Obligatorio. Una de: PC, PlayStation, Xbox, Nintendo Switch, Móvil                 |
46: | `genero`     | `String` | Obligatorio. Uno de: Acción, Aventura, RPG, Estrategia, Deportes, Otro             |
47: | `estado`     | `String` | Obligatorio. Uno de: Pendiente, Jugando, Terminado, Abandonado                     |
48: | `valoracion` | `Int`    | Obligatorio. Entero de 1 a 5                                                       |
49: 
50: ### Listas cerradas
51: 
52: Plataforma, género y estado se definen una sola vez en `res/values/strings.xml` como `string-array` (`plataformas`, `generos`, `estados`). Los desplegables de P-02 y P-03 y la selección múltiple de géneros leen esas listas, y lo que se guarda en Room y en DataStore es el mismo texto de la lista, nunca un texto escrito a mano. «Selecciona…» es un texto aparte y no forma parte de las listas. Los valores de `catalogo.csv` deben coincidir exactamente con estas listas.
53: 
54: ### Acceso a datos (DAO)
55: 
56: - Insertar uno o varios juegos (carga del CSV y alta de juego).
57: - Leer todos los juegos como `Flow`.
58: - Borrar un juego por `id`.
59: 
60: ### Claves de DataStore
61: 
62: | Clave               | Tipo          | Uso                                                                     |
63: |---------------------|---------------|-------------------------------------------------------------------------|
64: | `nombre`            | `String`      | Nombre del perfil                                                       |
65: | `edad`              | `Int`         | Edad del perfil                                                         |
66: | `plataforma`        | `String`      | Plataforma habitual del perfil (opcional: si no se elige, no se guarda) |
67: | `generos_favoritos` | `Set<String>` | Géneros favoritos del perfil (opcional: puede estar vacío)              |
68: | `juegos_cargados`   | `Boolean`     | `true` cuando el CSV ya se ha insertado en Room                         |
69: 
70: ### Datos calculados (no se guardan)
71: 
72: - Total de juegos y número de juegos terminados (resumen de P-01).
73: - Número de juegos por género (RF-09).
74: 
75: ## 5. Persistencia
76: 
77: | Dato                                   | Dónde                  | Por qué                                                            |
78: |----------------------------------------|------------------------|--------------------------------------------------------------------|
79: | Videojuegos                            | Room                   | Muchos registros con la misma estructura que hay que consultar y borrar |
80: | Perfil (nombre, edad, plataforma, géneros) | DataStore          | Valores sueltos pequeños que deben sobrevivir al cierre de la app  |
81: | `juegos_cargados`                      | DataStore              | Indicador para cargar el CSV una sola vez                          |
82: | Catálogo inicial                       | `res/raw/catalogo.csv` | Datos de arranque que vienen con la app, de solo lectura           |
83: | Estadísticas, resumen                  | Ningún sitio (cálculo) | Se derivan de Room; guardarlos duplicaría datos                    |
84: 
85: ### Ficheros
86: 
87: `app/src/main/res/raw/catalogo.csv` (solo lectura):
88: 
89: - Codificación UTF-8 (hay tildes), separador `;`.
90: - La primera línea es una cabecera y se ignora: `nombre;plataforma;genero;estado;valoracion`.
91: - Una línea por juego, con esas cinco columnas, por ejemplo: `Hollow Knight;PC;Aventura;Terminado;5`.
92: - Los nombres no pueden contener `;`.
93: - El catálogo contiene 5 juegos, con al menos 3 estados y 3 géneros distintos.
94: - Las líneas vacías se ignoran. Una línea con un número de columnas distinto de 5, con valores fuera de las listas cerradas del apartado 4 o con una valoración fuera de 1 a 5 se omite y la carga continúa con las demás.
95: - La lectura se hace fuera del hilo principal.
96: 
97: Cómo sabe la app que es la primera vez: lee `juegos_cargados` de DataStore. Si no existe o es `false`, carga el CSV, inserta los juegos en Room y, solo después de insertar, pone `juegos_cargados` en `true`. Como el indicador es independiente de la tabla, si el usuario borra todos los juegos no vuelven los del CSV.
98: 
99: ## 6. Pantallas y navegación
100: 
101: Rutas: `biblioteca`, `perfil` y `anadir`. La pantalla inicial es Biblioteca, salvo que el perfil esté vacío (RF-02), en cuyo caso es Perfil.
102: 
103: ### P-01 Biblioteca
104: 
105: - Barra superior con el título y un icono de persona que abre Perfil (P-02).
106: - Resumen: «N juegos · M terminados» (RF-04).
107: - Lista de juegos ordenados por nombre (A-Z). Cada fila muestra nombre, plataforma, género, estado y valoración, y un icono de papelera que abre D-01 (RF-04 y RF-06).
108: - Si no hay ningún juego: el texto «Todavía no hay juegos».
109: - Botón flotante «+» que abre P-03 (RF-05).
110: - Botón «Estadísticas» que abre P-04 (RF-09).
111: 
112: ### P-02 Perfil
113: 
114: - Campos: nombre (texto), edad (número), plataforma (selector con «Selecciona…») y géneros favoritos (selección múltiple).
115: - Al abrir, muestra los valores guardados.
116: - Botón «Guardar»: si hay errores, los muestra bajo cada campo y no guarda (apartado 7). Si todo es válido, guarda y vuelve a Biblioteca.
117: - Si Perfil se abrió por ser el primer arranque (RF-02), tras guardar se va a Biblioteca sin poder volver a Perfil con Atrás, y Atrás en Perfil cierra la app. Si se abrió desde Biblioteca, Atrás vuelve a Biblioteca sin guardar.
118: 
119: ### P-03 Añadir juego
120: 
121: - Campos: nombre (texto), plataforma (selector con «Selecciona…»), género (selector con «Selecciona…»), estado (selector, por defecto Pendiente) y valoración (selector de 1 a 5 estrellas, sin valor por defecto).
122: - Botón «Guardar»: si hay errores, los muestra bajo cada campo y no guarda (apartado 7). Si todo es válido, inserta el juego y vuelve a Biblioteca.
123: - Atrás vuelve a Biblioteca sin guardar.
124: - El contenido del formulario se conserva al girar el móvil.
125: 
126: ### P-04 Hoja de estadísticas (hoja inferior sobre Biblioteca) [A MANO]
127: 
128: - Una fila por cada género que tenga al menos un juego, con el nombre del género, su número de juegos y una barra `Box` cuyo ancho es proporcional a ese número respecto al género con más juegos.
129: - Las filas van de más a menos juegos; en empate, por nombre del género.
130: - Si no hay juegos, muestra el texto «No hay datos para mostrar».
131: - Los datos salen de una función pura del ViewModel que recibe la lista de juegos que llega del `Flow` de Room, así que las estadísticas se actualizan solas al añadir o borrar juegos. Con la lista vacía no se calcula ninguna barra, para evitar la división por cero.
132: - Versión que deja el agente: botón y hoja con el texto provisional «Estadísticas pendientes».
133: 
134: ### Diálogos
135: 
136: - D-01 Borrar juego: «¿Borrar <nombre>?» · Cancelar / Borrar. Cancelar cierra el diálogo y deja el juego en la lista.
137: 
138: ### Mensajes (Snackbar)
139: 
140: - No hay. Los errores de validación se muestran bajo cada campo.
141: 
142: ## 7. Validaciones
143: 
144: | Campo                | Regla                                                           | Si no se cumple                          |
145: |----------------------|-----------------------------------------------------------------|------------------------------------------|
146: | Perfil: nombre       | No vacío ni solo espacios; de 1 a 40 caracteres                 | «Escribe tu nombre» bajo el campo; no guarda |
147: | Perfil: edad         | Número entero de 1 a 120                                        | «La edad debe estar entre 1 y 120» bajo el campo; no guarda |
148: | Perfil: plataforma   | Opcional. Si se elige, una de la lista cerrada                  | No hay error posible                     |
149: | Perfil: géneros      | Opcional. Cualquier combinación de la lista cerrada             | No hay error posible                     |
150: | Juego: nombre        | No vacío ni solo espacios; de 1 a 60 caracteres                 | «Escribe el nombre del juego» bajo el campo; no guarda |
151: | Juego: plataforma    | Obligatoria; distinta de «Selecciona…»                          | «Elige una plataforma» bajo el campo; no guarda |
152: | Juego: género        | Obligatorio; distinto de «Selecciona…»                          | «Elige un género» bajo el campo; no guarda |
153: | Juego: estado        | Siempre tiene valor (por defecto Pendiente)                     | No hay error posible                     |
154: | Juego: valoración    | Obligatoria; entero de 1 a 5                                    | «Elige una valoración» bajo el campo; no guarda |
155: 
156: Las reglas coinciden con las restricciones del apartado 4. Todos los mensajes están en `strings.xml`.
157: 
158: ## 8. Arquitectura
159: 
160: Nombres orientativos; no hace falta acertar todos.
161: 
162: - Datos: `Videojuego`, `VideojuegoDao`, `GameShelfDatabase`, `JuegosRepositorio` (Room y lectura del CSV), `PreferenciasRepositorio` (DataStore).
163: - Contenedor: `AppContainer` y `GameShelfApplication` (declarada con `android:name` en el manifest).
164: - ViewModel: `BibliotecaViewModel` + `BibliotecaUiState`, `AnadirJuegoViewModel` + `AnadirJuegoUiState`, `PerfilViewModel` + `PerfilUiState`. El estado de los formularios vive en el `UiState`, no en `remember`.
165: - Interfaz: `PantallaBiblioteca`, `PantallaPerfil`, `PantallaAnadirJuego`, `DialogoBorrar`, `HojaEstadisticas` y la navegación con `NavHost`. Las pantallas solo leen el estado y envían acciones al ViewModel.
166: 
167: ## 9. Requisitos no funcionales
168: 
169: - Kotlin, Jetpack Compose y Material 3. Room con KSP, DataStore Preferences, ViewModel con Lifecycle para Compose y Navigation Compose.
170: - No se añade ninguna otra dependencia sin permiso expreso; no se deja ninguna sin usar.
171: - Todos los textos de la interfaz en `strings.xml`.
172: - Se ve bien y es legible en modo claro y en modo oscuro.
173: - Las operaciones de Room, DataStore y lectura del CSV no bloquean el hilo principal.
174: - Código comentado en español.
175: - No se crean tests nuevos. La verificación es que `assembleDebug` termina sin errores y que se recorre la tabla del apartado 10 en el emulador.
176: 
177: ## 10. Pruebas de aceptación
178: 
179: | ID    | RF            | Qué haces                                                             | Qué debe pasar                                                                  |
180: |-------|---------------|-----------------------------------------------------------------------|---------------------------------------------------------------------------------|
181: | PA-01 | RF-02         | Abres la app por primera vez (perfil vacío)                           | Se abre Perfil, no Biblioteca                                                   |
182: | PA-02 | RF-01         | Dejas el nombre vacío (o con solo espacios) y pulsas Guardar          | Error bajo el campo; no se guarda                                               |
183: | PA-03 | RF-01         | Escribes una edad de 0 y pulsas Guardar; repites con 150              | Error bajo el campo en ambos casos; no se guarda                                |
184: | PA-04 | RF-01         | Guardas el perfil con nombre y edad válidos, sin plataforma ni géneros | Se guarda y se abre Biblioteca; Atrás no vuelve a Perfil                        |
185: | PA-05 | RF-01         | Cierras la app, la abres y entras en Perfil desde Biblioteca          | El formulario muestra los valores guardados                                     |
186: | PA-06 | RF-03, RF-04  | Tras guardar el perfil por primera vez, miras la Biblioteca           | Aparecen los 5 juegos del CSV y el resumen coincide con ellos                   |
187: | PA-07 | RF-03         | Cierras la app y la reabres                                           | Los juegos siguen ahí y no se duplican                                          |
188: | PA-08 | RF-05         | Añades un juego con todos los campos válidos                          | Vuelves a Biblioteca, el juego aparece y sigue ahí al reabrir la app            |
189: | PA-09 | RF-05         | Pulsas Guardar en Añadir juego sin rellenar nada                      | Errores bajo nombre, plataforma, género y valoración; no se añade               |
190: | PA-10 | RF-05         | Rellenas medio formulario de Añadir juego y giras el móvil            | No se pierde nada de lo escrito o elegido                                       |
191: | PA-11 | RF-06         | Pulsas la papelera de un juego                                        | Aparece D-01 con el nombre del juego                                            |
192: | PA-12 | RF-06         | En D-01 pulsas Cancelar                                               | El juego sigue en la lista                                                      |
193: | PA-13 | RF-06         | En D-01 pulsas Borrar                                                 | El juego desaparece y el resumen se actualiza                                   |
194: | PA-14 | RF-03, RF-06  | Borras todos los juegos, cierras la app y la reabres                  | La lista sigue vacía (no vuelve el CSV) y se ve «Todavía no hay juegos»         |
195: | PA-21 | RF-09         | Abres la hoja de estadísticas con juegos en la biblioteca             | Una barra por género presente, con tamaño proporcional a su número de juegos    |
196: | PA-22 | RF-09         | Abres la hoja de estadísticas sin juegos                              | Se ve «No hay datos para mostrar» y la app no falla                             |
197: | PA-23 | RF-04 | Dejas la biblioteca vacía | La pantalla no falla, muestra «Todavía no hay juegos» y el resumen es «0 juegos · 0 terminados» |
198: | PA-24 | RF-04         | Activas el modo oscuro del móvil y recorres todas las pantallas       | Todo se ve legible                                                              |
199: | PA-25 | RF-01 a RF-06 y RF-09 | Revisas los textos de la interfaz | Todos vienen de `strings.xml` |
200: | PA-26 | RF-01 a RF-06 y RF-09 | Compilas con `assembleDebug` | Termina sin errores |

**Tool: shell**

**Input:**
```json
{
  "command": "git status --short && git log --oneline -10"
}
```

En l�nea: 1 Car�cter: 20
+ git status --short && git log --oneline -10
+                    ~~
El token '&&' no es un separador de instrucciones v�lido en esta versi�n.
    + CategoryInfo          : ParserError: (:) [], ParentContainsErrorRecordException
    + FullyQualifiedErrorId : InvalidEndOfLine
 

Exit code: 1

---

## Assistant

_Thinking:_

PowerShell doesn't accept && in old version. Let's run git status and git log separately. Also list source files.

**Tool: shell**

**Input:**
```json
{
  "command": "git status --short"
}
```

(no output)

**Tool: shell**

**Input:**
```json
{
  "command": "git log --oneline -10"
}
```

ceabfc0 Fase 2: navegación, Biblioteca en lectura y hoja de estadísticas provisional
5361f9b V1.3: fases descartadas y manual más compacto
5396180 Quitar rutas de usuario de la sesión
efc9e04 Fase 1: Room, DataStore y AppContainer
a3724a3 Actualizar documentación del proyecto
64251ad Catálogo corregido: UTF-8 y valores de la lista cerrada
99db8db AGENTS.md: pruebas y commits a cargo de la autora
aa964a2 Manual actualizado antes de fase1
e9e88b0 Especificación v1.1 adaptada a la guía
d23ae0e Ignorar .idea


**Tool: glob**

**Input:**
```json
{
  "pattern": "app/src/**/*"
}
```

C:\codigoPMDM\tema2\GameShelf\app\src\test\java\com\example\gameshelf\ExampleUnitTest.kt
C:\codigoPMDM\tema2\GameShelf\app\src\main\AndroidManifest.xml
C:\codigoPMDM\tema2\GameShelf\app\src\main\keepRules\rules.keep
C:\codigoPMDM\tema2\GameShelf\app\src\main\res\xml\data_extraction_rules.xml
C:\codigoPMDM\tema2\GameShelf\app\src\main\res\xml\backup_rules.xml
C:\codigoPMDM\tema2\GameShelf\app\src\main\res\mipmap-xhdpi\ic_launcher_round.webp
C:\codigoPMDM\tema2\GameShelf\app\src\main\res\mipmap-xhdpi\ic_launcher.webp
C:\codigoPMDM\tema2\GameShelf\app\src\main\res\values\themes.xml
C:\codigoPMDM\tema2\GameShelf\app\src\main\res\values\strings.xml
C:\codigoPMDM\tema2\GameShelf\app\src\main\res\values\colors.xml
C:\codigoPMDM\tema2\GameShelf\app\src\main\res\mipmap-mdpi\ic_launcher_round.webp
C:\codigoPMDM\tema2\GameShelf\app\src\main\res\mipmap-mdpi\ic_launcher.webp
C:\codigoPMDM\tema2\GameShelf\app\src\androidTest\java\com\example\gameshelf\ExampleInstrumentedTest.kt
C:\codigoPMDM\tema2\GameShelf\app\src\main\res\raw\catalogo.csv
C:\codigoPMDM\tema2\GameShelf\app\src\main\res\mipmap-hdpi\ic_launcher_round.webp
C:\codigoPMDM\tema2\GameShelf\app\src\main\res\mipmap-hdpi\ic_launcher.webp
C:\codigoPMDM\tema2\GameShelf\app\src\main\res\drawable\ic_perfil.xml
C:\codigoPMDM\tema2\GameShelf\app\src\main\res\drawable\ic_launcher_foreground.xml
C:\codigoPMDM\tema2\GameShelf\app\src\main\res\drawable\ic_launcher_background.xml
C:\codigoPMDM\tema2\GameShelf\app\src\main\res\drawable\ic_atras.xml
C:\codigoPMDM\tema2\GameShelf\app\src\main\res\drawable\ic_anadir.xml
C:\codigoPMDM\tema2\GameShelf\app\src\main\java\com\example\gameshelf\GameShelfApplication.kt
C:\codigoPMDM\tema2\GameShelf\app\src\main\java\com\example\gameshelf\MainActivity.kt
C:\codigoPMDM\tema2\GameShelf\app\src\main\java\com\example\gameshelf\AppContainer.kt
C:\codigoPMDM\tema2\GameShelf\app\src\main\res\mipmap-xxxhdpi\ic_launcher_round.webp
C:\codigoPMDM\tema2\GameShelf\app\src\main\res\mipmap-xxxhdpi\ic_launcher.webp
C:\codigoPMDM\tema2\GameShelf\app\src\main\res\mipmap-anydpi-v26\ic_launcher_round.xml
C:\codigoPMDM\tema2\GameShelf\app\src\main\res\mipmap-anydpi-v26\ic_launcher.xml
C:\codigoPMDM\tema2\GameShelf\app\src\main\java\com\example\gameshelf\ui\PantallaProvisional.kt
C:\codigoPMDM\tema2\GameShelf\app\src\main\java\com\example\gameshelf\data\VideojuegoDao.kt
C:\codigoPMDM\tema2\GameShelf\app\src\main\java\com\example\gameshelf\data\Videojuego.kt
C:\codigoPMDM\tema2\GameShelf\app\src\main\res\mipmap-xxhdpi\ic_launcher_round.webp
C:\codigoPMDM\tema2\GameShelf\app\src\main\java\com\example\gameshelf\data\PreferenciasRepositorio.kt
C:\codigoPMDM\tema2\GameShelf\app\src\main\java\com\example\gameshelf\data\JuegosRepositorio.kt
C:\codigoPMDM\tema2\GameShelf\app\src\main\res\mipmap-xxhdpi\ic_launcher.webp
C:\codigoPMDM\tema2\GameShelf\app\src\main\java\com\example\gameshelf\data\GameShelfDatabase.kt
C:\codigoPMDM\tema2\GameShelf\app\src\main\java\com\example\gameshelf\ui\theme\Type.kt
C:\codigoPMDM\tema2\GameShelf\app\src\main\java\com\example\gameshelf\ui\theme\Theme.kt
C:\codigoPMDM\tema2\GameShelf\app\src\main\java\com\example\gameshelf\ui\theme\Color.kt
C:\codigoPMDM\tema2\GameShelf\app\src\main\java\com\example\gameshelf\ui\navegacion\GameShelfNavHost.kt
C:\codigoPMDM\tema2\GameShelf\app\src\main\java\com\example\gameshelf\ui\biblioteca\PantallaBiblioteca.kt
C:\codigoPMDM\tema2\GameShelf\app\src\main\java\com\example\gameshelf\ui\biblioteca\HojaEstadisticas.kt
C:\codigoPMDM\tema2\GameShelf\app\src\main\java\com\example\gameshelf\ui\biblioteca\BibliotecaViewModel.kt
C:\codigoPMDM\tema2\GameShelf\app\src\main\java\com\example\gameshelf\ui\biblioteca\BibliotecaUiState.kt

---

## Assistant

_Thinking:_

Let's read the key files.

**Tool: read**

**Input:**
```json
{
  "path": "app/src/main/java/com/example/gameshelf/MainActivity.kt"
}
```

Read file app/src/main/java/com/example/gameshelf/MainActivity.kt, lines 1-20
1: package com.example.gameshelf
2: 
3: import android.os.Bundle
4: import androidx.activity.ComponentActivity
5: import androidx.activity.compose.setContent
6: import androidx.activity.enableEdgeToEdge
7: import com.example.gameshelf.ui.navegacion.GameShelfNavHost
8: import com.example.gameshelf.ui.theme.GameShelfTheme
9: 
10: class MainActivity : ComponentActivity() {
11:     override fun onCreate(savedInstanceState: Bundle?) {
12:         super.onCreate(savedInstanceState)
13:         enableEdgeToEdge()
14:         setContent {
15:             GameShelfTheme {
16:                 GameShelfNavHost()
17:             }
18:         }
19:     }
20: }

**Tool: read**

**Input:**
```json
{
  "path": "app/src/main/java/com/example/gameshelf/AppContainer.kt"
}
```

Read file app/src/main/java/com/example/gameshelf/AppContainer.kt, lines 1-19
1: package com.example.gameshelf
2: 
3: import android.content.Context
4: import com.example.gameshelf.data.GameShelfDatabase
5: import com.example.gameshelf.data.JuegosRepositorio
6: import com.example.gameshelf.data.PreferenciasRepositorio
7: import com.example.gameshelf.data.dataStore
8: 
9: /**
10:  * Contenedor manual de dependencias: crea una sola vez la base de datos y los repositorios.
11:  */
12: class AppContainer(context: Context) {
13: 
14:     private val baseDatos = GameShelfDatabase.obtener(context)
15: 
16:     val juegosRepositorio = JuegosRepositorio(baseDatos.videojuegoDao())
17: 
18:     val preferenciasRepositorio = PreferenciasRepositorio(context.dataStore)
19: }

**Tool: read**

**Input:**
```json
{
  "path": "app/src/main/java/com/example/gameshelf/data/Videojuego.kt"
}
```

Read file app/src/main/java/com/example/gameshelf/data/Videojuego.kt, lines 1-20
1: package com.example.gameshelf.data
2: 
3: import androidx.room.Entity
4: import androidx.room.PrimaryKey
5: 
6: /**
7:  * Juego guardado en la biblioteca personal.
8:  *
9:  * Los campos de plataforma, género y estado usan los valores cerrados de la especificación.
10:  */
11: @Entity(tableName = "videojuegos")
12: data class Videojuego(
13:     @PrimaryKey(autoGenerate = true)
14:     val id: Long = 0L,
15:     val nombre: String,
16:     val plataforma: String,
17:     val genero: String,
18:     val estado: String,
19:     val valoracion: Int
20: )

**Tool: read**

**Input:**
```json
{
  "path": "app/src/main/java/com/example/gameshelf/data/VideojuegoDao.kt"
}
```

Read file app/src/main/java/com/example/gameshelf/data/VideojuegoDao.kt, lines 1-23
1: package com.example.gameshelf.data
2: 
3: import androidx.room.Dao
4: import androidx.room.Insert
5: import androidx.room.Query
6: import kotlinx.coroutines.flow.Flow
7: 
8: /** Acceso a la tabla de juegos. */
9: @Dao
10: interface VideojuegoDao {
11: 
12:     /** Inserta uno o varios juegos de una vez (carga del CSV y alta de juego). */
13:     @Insert
14:     suspend fun insertar(juegos: List<Videojuego>)
15: 
16:     /** Observa todos los juegos; la biblioteca los ordena por nombre en el ViewModel. */
17:     @Query("SELECT * FROM videojuegos")
18:     fun observarTodos(): Flow<List<Videojuego>>
19: 
20:     /** Borra un juego por su identificador. */
21:     @Query("DELETE FROM videojuegos WHERE id = :id")
22:     suspend fun borrarPorId(id: Long)
23: }

**Tool: read**

**Input:**
```json
{
  "path": "app/src/main/java/com/example/gameshelf/data/JuegosRepositorio.kt"
}
```

Read file app/src/main/java/com/example/gameshelf/data/JuegosRepositorio.kt, lines 1-20
1: package com.example.gameshelf.data
2: 
3: import kotlinx.coroutines.flow.Flow
4: 
5: /** Repositorio de los juegos guardados en Room. */
6: class JuegosRepositorio(private val dao: VideojuegoDao) {
7: 
8:     /** Lista observable de todos los juegos. */
9:     val juegos: Flow<List<Videojuego>> = dao.observarTodos()
10: 
11:     /** Inserta uno o varios juegos. */
12:     suspend fun insertar(juegos: List<Videojuego>) {
13:         dao.insertar(juegos)
14:     }
15: 
16:     /** Borra el juego indicado. */
17:     suspend fun borrar(id: Long) {
18:         dao.borrarPorId(id)
19:     }
20: }

**Tool: read**

**Input:**
```json
{
  "path": "app/src/main/java/com/example/gameshelf/data/PreferenciasRepositorio.kt"
}
```

Read file app/src/main/java/com/example/gameshelf/data/PreferenciasRepositorio.kt, lines 1-69
1: package com.example.gameshelf.data
2: 
3: import android.content.Context
4: import androidx.datastore.core.DataStore
5: import androidx.datastore.preferences.core.Preferences
6: import androidx.datastore.preferences.core.booleanPreferencesKey
7: import androidx.datastore.preferences.core.edit
8: import androidx.datastore.preferences.core.intPreferencesKey
9: import androidx.datastore.preferences.core.stringPreferencesKey
10: import androidx.datastore.preferences.core.stringSetPreferencesKey
11: import androidx.datastore.preferences.preferencesDataStore
12: import kotlinx.coroutines.flow.Flow
13: import kotlinx.coroutines.flow.map
14: 
15: /** Único DataStore de la app. */
16: val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "preferencias")
17: 
18: /**
19:  * Preferencias del perfil y la marca de carga del CSV.
20:  */
21: class PreferenciasRepositorio(private val dataStore: DataStore<Preferences>) {
22: 
23:     val nombre: Flow<String?> = dataStore.data.map { it[CLAVE_NOMBRE] }
24: 
25:     val edad: Flow<Int?> = dataStore.data.map { it[CLAVE_EDAD] }
26: 
27:     val plataforma: Flow<String?> = dataStore.data.map { it[CLAVE_PLATAFORMA] }
28: 
29:     val generosFavoritos: Flow<Set<String>> =
30:         dataStore.data.map { it[CLAVE_GENEROS_FAVORITOS] ?: emptySet() }
31: 
32:     val juegosCargados: Flow<Boolean> = dataStore.data.map { it[CLAVE_JUEGOS_CARGADOS] ?: false }
33: 
34:     /** Guarda el perfil completo; si un campo opcional no se elige, se elimina. */
35:     suspend fun guardarPerfil(
36:         nombre: String,
37:         edad: Int,
38:         plataforma: String?,
39:         generosFavoritos: Set<String>
40:     ) {
41:         dataStore.edit { preferencias ->
42:             preferencias[CLAVE_NOMBRE] = nombre
43:             preferencias[CLAVE_EDAD] = edad
44:             if (plataforma == null) {
45:                 preferencias.remove(CLAVE_PLATAFORMA)
46:             } else {
47:                 preferencias[CLAVE_PLATAFORMA] = plataforma
48:             }
49:             if (generosFavoritos.isEmpty()) {
50:                 preferencias.remove(CLAVE_GENEROS_FAVORITOS)
51:             } else {
52:                 preferencias[CLAVE_GENEROS_FAVORITOS] = generosFavoritos
53:             }
54:         }
55:     }
56: 
57:     /** Marca que el catálogo del CSV ya está insertado en Room. */
58:     suspend fun marcarJuegosCargados() {
59:         dataStore.edit { preferencias -> preferencias[CLAVE_JUEGOS_CARGADOS] = true }
60:     }
61: 
62:     companion object {
63:         private val CLAVE_NOMBRE = stringPreferencesKey("nombre")
64:         private val CLAVE_EDAD = intPreferencesKey("edad")
65:         private val CLAVE_PLATAFORMA = stringPreferencesKey("plataforma")
66:         private val CLAVE_GENEROS_FAVORITOS = stringSetPreferencesKey("generos_favoritos")
67:         private val CLAVE_JUEGOS_CARGADOS = booleanPreferencesKey("juegos_cargados")
68:     }
69: }

---

## Assistant

**Tool: read**

**Input:**
```json
{
  "path": "app/src/main/java/com/example/gameshelf/ui/navegacion/GameShelfNavHost.kt"
}
```

Read file app/src/main/java/com/example/gameshelf/ui/navegacion/GameShelfNavHost.kt, lines 1-75
1: package com.example.gameshelf.ui.navegacion
2: 
3: import androidx.compose.runtime.Composable
4: import androidx.compose.runtime.getValue
5: import androidx.compose.runtime.remember
6: import androidx.compose.ui.Modifier
7: import androidx.compose.ui.platform.LocalContext
8: import androidx.compose.ui.res.stringResource
9: import androidx.lifecycle.compose.collectAsStateWithLifecycle
10: import androidx.lifecycle.viewmodel.compose.viewModel
11: import androidx.navigation.NavHostController
12: import androidx.navigation.compose.NavHost
13: import androidx.navigation.compose.composable
14: import androidx.navigation.compose.rememberNavController
15: import com.example.gameshelf.GameShelfApplication
16: import com.example.gameshelf.R
17: import com.example.gameshelf.ui.PantallaProvisional
18: import com.example.gameshelf.ui.biblioteca.BibliotecaViewModel
19: import com.example.gameshelf.ui.biblioteca.BibliotecaViewModelFactory
20: import com.example.gameshelf.ui.biblioteca.PantallaBiblioteca
21: 
22: /** Rutas de navegación de la app. */
23: object Rutas {
24:     const val BIBLIOTECA = "biblioteca"
25:     const val PERFIL = "perfil"
26:     const val ANADIR = "anadir"
27: }
28: 
29: /**
30:  * Grafo de navegación de GameShelf.
31:  *
32:  * Arranca siempre en Biblioteca; RF-02 cambiará el destino inicial en la fase 7.
33:  */
34: @Composable
35: fun GameShelfNavHost(
36:     navController: NavHostController = rememberNavController(),
37:     modifier: Modifier = Modifier
38: ) {
39:     NavHost(
40:         navController = navController,
41:         startDestination = Rutas.BIBLIOTECA,
42:         modifier = modifier
43:     ) {
44:         composable(Rutas.BIBLIOTECA) {
45:             val contenedor =
46:                 (LocalContext.current.applicationContext as GameShelfApplication).contenedor
47:             val estadoTerminado = stringResource(R.string.estado_terminado)
48:             val factoria = remember(contenedor, estadoTerminado) {
49:                 BibliotecaViewModelFactory(contenedor.juegosRepositorio, estadoTerminado)
50:             }
51:             val bibliotecaViewModel: BibliotecaViewModel = viewModel(factory = factoria)
52:             val uiState by bibliotecaViewModel.uiState.collectAsStateWithLifecycle()
53: 
54:             PantallaBiblioteca(
55:                 uiState = uiState,
56:                 onAbrirPerfil = { navController.navigate(Rutas.PERFIL) },
57:                 onAbrirAnadir = { navController.navigate(Rutas.ANADIR) }
58:             )
59:         }
60: 
61:         composable(Rutas.PERFIL) {
62:             PantallaProvisional(
63:                 titulo = stringResource(R.string.perfil_titulo),
64:                 onVolver = { navController.popBackStack() }
65:             )
66:         }
67: 
68:         composable(Rutas.ANADIR) {
69:             PantallaProvisional(
70:                 titulo = stringResource(R.string.anadir_juego),
71:                 onVolver = { navController.popBackStack() }
72:             )
73:         }
74:     }
75: }

**Tool: read**

**Input:**
```json
{
  "path": "app/src/main/java/com/example/gameshelf/ui/biblioteca/PantallaBiblioteca.kt"
}
```

Read file app/src/main/java/com/example/gameshelf/ui/biblioteca/PantallaBiblioteca.kt, lines 1-153
1: package com.example.gameshelf.ui.biblioteca
2: 
3: import androidx.compose.foundation.layout.Box
4: import androidx.compose.foundation.layout.Column
5: import androidx.compose.foundation.layout.PaddingValues
6: import androidx.compose.foundation.layout.fillMaxSize
7: import androidx.compose.foundation.layout.padding
8: import androidx.compose.foundation.lazy.LazyColumn
9: import androidx.compose.foundation.lazy.items
10: import androidx.compose.material3.CircularProgressIndicator
11: import androidx.compose.material3.ExperimentalMaterial3Api
12: import androidx.compose.material3.FloatingActionButton
13: import androidx.compose.material3.HorizontalDivider
14: import androidx.compose.material3.Icon
15: import androidx.compose.material3.IconButton
16: import androidx.compose.material3.ListItem
17: import androidx.compose.material3.MaterialTheme
18: import androidx.compose.material3.Scaffold
19: import androidx.compose.material3.Text
20: import androidx.compose.material3.TextButton
21: import androidx.compose.material3.TopAppBar
22: import androidx.compose.runtime.Composable
23: import androidx.compose.runtime.getValue
24: import androidx.compose.runtime.mutableStateOf
25: import androidx.compose.runtime.saveable.rememberSaveable
26: import androidx.compose.runtime.setValue
27: import androidx.compose.ui.Alignment
28: import androidx.compose.ui.Modifier
29: import androidx.compose.ui.graphics.vector.ImageVector
30: import androidx.compose.ui.res.stringResource
31: import androidx.compose.ui.res.vectorResource
32: import androidx.compose.ui.unit.dp
33: import com.example.gameshelf.R
34: import com.example.gameshelf.data.Videojuego
35: 
36: /**
37:  * P-01: Biblioteca en modo lectura.
38:  *
39:  * La pantalla solo lee el estado que recibe y avisa de las acciones; no
40:  * modifica datos ni conoce Room.
41:  */
42: @OptIn(ExperimentalMaterial3Api::class)
43: @Composable
44: fun PantallaBiblioteca(
45:     uiState: BibliotecaUiState,
46:     onAbrirPerfil: () -> Unit,
47:     onAbrirAnadir: () -> Unit,
48:     modifier: Modifier = Modifier
49: ) {
50:     var mostrarEstadisticas by rememberSaveable { mutableStateOf(false) }
51: 
52:     Scaffold(
53:         modifier = modifier.fillMaxSize(),
54:         topBar = {
55:             TopAppBar(
56:                 title = { Text(text = stringResource(R.string.biblioteca_titulo)) },
57:                 actions = {
58:                     TextButton(onClick = { mostrarEstadisticas = true }) {
59:                         Text(text = stringResource(R.string.estadisticas))
60:                     }
61:                     IconButton(onClick = onAbrirPerfil) {
62:                         Icon(
63:                             imageVector = ImageVector.vectorResource(R.drawable.ic_perfil),
64:                             contentDescription = stringResource(R.string.abrir_perfil)
65:                         )
66:                     }
67:                 }
68:             )
69:         },
70:         floatingActionButton = {
71:             FloatingActionButton(onClick = onAbrirAnadir) {
72:                 Icon(
73:                     imageVector = ImageVector.vectorResource(R.drawable.ic_anadir),
74:                     contentDescription = stringResource(R.string.anadir_juego)
75:                 )
76:             }
77:         }
78:     ) { innerPadding ->
79:         Column(
80:             modifier = Modifier
81:                 .padding(innerPadding)
82:                 .fillMaxSize()
83:         ) {
84:             Text(
85:                 text = stringResource(
86:                     R.string.resumen_biblioteca,
87:                     uiState.total,
88:                     uiState.terminados
89:                 ),
90:                 style = MaterialTheme.typography.titleMedium,
91:                 modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
92:             )
93: 
94:             when {
95:                 uiState.cargando -> {
96:                     Box(
97:                         modifier = Modifier.fillMaxSize(),
98:                         contentAlignment = Alignment.Center
99:                     ) {
100:                         CircularProgressIndicator()
101:                     }
102:                 }
103: 
104:                 uiState.juegos.isEmpty() -> {
105:                     Box(
106:                         modifier = Modifier.fillMaxSize(),
107:                         contentAlignment = Alignment.Center
108:                     ) {
109:                         Text(text = stringResource(R.string.biblioteca_vacia))
110:                     }
111:                 }
112: 
113:                 else -> {
114:                     LazyColumn(
115:                         modifier = Modifier.fillMaxSize(),
116:                         // Deja hueco para que el FAB no tape la última fila.
117:                         contentPadding = PaddingValues(bottom = 88.dp)
118:                     ) {
119:                         items(items = uiState.juegos, key = { juego -> juego.id }) { juego ->
120:                             FilaJuego(juego = juego)
121:                             HorizontalDivider()
122:                         }
123:                     }
124:                 }
125:             }
126:         }
127:     }
128: 
129:     if (mostrarEstadisticas) {
130:         HojaEstadisticas(onCerrar = { mostrarEstadisticas = false })
131:     }
132: }
133: 
134: /** Una fila de la biblioteca: nombre, plataforma, género, estado y estrellas. */
135: @Composable
136: private fun FilaJuego(juego: Videojuego) {
137:     ListItem(
138:         headlineContent = { Text(text = juego.nombre) },
139:         supportingContent = {
140:             Text(
141:                 text = stringResource(
142:                     R.string.detalle_juego,
143:                     juego.plataforma,
144:                     juego.genero,
145:                     juego.estado
146:                 )
147:             )
148:         },
149:         trailingContent = {
150:             Text(text = stringResource(R.string.estrella).repeat(juego.valoracion))
151:         }
152:     )
153: }

**Tool: read**

**Input:**
```json
{
  "path": "app/src/main/java/com/example/gameshelf/ui/biblioteca/BibliotecaViewModel.kt"
}
```

Read file app/src/main/java/com/example/gameshelf/ui/biblioteca/BibliotecaViewModel.kt, lines 1-56
1: package com.example.gameshelf.ui.biblioteca
2: 
3: import androidx.lifecycle.ViewModel
4: import androidx.lifecycle.ViewModelProvider
5: import androidx.lifecycle.viewModelScope
6: import com.example.gameshelf.data.JuegosRepositorio
7: import kotlinx.coroutines.flow.SharingStarted
8: import kotlinx.coroutines.flow.StateFlow
9: import kotlinx.coroutines.flow.map
10: import kotlinx.coroutines.flow.stateIn
11: 
12: /**
13:  * Observa los juegos de Room y prepara el estado de la biblioteca.
14:  *
15:  * El texto de «Terminado» llega desde los recursos para no repetir a mano
16:  * los valores de las listas cerradas.
17:  */
18: class BibliotecaViewModel(
19:     juegosRepositorio: JuegosRepositorio,
20:     private val estadoTerminado: String
21: ) : ViewModel() {
22: 
23:     val uiState: StateFlow<BibliotecaUiState> = juegosRepositorio.juegos
24:         .map { juegos ->
25:             val ordenados = juegos.sortedBy { it.nombre.lowercase() }
26:             BibliotecaUiState(
27:                 cargando = false,
28:                 juegos = ordenados,
29:                 total = ordenados.size,
30:                 terminados = ordenados.count { it.estado == estadoTerminado }
31:             )
32:         }
33:         .stateIn(
34:             scope = viewModelScope,
35:             started = SharingStarted.WhileSubscribed(5_000),
36:             initialValue = BibliotecaUiState()
37:         )
38: }
39: 
40: /**
41:  * Factoría del [BibliotecaViewModel]: le entrega el repositorio y el texto
42:  * del estado terminado, que Android no puede inyectar por su cuenta.
43:  */
44: class BibliotecaViewModelFactory(
45:     private val juegosRepositorio: JuegosRepositorio,
46:     private val estadoTerminado: String
47: ) : ViewModelProvider.Factory {
48: 
49:     @Suppress("UNCHECKED_CAST")
50:     override fun <T : ViewModel> create(modelClass: Class<T>): T {
51:         if (modelClass.isAssignableFrom(BibliotecaViewModel::class.java)) {
52:             return BibliotecaViewModel(juegosRepositorio, estadoTerminado) as T
53:         }
54:         throw IllegalArgumentException("ViewModel desconocido: ${modelClass.name}")
55:     }
56: }

**Tool: read**

**Input:**
```json
{
  "path": "app/src/main/java/com/example/gameshelf/ui/biblioteca/BibliotecaUiState.kt"
}
```

Read file app/src/main/java/com/example/gameshelf/ui/biblioteca/BibliotecaUiState.kt, lines 1-15
1: package com.example.gameshelf.ui.biblioteca
2: 
3: import com.example.gameshelf.data.Videojuego
4: 
5: /**
6:  * Estado de la pantalla de Biblioteca.
7:  *
8:  * Mientras Room no ha emitido la primera lista, [cargando] es true.
9:  */
10: data class BibliotecaUiState(
11:     val cargando: Boolean = true,
12:     val juegos: List<Videojuego> = emptyList(),
13:     val total: Int = 0,
14:     val terminados: Int = 0
15: )

**Tool: read**

**Input:**
```json
{
  "path": "app/src/main/java/com/example/gameshelf/ui/PantallaProvisional.kt"
}
```

Read file app/src/main/java/com/example/gameshelf/ui/PantallaProvisional.kt, lines 1-55
1: package com.example.gameshelf.ui
2: 
3: import androidx.compose.foundation.layout.Box
4: import androidx.compose.foundation.layout.fillMaxSize
5: import androidx.compose.foundation.layout.padding
6: import androidx.compose.material3.ExperimentalMaterial3Api
7: import androidx.compose.material3.Icon
8: import androidx.compose.material3.IconButton
9: import androidx.compose.material3.Scaffold
10: import androidx.compose.material3.Text
11: import androidx.compose.material3.TopAppBar
12: import androidx.compose.runtime.Composable
13: import androidx.compose.ui.Alignment
14: import androidx.compose.ui.Modifier
15: import androidx.compose.ui.graphics.vector.ImageVector
16: import androidx.compose.ui.res.stringResource
17: import androidx.compose.ui.res.vectorResource
18: import com.example.gameshelf.R
19: 
20: /**
21:  * Pantalla temporal para las rutas que se completan en fases posteriores.
22:  */
23: @OptIn(ExperimentalMaterial3Api::class)
24: @Composable
25: fun PantallaProvisional(
26:     titulo: String,
27:     onVolver: () -> Unit,
28:     modifier: Modifier = Modifier
29: ) {
30:     Scaffold(
31:         modifier = modifier.fillMaxSize(),
32:         topBar = {
33:             TopAppBar(
34:                 title = { Text(text = titulo) },
35:                 navigationIcon = {
36:                     IconButton(onClick = onVolver) {
37:                         Icon(
38:                             imageVector = ImageVector.vectorResource(R.drawable.ic_atras),
39:                             contentDescription = stringResource(R.string.volver)
40:                         )
41:                     }
42:                 }
43:             )
44:         }
45:     ) { innerPadding ->
46:         Box(
47:             modifier = Modifier
48:                 .padding(innerPadding)
49:                 .fillMaxSize(),
50:             contentAlignment = Alignment.Center
51:         ) {
52:             Text(text = stringResource(R.string.pantalla_provisional))
53:         }
54:     }
55: }

---

## Assistant

**Tool: read**

**Input:**
```json
{
  "path": "app/src/main/res/values/strings.xml"
}
```

Read file app/src/main/res/values/strings.xml, lines 1-23
1: <?xml version="1.0" encoding="utf-8"?>
2: <resources>
3:     <string name="app_name">GameShelf</string>
4: 
5:     <!-- P-01 Biblioteca -->
6:     <string name="biblioteca_titulo">Biblioteca</string>
7:     <string name="resumen_biblioteca">%1$d juegos · %2$d terminados</string>
8:     <string name="biblioteca_vacia">Todavía no hay juegos</string>
9:     <string name="detalle_juego">%1$s · %2$s · %3$s</string>
10:     <string name="estrella">★</string>
11:     <string name="abrir_perfil">Abrir perfil</string>
12:     <string name="anadir_juego">Añadir juego</string>
13:     <string name="estadisticas">Estadísticas</string>
14:     <string name="estadisticas_pendientes">Estadísticas pendientes</string>
15: 
16:     <!-- P-02 y P-03 provisionales -->
17:     <string name="perfil_titulo">Perfil</string>
18:     <string name="volver">Volver</string>
19:     <string name="pantalla_provisional">Pantalla en construcción</string>
20: 
21:     <!-- Valor de la lista cerrada de estados que usa el resumen -->
22:     <string name="estado_terminado">Terminado</string>
23: </resources>

**Tool: read**

**Input:**
```json
{
  "path": "app/src/main/res/raw/catalogo.csv"
}
```

Read file app/src/main/res/raw/catalogo.csv, lines 1-6
1: nombre;plataforma;genero;estado;valoracion
2: Hollow Knight;PC;Aventura;Terminado;5
3: The Legend of Zelda: Ocarina of Time;Nintendo Switch;Aventura;Terminado;5
4: Resident Evil 4;PlayStation;Acción;Jugando;4
5: Celeste;PC;Otro;Pendiente;5
6: Bloodborne;PlayStation;RPG;Pendiente;4

**Tool: read**

**Input:**
```json
{
  "path": "app/build.gradle.kts"
}
```

Read file app/build.gradle.kts, lines 1-61
1: plugins {
2:     alias(libs.plugins.android.application)
3:     alias(libs.plugins.kotlin.compose)
4:     alias(libs.plugins.ksp)
5: }
6: 
7: android {
8:     namespace = "com.example.gameshelf"
9:     compileSdk {
10:         version = release(37)
11:     }
12: 
13:     defaultConfig {
14:         applicationId = "com.example.gameshelf"
15:         minSdk = 24
16:         targetSdk = 37
17:         versionCode = 1
18:         versionName = "1.0"
19: 
20:         testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
21:     }
22: 
23:     buildTypes {
24:         release {
25:             optimization {
26:                 enable = false
27:             }
28:         }
29:     }
30:     compileOptions {
31:         sourceCompatibility = JavaVersion.VERSION_11
32:         targetCompatibility = JavaVersion.VERSION_11
33:     }
34:     buildFeatures {
35:         compose = true
36:     }
37: }
38: 
39: dependencies {
40:     implementation(platform(libs.androidx.compose.bom))
41:     implementation(libs.androidx.activity.compose)
42:     implementation(libs.androidx.compose.material3)
43:     implementation(libs.androidx.compose.ui)
44:     implementation(libs.androidx.compose.ui.graphics)
45:     implementation(libs.androidx.compose.ui.tooling.preview)
46:     implementation(libs.androidx.core.ktx)
47:     implementation(libs.androidx.lifecycle.runtime.ktx)
48:     implementation(libs.androidx.lifecycle.runtime.compose)
49:     implementation(libs.androidx.lifecycle.viewmodel.compose)
50:     implementation(libs.androidx.navigation.compose)
51:     implementation(libs.androidx.datastore.preferences)
52:     implementation(libs.androidx.room.runtime)
53:     ksp(libs.androidx.room.compiler)
54:     testImplementation(libs.junit)
55:     androidTestImplementation(platform(libs.androidx.compose.bom))
56:     androidTestImplementation(libs.androidx.compose.ui.test.junit4)
57:     androidTestImplementation(libs.androidx.espresso.core)
58:     androidTestImplementation(libs.androidx.junit)
59:     debugImplementation(libs.androidx.compose.ui.test.manifest)
60:     debugImplementation(libs.androidx.compose.ui.tooling)
61: }

**Tool: read**

**Input:**
```json
{
  "path": "gradle/libs.versions.toml"
}
```

Read file gradle/libs.versions.toml, lines 1-42
1: [versions]
2: agp = "9.3.3"
3: coreKtx = "1.19.1"
4: junit = "4.13.2"
5: junitVersion = "1.3.0"
6: espressoCore = "3.7.0"
7: lifecycleRuntimeKtx = "2.11.1"
8: activityCompose = "1.13.0"
9: kotlin = "2.2.10"
10: composeBom = "2026.02.01"
11: datastore = "1.3.0"
12: ksp = "2.3.6"
13: room = "2.8.5"
14: navigationCompose = "2.8.5"
15: 
16: [libraries]
17: androidx-core-ktx = { group = "androidx.core", name = "core-ktx", version.ref = "coreKtx" }
18: junit = { group = "junit", name = "junit", version.ref = "junit" }
19: androidx-junit = { group = "androidx.test.ext", name = "junit", version.ref = "junitVersion" }
20: androidx-espresso-core = { group = "androidx.test.espresso", name = "espresso-core", version.ref = "espressoCore" }
21: androidx-lifecycle-runtime-ktx = { group = "androidx.lifecycle", name = "lifecycle-runtime-ktx", version.ref = "lifecycleRuntimeKtx" }
22: androidx-lifecycle-runtime-compose = { group = "androidx.lifecycle", name = "lifecycle-runtime-compose", version.ref = "lifecycleRuntimeKtx" }
23: androidx-lifecycle-viewmodel-compose = { group = "androidx.lifecycle", name = "lifecycle-viewmodel-compose", version.ref = "lifecycleRuntimeKtx" }
24: androidx-activity-compose = { group = "androidx.activity", name = "activity-compose", version.ref = "activityCompose" }
25: androidx-compose-bom = { group = "androidx.compose", name = "compose-bom", version.ref = "composeBom" }
26: androidx-compose-ui = { group = "androidx.compose.ui", name = "ui" }
27: androidx-compose-ui-graphics = { group = "androidx.compose.ui", name = "ui-graphics" }
28: androidx-compose-ui-tooling = { group = "androidx.compose.ui", name = "ui-tooling" }
29: androidx-compose-ui-tooling-preview = { group = "androidx.compose.ui", name = "ui-tooling-preview" }
30: androidx-compose-ui-test-manifest = { group = "androidx.compose.ui", name = "ui-test-manifest" }
31: androidx-compose-ui-test-junit4 = { group = "androidx.compose.ui", name = "ui-test-junit4" }
32: androidx-compose-material3 = { group = "androidx.compose.material3", name = "material3" }
33: androidx-navigation-compose = { group = "androidx.navigation", name = "navigation-compose", version.ref = "navigationCompose" }
34: androidx-datastore-preferences = { group = "androidx.datastore", name = "datastore-preferences", version.ref = "datastore" }
35: androidx-room-compiler = { group = "androidx.room", name = "room-compiler", version.ref = "room" }
36: androidx-room-runtime = { group = "androidx.room", name = "room-runtime", version.ref = "room" }
37: 
38: [plugins]
39: android-application = { id = "com.android.application", version.ref = "agp" }
40: kotlin-compose = { id = "org.jetbrains.kotlin.plugin.compose", version.ref = "kotlin" }
41: ksp = { id = "com.google.devtools.ksp", version.ref = "ksp" }
42: 

---

## Assistant

_Thinking:_

All dependencies needed (Material3, lifecycle viewmodel compose, navigation) are present; no new dependencies needed. Let's also check HojaEstadisticas and GameShelfApplication, Theme to be thorough.

**Tool: read**

**Input:**
```json
{
  "path": "app/src/main/java/com/example/gameshelf/GameShelfApplication.kt"
}
```

Read file app/src/main/java/com/example/gameshelf/GameShelfApplication.kt, lines 1-15
1: package com.example.gameshelf
2: 
3: import android.app.Application
4: 
5: /** Punto de entrada de la app; conserva el contenedor de dependencias. */
6: class GameShelfApplication : Application() {
7: 
8:     lateinit var contenedor: AppContainer
9:         private set
10: 
11:     override fun onCreate() {
12:         super.onCreate()
13:         contenedor = AppContainer(this)
14:     }
15: }

**Tool: read**

**Input:**
```json
{
  "path": "app/src/main/java/com/example/gameshelf/ui/biblioteca/HojaEstadisticas.kt"
}
```

Read file app/src/main/java/com/example/gameshelf/ui/biblioteca/HojaEstadisticas.kt, lines 1-32
1: package com.example.gameshelf.ui.biblioteca
2: 
3: import androidx.compose.foundation.layout.Column
4: import androidx.compose.foundation.layout.fillMaxWidth
5: import androidx.compose.foundation.layout.padding
6: import androidx.compose.material3.ExperimentalMaterial3Api
7: import androidx.compose.material3.ModalBottomSheet
8: import androidx.compose.material3.Text
9: import androidx.compose.runtime.Composable
10: import androidx.compose.ui.Modifier
11: import androidx.compose.ui.res.stringResource
12: import androidx.compose.ui.unit.dp
13: import com.example.gameshelf.R
14: 
15: /**
16:  * Hoja inferior provisional de estadísticas (RF-09).
17:  *
18:  * Las barras por género se implementan a mano en la fase 9.
19:  */
20: @OptIn(ExperimentalMaterial3Api::class)
21: @Composable
22: fun HojaEstadisticas(onCerrar: () -> Unit) {
23:     ModalBottomSheet(onDismissRequest = onCerrar) {
24:         Column(
25:             modifier = Modifier
26:                 .fillMaxWidth()
27:                 .padding(24.dp)
28:         ) {
29:             Text(text = stringResource(R.string.estadisticas_pendientes))
30:         }
31:     }
32: }

---

## Assistant

_Thinking:_

Now I have full context. Phase 3 = RF-05, P-03 Añadir juego, validations apartado 7, strings.xml string arrays for plataformas, generos, estados (defined once), UI state in ViewModel, rotation preservation (ViewModel retained across configuration change), NavHost connection, insert via repository on IO dispatcher, back to Biblioteca without saving.

Important nuance: spec 4 says plataforma, género y estado are closed lists defined once as `string-array` in strings.xml (`plataformas`, `generos`, `estados`). Currently strings.xml has only `<string name="estado_terminado">Terminado</string>` and no string-arrays. Phase 3 should add the three `string-array`s, and update BibliotecaViewModel/NavHost to load `estado_terminado` from the `estados` array instead of a standalone string (to keep defined once). Note catalogo.csv already matches those values: PC, PlayStation, Nintendo Switch, Móvil; Aventura, Acción, Otro, RPG; Terminado, Jugando, Pendiente. Need to list exact values from spec:
- plataformas: PC, PlayStation, Xbox, Nintendo Switch, Móvil
- generos: Acción, Aventura, RPG, Estrategia, Deportes, Otro
- estados: Pendiente, Jugando, Terminado, Abandonado

Also "Selecciona…" separate string, not part of arrays.

Form design (P-03):
- TopAppBar with title R.string.anadir_juego and back navigation icon (R.drawable.ic_atras, contentDescription R.string.volver) -> navController.popBackStack()
- Scaffold with Column verticalScroll, padding, fields:
  - Nombre: OutlinedTextField, single line, max 60 chars (either keyboard cap via maxLines or input length limit; note validation 1..60, no solo espacios; could limit input to 60 so error only for blank, but spec says error message "Escribe el nombre del juego" for both empty and out of range — better to allow typing and validate trimmed length in 1..60, or limit max length and validate blank only; to conform with "de 1 a 60 caracteres" validate trimmed length and let error show; suggesting no hard input limit so validation can trigger >60, or limit with maxLength 60 and trimmed validation). I'd propose validation on guardado: `nombre.trim().let { it.isNotEmpty() && it.length <= 60 }` and not truncating input (so user sees error if too long). Consider also IME action Next.
  - Plataforma: selector with "Selecciona…" placeholder. Implementation options without new dependencies: `ExposedDropdownMenuBox` (Material3) with `ExposedDropdownMenu` + `DropdownMenuItem` reading `stringArrayResource(R.array.plataformas)`, plus "Selecciona…" as an extra first item or as label/placeholder. Spec says "selector con «Selecciona…»" and "«Selecciona…» es un texto aparte y no forma parte de las listas". Simplest: an `ExposedDropdownMenuBox` whose text field shows either selected value or `stringResource(R.string.selecciona)` (placeholder), and menu items = listOf(selecciona) + plataformas, where selecting "Selecciona…" resets to no selection (null). Or a FlowRow of FilterChips; but dropdown fits "selector con «Selecciona…»" and P-02 too. I'd propose reusable `SelectorCerrado` composable in ui/componentes or ui/anadir, taking `valor: String?`, `opciones: List<String>`, `textoSelecciona: String`, `etiqueta: String`, `error: String?`, `onElegir: (String?) -> Unit`. Material3 ExposedDropdownMenuBox is available (Material3 BOM 2026.02.01). Keep state in UiState, no rememberSaveable for form.
  - Género: same selector with `R.array.generos`.
  - Estado: selector default Pendiente from `estados` array first element passed into ViewModel/UiState; no error possible. Should be set from `stringArrayResource(R.array.estados).first()` (i.e., "Pendiente"), passed to ViewModel factory or initialized in UiState from parameter — must not hardcode "Pendiente" in code.
  - Valoración: 1..5 stars selector, no default. Use 5 IconButtons/TextButtons showing ☆/★ from R.string.estrella (or star icon vector). Spec says "selector de 1 a 5 estrellas, sin valor por defecto"; show five buttons, filled for <= valoracion, outlined/empty otherwise; contentDescription must come from strings.xml, e.g. `valoracion_estrellas` with `%1$d` or formatted resource for "Valorar con %1$d estrellas". Error under field "Elige una valoración".
  - Guardar button: enabled always (so pressing with empty form shows errors, PA-09), calls `onGuardar` -> ViewModel `guardar()` validates and either inserts or sets error fields. After successful insert, navigate back `onGuardado` callback -> navController.popBackStack(). Since insert is async, `guardar()` launches viewModelScope.launch(Dispatchers.IO) { repositorio.insertar(listOf(...)) } then posts `guardado = true` event or returns Boolean. Simpler robust approach: ViewModel `guardar(): Boolean`? Insert is suspend; could expose `UiState.guardado: Boolean` set after suspend insert completes, and screen does `LaunchedEffect(uiState.guardado) { if (uiState.guardado) onGuardado() }`. That handles back navigation only after persistence. Or use `viewModelScope.launch` with `onGuardado` callback passed to ViewModel (avoid coupling VM to navigation). Recommend UiState flag + LaunchedEffect.

State/error structure:
```
data class AnadirJuegoUiState(
    val nombre: String = "",
    val plataforma: String? = null,
    val genero: String? = null,
    val estado: String = "",
    val valoracion: Int? = null,
    val errorNombre: String? = null, // or Int resid? better String from stringResource passed into VM or validation returns boolean and UI resolves string
    val errorPlataforma: Boolean = false,
    ...
    val guardado: Boolean = false
)
```
To respect "todos los textos en strings.xml" and keep ViewModel clean of Context: ViewModel receives error strings (like BibliotecaViewModel receives estadoTerminado) via factory from composable `stringResource`, OR expose boolean error flags in UiState and the screen renders `stringResource(R.string.error_...)` when flag true. Latter is simpler and consistent with "pantallas solo leen estado y envían acciones", no strings in VM. I'd propose error flags (`errorNombre`, `errorPlataforma`, `errorGenero`, `errorValoracion`: Boolean) and stringResource in the screen. Clear each error as user edits that field (onNombreCambiar etc. sets corresponding flag false) — nice UX, not strictly required.

Validation rules mapping (apartado 7):
- nombre: `nombre.trim().isNotEmpty() && nombre.trim().length <= 60` → error "Escribe el nombre del juego" (R.string.error_nombre_juego)
- plataforma: `plataforma != null && plataforma in plataformas` → "Elige una plataforma" (R.string.error_plataforma)
- genero: `genero != null && genero in generos` → "Elige un género" (R.string.error_genero)
- estado: siempre válido (por defecto primer elemento de `estados`, "Pendiente")
- valoracion: `valoracion in 1..5` → "Elige una valoración" (R.string.error_valoracion)
- On guardar: evaluate all, set flags, if any error do not insert. On success: `Videojuego(nombre = nombre.trim(), plataforma = ..., genero = ..., estado = ..., valoracion = ...)` (trim name to satisfy "no solo espacios" consistency; note entity requires 1..60 and no solo espacios; storing trimmed avoids leading/trailing whitespace and ensures length <= 60). Insert via `repositorio.insertar(listOf(juego))` with `withContext(Dispatchers.IO)` (or DAO suspend already off-main because Room handles dispatcher for suspend queries, but explicit Dispatchers.IO consistent with non-blocking requirement).
- Guard against double-tap: `guardando` flag maybe, though not in spec; optional.

Rotation preservation: UiState lives in AnadirJuegoViewModel scoped to the composable route via `viewModel(factory = ...)` in NavHost; ViewModel survives configuration changes, so form content and errors are retained (PA-10). Ensure the `remember(factory)` keys don't recreate VM on rotation (factory recreated is fine; viewModel() reuses existing instance by store). Also state must not be stored in remember/rememberSaveable in the screen, per spec 8.

Files to modify/create:
1. `app/src/main/res/values/strings.xml`:
   - Add `string-array` `plataformas`, `generos`, `estados` with exact values from apartado 4 (single source of truth).
   - Remove `<string name="estado_terminado">Terminado</string>`? Better: keep `estado_terminado`? Spec says closed lists defined once; `estado_terminado` duplicates "Terminado". To avoid duplicating literal, derive terminado from `stringArrayResource(R.array.estados)` in NavHost (find index of "Terminado"? that would hardcode "Terminado" as search key). Alternative: order of `estados` array is Pendiente, Jugando, Terminado, Abandonado, so index 2 is Terminado. But relying on index is fragile. Or keep `estado_terminado` string resource as the single "Terminado" value and reference it inside the `estados` array? XML string-array supports `@string/estado_terminado` items! e.g. `<item>@string/estado_terminado</item>` inside `<string-array name="estados">`. That keeps literal "Terminado" defined once and works with `stringArrayResource`. That's elegant and avoids breaking BibliotecaViewModel/NavHost. Let's propose that: add the three string-arrays; in `estados` use `@string/estado_terminado` for the "Terminado" item so the literal isn't duplicated; or simply remove `estado_terminado` and pass `stringArrayResource(R.array.estados)[2]` with a comment. I think `@string/estado_terminado` item inside the array is best — keeps existing NavHost/BibliotecaViewModel untouched and single source of truth. Need to check Android `string-array` supports string resource references: yes, `<item>@string/foo</item>` is valid in string-array. `stringArrayResource` resolves them.
   - Add strings for P-03: `campo_nombre_juego`, `campo_plataforma`, `campo_genero`, `campo_estado`, `campo_valoracion` (labels), `selecciona` ("Selecciona…"), `guardar` ("Guardar"), error messages `error_nombre_juego`, `error_plataforma`, `error_genero`, `error_valoracion`, `valoracion_estrellas` (contentDescription formatted e.g. "Valorar con %1$d estrellas"), maybe `selector_plataforma` etc. content descriptions not needed if label is associated (ExposedDropdownMenuBox text field label serves as semantics, still better to set contentDescription? Keep simple).
   - Last spec: "Todos los textos de la interfaz en strings.xml" — uses uppercase? no.
2. `app/src/main/java/com/example/gameshelf/ui/anadir/AnadirJuegoUiState.kt` (nuevo): state data class as above.
3. `app/src/main/java/com/example/gameshelf/ui/anadir/AnadirJuegoViewModel.kt` (nuevo): holds MutableStateFlow<AnadirJuegoUiState>, validation, insert, factory taking `JuegosRepositorio` and default `estado` (from `R.array.estados` first item) and possibly allowed lists for defensive validation. To ensure closed lists are read from resources only, could pass `plataformas: List<String>` and `generos: List<String>` into factory as well (like estadoTerminado), then validation checks membership against those lists. This avoids hardcoded values in code completely and enforces "lo que se guarda en Room ... es el mismo texto de la lista". Recommend passing `plataformas` and `generos` (and `estadoPorDefecto`) to ViewModel factory from NavHost using `stringArrayResource`.
4. `app/src/main/java/com/example/gameshelf/ui/anadir/PantallaAnadirJuego.kt` (nuevo): Scaffold + TopAppBar with back icon, form with OutlinedTextField for name, reusable `SelectorCerrado` (ExposedDropdownMenuBox) for plataforma/género/estado, star selector for valoración, error Texts below each field, Guardar button, LaunchedEffect for guardado. Optionally a shared `SelectorCerrado` in `ui/componentes/SelectorCerrado.kt` so P-02 (phase 4) can reuse. Since "pasos pequeños, commit por paso", maybe place in `ui/anadir` now and move/reuse later; or create `ui/componentes/SelectorCerrado.kt` prepared for P-02/P-03. I'd suggest `ui/componentes/SelectorCerrado.kt` since spec 4 says both P-02 and P-03 read the same arrays and reuse makes sense.
5. `app/src/main/java/com/example/gameshelf/ui/navegacion/GameShelfNavHost.kt`: replace `PantallaProvisional` on `Rutas.ANADIR` with `PantallaAnadirJuego` + ViewModel factory using `contenedor.juegosRepositorio`, `stringArrayResource(R.array.plataformas)`, `stringArrayResource(R.array.generos)`, `stringArrayResource(R.array.estados).first()`, and `onVolver`/`onGuardado = { navController.popBackStack() }`.
6. Possibly `app/src/main/res/values/strings.xml` only resource change; no new dependencies in `libs.versions.toml` or `build.gradle.kts`.

PA coverage: PA-08, PA-09, PA-10 (RF-05), plus PA-25 (textos from strings.xml), PA-26 (assembleDebug), PA-24 (dark mode on P-03), and PA-06/PA-04 indirectly? No, phase 3 shouldn't break PA-06/07 (CSV load is phase 5/6?) Let's check phase order in spec: Fase 1 Room/DataStore/AppContainer, Fase 2 navegación/Biblioteca en lectura/hoja provisional, Fase 3 = RF-05 (this task), Fase 4 = RF-01/RF-02 Perfil, Fase 5 = RF-03 CSV, Fase 6 = RF-06 borrar, Fase 7 = RF-02 start destination? Hmm NavHost comment says "RF-02 cambiará el destino inicial en la fase 7". Anyway, PA-08/09/10 are the specific ones for RF-05; also PA-25 and PA-26 and PA-24 apply globally. Additionally mention checking PA-09 error messages exactly ("Escribe el nombre del juego", "Elige una plataforma", "Elige un género", "Elige una valoración") and PA-10 rotation.

Small steps / commit per step (norm: "Los cambios deben hacerse en pasos pequeños, con un commit por paso"), so propose splitting into e.g. 3 commits:
1. Recursos: string-arrays y textos de P-03 en strings.xml.
2. Estado + ViewModel + validación (AnadirJuegoUiState, AnadirJuegoViewModel) y conexión al repositorio.
3. UI (SelectorCerrado, PantallaAnadirJuego) + cableado en GameShelfNavHost.

Since we're in Plan mode, just present the plan in Spanish, concise but detailed enough. Don't modify files. Also mention no new dependencies, no tests created (spec 9), no builds/commits by me (AGENTS.md: la autora ejecuta pruebas y commits — but commits "por paso" means she makes them; I can note the proposed commit division). Actually AGENTS.md says "Los cambios deben hacerse en pasos pequeños, con un commit por paso" and "No ejecutes builds ni hagas commits: las pruebas y los commits los hace la autora". So mention proposed step division for her commits.

Let me also double-check "El contenido del formulario se conserva al girar el móvil": ViewModel survives rotation, but `remember(factory)` in NavHost: `viewModel(factory = factoria)` uses ViewModelStore scoped to NavBackStackEntry, survives config change; factory is created again but ignored because VM already exists. Good. Need to note that if valoración uses `stringResource(R.string.estrella)` etc., no state in UI.

One more consideration: `ExposedDropdownMenuBox` requires `ExperimentalMaterial3Api` and `menuAnchor` modifier on the text field, `ExposedDropdownMenu(expanded, onDismissRequest)` with `DropdownMenuItem`. For "Selecciona…" as the first menu item mapping to null, with label always shown and value = seleccion ?: "". Placeholder not needed if label is set; but spec says selector con «Selecciona…» — showing "Selecciona…" as the text when nothing is chosen is closer: set `value = valor ?: textoSelecciona` and include the "Selecciona…" option in the menu (maps to null), while the label is the field name. Note that "«Selecciona…» es un texto aparte y no forma parte de las listas" — building `listOf(textoSelecciona) + opciones` in the composable respects that.

Star selector: 5 buttons in a Row; star char from `R.string.estrella`; empty star could be another string `estrella_vacia` ("☆") in strings.xml to avoid hardcoding symbol in code. Good catch — "todos los textos de la interfaz en strings.xml", so add `estrella_vacia` ("☆") too, or use `R.string.estrella` with alpha for unfilled. Using alpha for unfilled avoids new symbol string and keeps single "★" resource. Simpler: same `★` text with `LocalContentColor.copy(alpha = if (i <= valoracion) 1f else 0.3f)`; contentDescription from `valoracion_estrellas` formatted. Good.

I should also note `withContext(Dispatchers.IO)` in repository insert or ViewModel: Room's suspend `@Insert` executes on Room's transaction/query dispatcher (off main), so it doesn't block main; but to align with "Las operaciones de Room ... no bloquean el hilo principal" we can note Room already runs suspend queries off main, and wrapping with `withContext(Dispatchers.IO)` is harmless/explicit.

Let's craft final response in Spanish, brief with sections: archivos, formulario y validaciones, pruebas/PA, pasos sugeridos. No need to write plan file (user didn't ask). Also state that I haven't modified anything and that she should switch agent to implement (Plan mode instruction: "If the user asks you to implement changes, do not do so. Tell them they need to switch agents.") Here she asked "Propón un plan breve", so no need to mention switching unless relevant; maybe a brief note at the end "Si te encaja, cambia de agente y lo implemento por pasos" — fine but keep concise.

Let me be careful with terminology: "fase 3" corresponds to RF-05. Check the detail of the button: "Botón «Guardar»" string `guardar`. Errors shown under each field with `Text(color = MaterialTheme.colorScheme.error, style = MaterialTheme.typography.bodySmall)`.

Also note that name max 60: TextField can set `maxLines = 1` but do not silently cut at 60 so validation can show error if >60; optionally `KeyboardOptions(imeAction = ImeAction.Next)`.

Let's write it.

He leído `AGENTS.md`, `ESPECIFICACION.md` y el código de las fases 1 y 2. El estado actual ya tiene Room, `JuegosRepositorio`, `AppContainer` y `NavHost` con la ruta `anadir` apuntando a `PantallaProvisional`; no hace falta añadir ninguna dependencia.

## Plan para RF-05 (P-03 Añadir juego)

### 1. Recursos (`app/src/main/res/values/strings.xml`)
- Definir una sola vez las listas cerradas del apartado 4 como `string-array`: `plataformas` (PC, PlayStation, Xbox, Nintendo Switch, Móvil), `generos` (Acción, Aventura, RPG, Estrategia, Deportes, Otro) y `estados` (Pendiente, Jugando, Terminado, Abandonado). En `estados`, usar `<item>@string/estado_terminado</item>` para no duplicar el literal «Terminado» que ya consume `BibliotecaViewModel`.
- Añadir textos de P-03: etiquetas de campo, `selecciona` («Selecciona…»), `guardar`, `valoracion_estrellas` (para `contentDescription`, con `%1$d`) y los cuatro mensajes de error del apartado 7: «Escribe el nombre del juego», «Elige una plataforma», «Elige un género», «Elige una valoración». Reusar `estrella` (★) para las estrellas, con opacidad para las no seleccionadas.

### 2. Estado y lógica (`ui/anadir/`)
- **`AnadirJuegoUiState.kt`**: `nombre`, `plataforma: String?`, `genero: String?`, `estado: String`, `valoracion: Int?`, flags de error (`errorNombre`, `errorPlataforma`, `errorGenero`, `errorValoracion`) y `guardado: Boolean`. Todos los textos de error se resuelven en la pantalla con `stringResource`, así el ViewModel no lleva literales.
- **`AnadirJuegoViewModel.kt`**: `MutableStateFlow<AnadirJuegoUiState>` con métodos `onNombreCambiar`, `onPlataformaElegir`, `onGeneroElegir`, `onEstadoElegir`, `onValoracionElegir` (cada uno limpia su error) y `guardar()`. La factoría recibe `JuegosRepositorio`, `plataformas`, `generos` y `estadoPorDefecto` leídos de los `string-array`, para validar pertenencia a las listas cerradas y fijar Pendiente por defecto sin escribir valores a mano en Kotlin.
- `guardar()` valida todo antes de tocar Room:
  - nombre: `trim()` no vacío y longitud 1..60;
  - plataforma y género: no nulos y presentes en sus listas cerradas;
  - estado: siempre válido (valor por defecto del array);
  - valoración: `1..5` no nulo.
  Si hay errores, activa los flags y no inserta. Si todo es válido, inserta `Videojuego(nombre = nombre.trim(), ...)` en `viewModelScope` (suspend de Room fuera del hilo principal) y marca `guardado = true` solo tras completar la inserción.

### 3. Interfaz
- **`ui/componentes/SelectorCerrado.kt`** (nuevo, reutilizable en P-02): `ExposedDropdownMenuBox` de Material 3 con etiqueta, valor actual o «Selecciona…», menú con `listOf(textoSelecciona) + opciones` (elegir «Selecciona…» devuelve `null`) y texto de error debajo.
- **`ui/anadir/PantallaAnadirJuego.kt`** (nuevo): `Scaffold` con `TopAppBar` (título `anadir_juego` y icono `ic_atras` que llama `onVolver`), columna con scroll para nombre (`OutlinedTextField`, una línea), los tres selectores cerrados y fila de 5 botones de estrellas sin valor inicial. Botón «Guardar» siempre pulsable (así PA-09 muestra los errores) y `LaunchedEffect(uiState.guardado)` que llama `onGuardado` para volver a Biblioteca. El estado del formulario vive únicamente en el ViewModel, por lo que se conserva al girar el móvil (PA-10).
- **`ui/navegacion/GameShelfNavHost.kt`**: sustituir `PantallaProvisional` en `Rutas.ANADIR` por `PantallaAnadirJuego`, creando el `AnadirJuegoViewModel` con la factoría y los arrays de recursos; `onVolver` y `onGuardado` hacen `navController.popBackStack()`.

### Pruebas de aceptación a comprobar en el emulador
- **PA-08** (RF-05): alta con todos los campos válidos → vuelve a Biblioteca, aparece y persiste al reabrir.
- **PA-09** (RF-05): Guardar sin rellenar nada → cuatro errores bajo los campos, no se añade; probar también nombre con solo espacios y >60 caracteres, y valoración fuera de 1..5.
- **PA-10** (RF-05): rellenar medio formulario y girar → no se pierde nada.
- **PA-24**, **PA-25**, **PA-26**: legibilidad en modo oscuro en P-03, todos los textos desde `strings.xml` y `assembleDebug` sin errores.

### Pasos sugeridos (un commit por paso, ejecución y verificación a tu cargo)
1. `strings.xml`: listas cerradas y textos de P-03.
2. `AnadirJuegoUiState` + `AnadirJuegoViewModel` con validación e inserción.
3. `SelectorCerrado` + `PantallaAnadirJuego` + cableado en `GameShelfNavHost`.

No he modificado ningún archivo ni ejecutado builds; cuando quieras, cambia de agente y lo implemento en estos tres pasos.

---

## User

El plan me parece bien. Antes de aprobarlo, comprueba en ESPECIFICACION.md que los límites y reglas de validación que propones coinciden exactamente con el apartado 7, especialmente la longitud del nombre.

Confirma también cómo conservarás el estado del formulario al girar el dispositivo.
 

---

## Assistant

_Thinking:_

Let's re-read apartado 7 and apartado 4 of ESPECIFICACION.md carefully to confirm exact rules, especially name length. We already read them, but let's verify with a targeted read to be exact.

Voy a releer literalmente el apartado 7 (y el 4, que relaciona las restricciones) para contrastarlo con lo propuesto.

**Tool: read**

**Input:**
```json
{
  "path": "ESPECIFICACION.md",
  "offset": 39,
  "limit": 15
}
```

Read file ESPECIFICACION.md, lines 39-53
39: ### Entidad Videojuego (tabla `videojuegos`)
40: 
41: | Campo        | Tipo     | Restricciones                                                                      |
42: |--------------|----------|------------------------------------------------------------------------------------|
43: | `id`         | `Long`   | Clave primaria, autogenerada                                                       |
44: | `nombre`     | `String` | Obligatorio, de 1 a 60 caracteres, no solo espacios. Se permiten nombres repetidos |
45: | `plataforma` | `String` | Obligatorio. Una de: PC, PlayStation, Xbox, Nintendo Switch, Móvil                 |
46: | `genero`     | `String` | Obligatorio. Uno de: Acción, Aventura, RPG, Estrategia, Deportes, Otro             |
47: | `estado`     | `String` | Obligatorio. Uno de: Pendiente, Jugando, Terminado, Abandonado                     |
48: | `valoracion` | `Int`    | Obligatorio. Entero de 1 a 5                                                       |
49: 
50: ### Listas cerradas
51: 
52: Plataforma, género y estado se definen una sola vez en `res/values/strings.xml` como `string-array` (`plataformas`, `generos`, `estados`). Los desplegables de P-02 y P-03 y la selección múltiple de géneros leen esas listas, y lo que se guarda en Room y en DataStore es el mismo texto de la lista, nunca un texto escrito a mano. «Selecciona…» es un texto aparte y no forma parte de las listas. Los valores de `catalogo.csv` deben coincidir exactamente con estas listas.
53: 
[Output truncated. Continue reading with offset: 54]

**Tool: read**

**Input:**
```json
{
  "path": "ESPECIFICACION.md",
  "offset": 142,
  "limit": 16
}
```

Read file ESPECIFICACION.md, lines 142-157
142: ## 7. Validaciones
143: 
144: | Campo                | Regla                                                           | Si no se cumple                          |
145: |----------------------|-----------------------------------------------------------------|------------------------------------------|
146: | Perfil: nombre       | No vacío ni solo espacios; de 1 a 40 caracteres                 | «Escribe tu nombre» bajo el campo; no guarda |
147: | Perfil: edad         | Número entero de 1 a 120                                        | «La edad debe estar entre 1 y 120» bajo el campo; no guarda |
148: | Perfil: plataforma   | Opcional. Si se elige, una de la lista cerrada                  | No hay error posible                     |
149: | Perfil: géneros      | Opcional. Cualquier combinación de la lista cerrada             | No hay error posible                     |
150: | Juego: nombre        | No vacío ni solo espacios; de 1 a 60 caracteres                 | «Escribe el nombre del juego» bajo el campo; no guarda |
151: | Juego: plataforma    | Obligatoria; distinta de «Selecciona…»                          | «Elige una plataforma» bajo el campo; no guarda |
152: | Juego: género        | Obligatorio; distinto de «Selecciona…»                          | «Elige un género» bajo el campo; no guarda |
153: | Juego: estado        | Siempre tiene valor (por defecto Pendiente)                     | No hay error posible                     |
154: | Juego: valoración    | Obligatoria; entero de 1 a 5                                    | «Elige una valoración» bajo el campo; no guarda |
155: 
156: Las reglas coinciden con las restricciones del apartado 4. Todos los mensajes están en `strings.xml`.
157: 
[Output truncated. Continue reading with offset: 158]

---

## Assistant

_Thinking:_

Confirm exact match. Important nuance about name length: "No vacío ni solo espacios; de 1 a 60 caracteres". My plan said `nombre.trim().isNotEmpty() && nombre.trim().length <= 60`, which checks length after trimming. Is that exactly right? Consider a name of 61 chars including leading/trailing spaces, e.g. 60 meaningful chars + 1 space: trimmed length 60 -> passes under my rule, but raw length is 61 -> "de 1 a 60 caracteres" would arguably fail if counting raw characters. Also consider "no vacío ni solo espacios": trimmed emptiness catches blank-only. For length, the spec's apartado 4 says "Obligatorio, de 1 a 60 caracteres, no solo espacios" — the same phrase. To be strict and avoid ambiguity, validate on the raw entered string `nombre.length in 1..60` AND `nombre.isNotBlank()` (or `nombre.trim().isNotEmpty()`), and store `nombre.trim()`. That way a 61-character input (even with spaces) is rejected rather than silently accepted after trimming. However, if we store trimmed, a 60-char string with trailing space (61 raw) rejected; better conservative: validate `nombre.isNotBlank() && nombre.length <= 60` on the raw input, then store `nombre.trim()`. Both blank-only and >60 get the single error «Escribe el nombre del juego» as specified (only one error message for the field). Note there's no separate length error message in apartado 7 — so exceeding 60 shows the same «Escribe el nombre del juego» message, matching "Si no se cumple" column.

My earlier plan said `trim()` no vacío y longitud 1..60 — ambiguous whether length applies before or after trim. Clarify now: apply length check to the raw text (as typed), plus blank check; no hard input truncation in the TextField so >60 can actually trigger the error (PA-09 / validation check), and store trimmed value only after validation succeeds. Note trimming can only reduce length, so stored value always 1..60 and non-blank. Also note Kotlin `String.length` counts UTF-16 code units (characters for typical Spanish text); spec says "caracteres" so `length` is the natural interpretation, no grapheme library added.

Also confirm rotation preservation: ViewModel scoped to the composable destination in NavHost via `viewModel(factory = factoria)`; ViewModelStore of NavBackStackEntry survives Activity recreation on configuration change, so MutableStateFlow<AnadirJuegoUiState> keeps all fields and error flags. The screen has no `rememberSaveable`/`remember` for form data, only reads `uiState` and sends actions. `remember(contenedor, plataformas, generos, estadoPorDefecto)` only builds the factory; viewModel() reuses existing instance even if factory object is recreated on rotation. Also note: we must not call `popBackStack` until `guardado = true` and avoid re-triggering `LaunchedEffect` navigation twice (guardado is a one-shot flag in VM that lives as long as the destination; `LaunchedEffect(uiState.guardado)` runs once on transition false→true). On rotation before saving, state is preserved; on rotation after saving, the destination is already popped.

Let's respond concisely in Spanish with the exact table comparison and the rotation explanation, noting the adjustment to length validation on raw text. Stay in plan mode, no file changes.

Confirmado contra el apartado 7 (líneas 142-156) y el apartado 4 (líneas 41-48): las reglas coinciden, con una precisión importante sobre la longitud del nombre.

| Campo | Apartado 7 | Implementación propuesta |
|---|---|---|
| Juego: nombre | No vacío ni solo espacios; **de 1 a 60 caracteres** → «Escribe el nombre del juego» | `nombre.isNotBlank() && nombre.length in 1..60` sobre **el texto tal como se escribe** (sin recortar antes de validar) |
| Juego: plataforma | Obligatoria; distinta de «Selecciona…» → «Elige una plataforma» | `plataforma != null && plataforma in plataformas` («Selecciona…» se mapea a `null` y no está en el array) |
| Juego: género | Obligatorio; distinta de «Selecciona…» → «Elige un género» | `genero != null && genero in generos` |
| Juego: estado | Siempre tiene valor (por defecto Pendiente); sin error | Primer elemento de `R.array.estados` pasado al ViewModel; sin validación de error |
| Juego: valoración | Obligatoria; entero de 1 a 5 → «Elige una valoración» | `valoracion != null && valoracion in 1..5` |

**Aclaración sobre el nombre (punto que ajusto respecto al plan anterior):** donde antes escribí «`trim()` no vacío y longitud 1..60», la comprobación de longitud debe hacerse sobre el texto **sin recortar**, no sobre `nombre.trim()`. Así, 61 caracteres (aunque alguno sea un espacio al final) se rechazan, cumpliendo estrictamente «de 1 a 60 caracteres». El `trim()` solo se aplica al construir el `Videojuego` tras validar, para no guardar espacios sobrantes; como recortar nunca aumenta la longitud, el valor guardado siempre cumple 1..60 y no es solo espacios. Además, no limito la entrada del `OutlinedTextField` a 60 caracteres para que un exceso pueda mostrar el error en lugar de cortarse en silencio; el apartado 7 prevé un único mensaje para este campo, así que nombre vacío, solo espacios o demasiado largo muestran todos «Escribe el nombre del juego».

**Conservación del estado al girar el móvil (PA-10):**
- El formulario vive en `MutableStateFlow<AnadirJuegoUiState>` inside `AnadirJuegoViewModel`, **no** en `remember`/`rememberSaveable` de la pantalla (según el apartado 8).
- El ViewModel se obtiene en `GameShelfNavHost` dentro de `composable(Rutas.ANADIR)` con `viewModel(factory = factoria)`, por lo que queda asociado al `NavBackStackEntry` de esa ruta. Ese ViewModelStore sobrevive a la recreación de la Activity por cambio de configuración: al girar, `viewModel()` devuelve la misma instancia y el `UiState` conserva nombre, plataforma, género, estado, valoración y los flags de error, aunque `remember(...)` reconstruya la factoría.
- La pantalla solo lee `uiState` y llama a los métodos del ViewModel; `onVolver` y `onGuardado` (`popBackStack()`) se ejecutan desde el `NavHost`, sin guardar nada en la UI.

El resto del plan queda igual; no he modificado ningún archivo. Si te encaja esta precisión, cambia de agente y lo implemento en los tres pasos indicados.

---

## User

Implementa el plan de la fase 3

---

## Assistant

_Thinking:_

Now we implement. Follow AGENTS.md norms: Spanish responses/comments, small steps with commit per step — but "No ejecutes builds (assembleDebug, gradlew) ni hagas commits: las pruebas y los commits los hace la autora." So we make changes in small steps but do NOT commit, and do NOT run gradle. We should organize changes into 3 clear steps and tell her the suggested commits. Actually "Los cambios deben hacerse en pasos pequeños, con un commit por paso" + "No ... hagas commits: ... los commits los hace la autora" => we do the changes stepwise (can tell her at the end the 3 commits to make). Let's implement all three steps sequentially, checking content carefully since we cannot compile.

Let's design in detail.

### Step 1: strings.xml

Add `string-array`s and P-03 strings. Current strings.xml:
```
<?xml version="1.0" encoding="utf-8"?>
<resources>
    <string name="app_name">GameShelf</string>

    <!-- P-01 Biblioteca -->
    ...
    <!-- P-02 y P-03 provisionales -->
    <string name="perfil_titulo">Perfil</string>
    <string name="volver">Volver</string>
    <string name="pantalla_provisional">Pantalla en construcción</string>

    <!-- Valor de la lista cerrada de estados que usa el resumen -->
    <string name="estado_terminado">Terminado</string>
</resources>
```

New:
```
    <!-- P-03 Añadir juego -->
    <string name="campo_nombre_juego">Nombre</string>
    <string name="campo_plataforma">Plataforma</string>
    <string name="campo_genero">Género</string>
    <string name="campo_estado">Estado</string>
    <string name="campo_valoracion">Valoración</string>
    <string name="selecciona">Selecciona…</string>
    <string name="guardar">Guardar</string>
    <string name="valoracion_estrellas">Valorar con %1$d estrellas</string>
    <string name="error_nombre_juego">Escribe el nombre del juego</string>
    <string name="error_plataforma">Elige una plataforma</string>
    <string name="error_genero">Elige un género</string>
    <string name="error_valoracion">Elige una valoración</string>
```
Note `pantalla_provisional` still used by P-02 provisional, keep comment updated to "P-02 provisional".

Lists:
```
    <!-- Listas cerradas: única fuente de plataformas, géneros y estados (apartado 4) -->
    <string-array name="plataformas">
        <item>PC</item>
        <item>PlayStation</item>
        <item>Xbox</item>
        <item>Nintendo Switch</item>
        <item>Móvil</item>
    </string-array>

    <string-array name="generos">
        <item>Acción</item>
        <item>Aventura</item>
        <item>RPG</item>
        <item>Estrategia</item>
        <item>Deportes</item>
        <item>Otro</item>
    </string-array>

    <string-array name="estados">
        <item>Pendiente</item>
        <item>Jugando</item>
        <item>@string/estado_terminado</item>
        <item>Abandonado</item>
    </string-array>
```
Check CSV values match: PC, Nintendo Switch, PlayStation; Aventura, Acción, Otro, RPG; Terminado, Jugando, Pendiente. Yes.

Android string-array with `<item>@string/estado_terminado</item>`: valid resource reference; `stringArrayResource` will resolve it. Let's double check: In Android resources, `<string-array>` items can be string literals or references to other string resources (`@string/...`). Yes, resource compiler supports references inside array items. `resources.getStringArray(R.array.estados)` returns resolved strings. Good.

### Step 2: AnadirJuegoUiState.kt and AnadirJuegoViewModel.kt

Package `com.example.gameshelf.ui.anadir`.

```kotlin
package com.example.gameshelf.ui.anadir

/**
 * Estado del formulario de P-03 (Añadir juego).
 *
 * Vive en el ViewModel para conservarse al girar el dispositivo.
 * Los errores son indicadores: los textos se resuelven en la pantalla
 * desde strings.xml.
 */
data class AnadirJuegoUiState(
    val nombre: String = "",
    val plataforma: String? = null,
    val genero: String? = null,
    val estado: String = "",
    val valoracion: Int? = null,
    val errorNombre: Boolean = false,
    val errorPlataforma: Boolean = false,
    val errorGenero: Boolean = false,
    val errorValoracion: Boolean = false,
    val guardado: Boolean = false
)
```

ViewModel:
```kotlin
package com.example.gameshelf.ui.anadir

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.gameshelf.data.JuegosRepositorio
import com.example.gameshelf.data.Videojuego
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

/** Lógica del formulario de alta de juegos (P-03, RF-05). */
class AnadirJuegoViewModel(
    private val juegosRepositorio: JuegosRepositorio,
    private val plataformas: List<String>,
    private val generos: List<String>,
    estadoPorDefecto: String
) : ViewModel() {

    private val _uiState = MutableStateFlow(AnadirJuegoUiState(estado = estadoPorDefecto))
    val uiState: StateFlow<AnadirJuegoUiState> = _uiState.asStateFlow()

    fun onNombreCambiar(nombre: String) {
        _uiState.update { it.copy(nombre = nombre, errorNombre = false) }
    }

    fun onPlataformaElegir(plataforma: String?) {
        _uiState.update { it.copy(plataforma = plataforma, errorPlataforma = false) }
    }

    fun onGeneroElegir(genero: String?) {
        _uiState.update { it.copy(genero = genero, errorGenero = false) }
    }

    fun onEstadoElegir(estado: String) {
        _uiState.update { it.copy(estado = estado) }
    }

    fun onValoracionElegir(valoracion: Int) {
        _uiState.update { it.copy(valoracion = valoracion, errorValoracion = false) }
    }

    /**
     * Valida el formulario según el apartado 7 y, si es correcto, inserta el juego.
     * La inserción se hace en el ámbito del ViewModel, fuera del hilo principal.
     */
    fun guardar() {
        val actual = _uiState.value
        val nombreValido = actual.nombre.isNotBlank() && actual.nombre.length in 1..60
        val plataformaValida = actual.plataforma != null && actual.plataforma in plataformas
        val generoValido = actual.genero != null && actual.genero in generos
        val valoracionValida = actual.valoracion != null && actual.valoracion in 1..5

        val hayErrores = !nombreValido || !plataformaValida || !generoValido || !valoracionValida
        _uiState.update {
            it.copy(
                errorNombre = !nombreValido,
                errorPlataforma = !plataformaValida,
                errorGenero = !generoValido,
                errorValoracion = !valoracionValida
            )
        }
        if (hayErrores) return

        val juego = Videojuego(
            nombre = actual.nombre.trim(),
            plataforma = actual.plataforma!!,
            genero = actual.genero!!,
            estado = actual.estado,
            valoracion = actual.valoracion!!
        )
        viewModelScope.launch {
            juegosRepositorio.insertar(listOf(juego))
            _uiState.update { it.copy(guardado = true) }
        }
    }
}

/** Factoría del [AnadirJuegoViewModel]: entrega el repositorio y las listas cerradas de recursos. */
class AnadirJuegoViewModelFactory(
    private val juegosRepositorio: JuegosRepositorio,
    private val plataformas: List<String>,
    private val generos: List<String>,
    private val estadoPorDefecto: String
) : ViewModelProvider.Factory {

    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(AnadirJuegoViewModel::class.java)) {
            return AnadirJuegoViewModel(
                juegosRepositorio,
                plataformas,
                generos,
                estadoPorDefecto
            ) as T
        }
        throw IllegalArgumentException("ViewModel desconocido: ${modelClass.name}")
    }
}
```

Note: `actual.nombre.length in 1..60` with `isNotBlank()` - `isNotBlank()` already implies length >= 1, so `in 1..60` equivalent to `<= 60` but explicit matches spec "de 1 a 60 caracteres". Good.

`onValoracionElegir(valoracion: Int)`: star selector buttons select 1..5; no way to unset (spec says "sin valor por defecto", not "se puede deseleccionar"). Fine.

One potential issue: double click on Guardar could launch two inserts before `guardado` becomes true. Could add `guardando: Boolean` guard. Spec doesn't mention duplicates in P-03, but safer: add `guardando` to state, set true at start of launch, and early-return `if (_uiState.value.guardando || _uiState.value.guardado) return`. Actually to keep state minimal per plan, maybe add simple guard in ViewModel using a private var `guardando = false`? But state in UiState is cleaner; though plan specified exact fields. Adding `guardando: Boolean = false` is a small robustness improvement and doesn't violate spec. Let's consider: with a fast double tap, two coroutines launched both insert. Using `if (_uiState.value.guardado) return` wouldn't prevent since guardado set after insert. A `guardando` flag set synchronously before `viewModelScope.launch` prevents it. Let's include `guardando` field in UiState and check at start of `guardar()`. This is a minor addition; but careful: if insertion fails, guardando stays true — however no error handling specified; Room insert failure is exceptional. Or set `guardando = true` in launch before insert; the launch body executes synchronously up to first suspension, so `viewModelScope.launch { _uiState.update { it.copy(guardando = true) }; ... }` runs immediately on main dispatcher, so second tap sees true. Fine. Simpler: set `_uiState.update { it.copy(guardando = true) }` right before launch (synchronously) and then launch insert. Both fine. I'll add it — keep plan fidelity while avoiding duplicate inserts. Hmm, but adding extra state not in plan might be considered deviation; it's harmless and good quality. I'll mention briefly.

Actually, let's keep it simple and aligned with plan: no `guardando` needed? Risk of double insert on rapid double-tap is real in emulators and would break PA-08 if user taps twice. I'll include it and mention in summary as a small safeguard. Let's do it cleanly:

```
    fun guardar() {
        if (_uiState.value.guardando || _uiState.value.guardado) return
        ...
        if (hayErrores) return

        val juego = ...
        _uiState.update { it.copy(guardando = true) }
        viewModelScope.launch {
            juegosRepositorio.insertar(listOf(juego))
            _uiState.update { it.copy(guardado = true) }
        }
    }
```
And UiState has `val guardando: Boolean = false`. On rotation while saving, `guardando` true preserved; `LaunchedEffect(uiState.guardado)` triggers when navigation completes? Wait — if rotation happens while insert is in flight, ViewModel survives, coroutine continues, `guardado` set true, screen recomposes and LaunchedEffect triggers popBackStack. Good.

### Step 3: UI

`ui/componentes/SelectorCerrado.kt`:

```kotlin
package com.example.gameshelf.ui.componentes

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.example.gameshelf.R

/**
 * Selector de una opción de una lista cerrada, con «Selecciona…» como valor vacío.
 *
 * La lista de opciones y el texto de «Selecciona…» llegan desde strings.xml;
 * este componente no contiene ningún valor de las listas cerradas.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SelectorCerrado(
    etiqueta: String,
    valor: String?,
    opciones: List<String>,
    textoSelecciona: String,
    error: String?,
    onElegir: (String?) -> Unit,
    modifier: Modifier = Modifier
) {
    var expandido by remember { mutableStateOf(false) }
    val todos = remember(textoSelecciona, opciones) { listOf(textoSelecciona) + opciones }

    Column(modifier = modifier.fillMaxWidth()) {
        ExposedDropdownMenuBox(
            expanded = expandido,
            onExpandedChange = { expandido = it }
        ) {
            OutlinedTextField(
                value = valor ?: textoSelecciona,
                onValueChange = {},
                label = { Text(text = etiqueta) },
                readOnly = true,
                singleLine = true,
                isError = error != null,
                trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expandido) },
                colors = ExposedDropdownMenuDefaults.outlinedTextFieldColors(),
                modifier = Modifier
                    .menuAnchor(ExposedDropdownMenuBoxScope.MenuAnchorType.Primary)
                    .fillMaxWidth()
            )
            ExposedDropdownMenu(
                expanded = expandido,
                onDismissRequest = { expandido = false }
            ) {
                todos.forEach { opcion ->
                    DropdownMenuItem(
                        text = { Text(text = opcion) },
                        onClick = {
                            onElegir(opcion.takeIf { it != textoSelecciona })
                            expandido = false
                        }
                    )
                }
            }
        }
        if (error != null) {
            Text(
                text = error,
                color = MaterialTheme.colorScheme.error,
                style = MaterialTheme.typography.bodySmall,
                modifier = Modifier.padding(start = 16.dp, top = 4.dp)
            )
        }
    }
}
```

Careful with `menuAnchor` API in Compose Material3 BOM 2026.02.01: In newer M3 versions, `Modifier.menuAnchor()` was deprecated in favor of `Modifier.menuAnchor(ExposedDropdownMenuBoxScope.MenuAnchorType.Primary)` or `menuAnchor(MenuAnchorType.Primary)` where `MenuAnchorType` is ` androidx.compose.material3.MenuAnchorType`. Let me recall precisely.

In Material3 1.3.x: `ExposedDropdownMenuBoxScope.menuAnchor(MenuAnchorType)`:
```
@Composable
fun Modifier.menuAnchor(type: MenuAnchorType): Modifier
```
with `MenuAnchorType` enum in `androidx.compose.material3` having `Primary`, `Secondary`. In 1.2.x there was `Modifier.menuAnchor()` with no args. In 1.3.0+, `Modifier.menuAnchor()` deprecated, `menuAnchor(MenuAnchorType.Primary)` recommended. There's also `ExperimentalMaterial3Api` annotation on `MenuAnchorType`? Let's check by searching local Gradle cache for the actual Material3 version and API. We can inspect the cached AAR/jar or use javap if available. Let's check the gradle cache to be certain — we can't run gradle builds (AGENTS.md forbids assembleDebug/gradlew), but reading cached files is allowed. Let's look.

First check what's in `~/.gradle/caches/modules-2/files-2.1/androidx.compose.material3/material3/` to see version and inspect `ExposedDropdownMenuBoxKt` class signatures via `javap` if java is available. Let's do that.

Also check `ExposedDropdownMenuDefaults.outlinedTextFieldColors()` exists in that version.

Another consideration: P-03's estado selector has no "Selecciona…" error but spec says "estado (selector, por defecto Pendiente)" — using the same `SelectorCerrado` with `textoSelecciona` and `error = null` would allow selecting "Selecciona…" → null, which would break state (non-null required). Better: for estado, pass a simpler variant or pass `opciones` and `permitirVacio = false`. Since the spec says estado always has value, I'd add a parameter `permitirSelecciona: Boolean = true` to `SelectorCerrado`, or create the estado selector with `todos = opciones` when `permitirSelecciona = false` and `onElegir` receives `String` non-null... but signature `(String?) -> Unit` still works if estado's callback handles null defensively (`it?.let(::onEstadoElegir)`). Cleaner: add `permitirVacio: Boolean = true` parameter; when false, menu shows only `opciones` and no "Selecciona…" item. For estado, `valor` is never null so `valor ?: textoSelecciona` displays it. Let's include `permitirVacio` to make estado safe.

Let's verify the M3 API from cache first.

Voy a comprobar la API exacta de Material 3 en la caché de Gradle antes de escribir el selector, para evitar inconsistencias al compilar.

**Tool: shell**

**Input:**
```json
{
  "command": "Get-ChildItem \"$env:USERPROFILE\\.gradle\\caches\\modules-2\\files-2.1\\androidx.compose.material3\\material3\" -ErrorAction SilentlyContinue | Select-Object -ExpandProperty Name"
}
```

1.5.0


---

## Assistant

_Thinking:_

Material3 1.5.0 (from BOM 2026.02.01). Let's inspect the classes jar with javap for `ExposedDropdownMenuBoxKt` and `ExposedDropdownMenuBoxScope` and `MenuAnchorType`.

**Tool: shell**

**Input:**
```json
{
  "command": "Get-ChildItem \"$env:USERPROFILE\\.gradle\\caches\\modules-2\\files-2.1\\androidx.compose.material3\\material3\\1.5.0\" -Recurse -File | Select-Object -ExpandProperty FullName"
}
```


---

## Assistant

_Thinking:_

Only pom/module cached, no AAR (maybe build not run yet, or AAR elsewhere). Let's search for material3-1.5.0.aar in gradle cache or elsewhere.

**Tool: shell**

**Input:**
```json
{
  "command": "Get-ChildItem \"$env:USERPROFILE\\.gradle\\caches\" -Recurse -Filter \"*material3*1.5.0*.aar\" -ErrorAction SilentlyContinue | Select-Object -ExpandProperty FullName"
}
```

(no output)

---

## Assistant

_Thinking:_

No AAR cached, can't inspect. We need to use API known to be compatible with Material3 1.5.0. Let's check online docs quickly via websearch/webfetch to be sure about `menuAnchor` and `ExposedDropdownMenuDefaults` in Material3 1.5.0. But note offline environment? web tools available. Let's search.

**Tool: websearch**

**Input:**
```json
{
  "query": "Android Compose Material3 1.5.0 ExposedDropdownMenuBox menuAnchor MenuAnchorType Primary"
}
```

## [ExposedDropdownMenuBoxScope  |  API reference  |  Android Developers](https://developer.android.com/reference/kotlin/androidx/compose/material3/ExposedDropdownMenuBoxScope?authuser=108)

# ExposedDropdownMenuBoxScope

Added in 1.0.0

Common/AllAndroid/JVM

Select one or more optionsSelect a platform

- Common/All
- Android/JVM

Cmn

```
@ExperimentalMaterial3Apisealed class ExposedDropdownMenuBoxScope
```

## [menuAnchor | compose-multiplatform – Kotlin Programming Language](https://kotlinlang.org/api/compose-multiplatform/material3/androidx.compose.material3/-exposed-dropdown-menu-box-scope/menu-anchor.html)

menuAnchor | compose-multiplatform – Kotlin Programming Language

Anchor

abstract fun Modifier. menuAnchor(type: ExposedDropdownMenuAnchorType, enabled: Boolean = true): Modifier

Modifier which should be applied to an element inside the ExposedDropdownMenuBoxScope, typically a text field or an icon within the text field. It's responsible for requesting focus, and if enabled, expanding/collapsing the menu on click and applying semantics.

#### Parameters

type

the type of element that is anchoring the menu. See ExposedDropdownMenuAnchorType.

enabled

whether controlling the menu via this anchor is enabled. When `false`, the component will not expand or collapse the menu in response to user input, and menu semantics will be invisible to accessibility services. Note that this value only controls interactions with the menu. It does not affect the enabled state of other kinds of interactions, such as TextField's `enabled` parameter.

fun Modifier. menuAnchor(): Modifier

### Deprecated

Use overload that takes ExposedDropdownMenuAnchorType and enabled parameters

#### Replace with

```kotlin
menuAnchor(type, enabled)
```

## [ExposedDropdownMenuBox  |  API reference  |  Android Developers](https://developer.android.com/reference/kotlin/androidx/compose/material3/ExposedDropdownMenuBox.composable?authuser=31)

Material Design exposed dropdown menu

...

## Functions

### ExposedDropdownMenuBox

Cmn

```
@ExperimentalMaterial3Api@Composablefun ExposedDropdownMenuBox(    expanded: Boolean,    onExpandedChange: (Boolean) -> Unit,    modifier: Modifier = Modifier,    content: @ComposableExposedDropdownMenuBoxScope.() -> Unit): Unit
```

Material Design exposed dropdown menu

Menus display a list of choices on a temporary surface. They appear when users interact with a button, action, or other control.

Exposed dropdown menus, sometimes also called "spinners" or "combo boxes", display the currently selected item in a text field to which the menu is anchored. In some cases, it can accept and display user input (whether or not it’s listed as a menu choice), in which case it may be used to implement autocomplete.

The ExposedDropdownMenuBox is expected to contain a TextField(or OutlinedTextField) and ExposedDropdownMenu as content. The menuAnchor modifier should be passed to the text field.

An example of a read-only Exposed Dropdown Menu:

```
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.text.input.TextFieldLineLimits
import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.foundation.text.input.setTextAndPlaceCursorAtEnd
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExposedDropdownMenuAnchorType
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.MenuDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier

val options: List<String> = SampleData.take(5)
var expanded by remember { mutableStateOf(false) }
val textFieldState = rememberTextFieldState(options[0])
var checkedIndex: Int by remember { mutableStateOf(0) }

ExposedDropdownMenuBox(expanded = expanded, onExpandedChange = { expanded = it }) {
    TextField(
        // The `menuAnchor` modifier must be passed to the text field to handle
        // expanding/collapsing the menu on click. A read-only text field has
        // the anchor type `PrimaryNotEditable`.
        modifier = Modifier.menuAnchor(ExposedDropdownMenuAnchorType.PrimaryNotEditable),
        state = textFieldState,
        readOnly = true,
        lineLimits = TextFieldLineLimits.SingleLine,
        label = { Text("Label") },
        trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded) },
        colors = ExposedDropdownMenuDefaults.textFieldColors(),
    )
    ExposedDropdownMenu(
        expanded = expanded,
        onDismissRequest = { expanded = false },
        containerColor = MenuDefaults.groupStandardContainerColor,
        shape = MenuDefaults.standaloneGroupShape,
    ) {
        val optionCount = options.size
        options.forEachIndexed { index, option ->
            DropdownMenuItem(
                shapes = MenuDefaults.itemShape(index, optionCount),
                text = { Text(option, style = MaterialTheme.typography.bodyLarge) },
                selected = index == checkedIndex,
                onClick = {
                    textFieldState.setTextAndPlaceCursorAtEnd(option)
                    checkedIndex = index
                    expanded = false
                },
                selectedLeadingIcon = {
                    Icon(
                        Icons.Filled.Check,
                        modifier = Modifier.size(MenuDefaults.LeadingIconSize),
                        contentDescription = null,
                    )
                },
                contentPadding = ExposedDropdownMenuDefaults.ItemContentPadding,
            )
        }
    }
}
```

An example of an editable Exposed Dropdown Menu:

```
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.text.input.TextFieldLineLimits
import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.foundation.text.input.setTextAndPlaceCursorAtEnd
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExposedDropdownMenuAnchorType
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.MenuDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

val options: List<String> = SampleData
val textFieldState = rememberTextFieldState()

// The text that the user inputs into the text field can be used to filter the options.
// This sample uses string subsequence matching.
val filteredOptions = options.filteredBy(textFieldState.text)

val (allowExpanded, setExpanded) = remember { mutableStateOf(false) }
val expanded = allowExpanded && filteredOptions.isNotEmpty()

ExposedDropdownMenuBox(expanded = expanded, onExpandedChange = setExpanded) {
    TextField(
        // The `menuAnchor` modifier must be passed to the text field to handle
        // expanding/collapsing the menu on click. An editable text field has
        // the anchor type `PrimaryEditable`.
        modifier =
            Modifier.width(280.dp).menuAnchor(ExposedDropdownMenuAnchorType.PrimaryEditable),
        state = textFieldState,
        lineLimits = TextFieldLineLimits.SingleLine,
        label = { Text("Label") },
        trailingIcon = {
            ExposedDropdownMenuDefaults.TrailingIcon(
                expanded = expanded,
                // If the text field is editable, it is recommended to make the
                // trailing icon a `menuAnchor` of type `SecondaryEditable`. This
                // provides a better experience for certain accessibility services
                // to choose a menu option without typing.
                modifier = Modifier.menuAnchor(ExposedDropdownMenuAnchorType.SecondaryEditable),
            )
        },
        colors = ExposedDropdownMenuDefaults.textFieldColors(),
    )
    ExposedDropdownMenu(
        modifier = Modifier.heightIn(max = 280.dp),
        expanded = expanded,
        onDismissRequest = { setExpanded(false) },
    ) {
        filteredOptions.forEach { option ->
            DropdownMenuItem(
                text = { Text(option, style = MaterialTheme.typography.bodyLarge) },
                onClick = {
                    textFieldState.setTextAndPlaceCursorAtEnd(option.text)
                    setExpanded(false)
                },
                contentPadding = ExposedDropdownMenuDefaults.ItemContentPadding,
            )
        }
    }
}
```

## [https://composables.com/jetpack-compose/androidx.compose.material3/material3/classes/ExposedDropdownMenuAnchorType/api.md](https://composables.com/jetpack-compose/androidx.compose.material3/material3/classes/ExposedDropdownMenuAnchorType/api.md)

---
title: "ExposedDropdownMenuAnchorType"
description: "The type of element that can serve as a dropdown menu anchor."
type: "class"
lastmod: "2026-06-04T09:07:43.990958Z"
---
## API Reference

> Source set: Common

```kotlin
value class ExposedDropdownMenuAnchorType private constructor(private val name: String)
```

The type of element that can serve as a dropdown menu anchor.

## Companion Object

#### Properties

> Source set: Common

```kotlin
val PrimaryNotEditable = ExposedDropdownMenuAnchorType("PrimaryNotEditable")
```

A non-editable primary anchor of the dropdown menu, such as a read-only text field.

An anchor of this type will open the menu with focus.

> Source set: Common

```kotlin
val PrimaryEditable = ExposedDropdownMenuAnchorType("PrimaryEditable")
```

An editable primary anchor of the dropdown menu, such as a text field that allows user
input.

An anchor of this type will open the menu without focus in order to preserve focus on the
soft keyboard (IME).

> Source set: Common

```kotlin
val SecondaryEditable = ExposedDropdownMenuAnchorType("SecondaryEditable")
```

A secondary anchor of the dropdown menu that lives alongside an editable primary anchor,
such as an icon within an editable text field.

If accessibility services are enabled, an anchor of this type will open the menu with
focus. Otherwise, the menu is opened without focus in order to preserve focus on the soft
keyboard (IME).

## [ExposedDropdownMenuBox examples in Material 3 Compose - Composables](https://composables.com/jetpack-compose/androidx.compose.material3/material3/composables/ExposedDropdownMenuBox/examples)
Published: 2026-12-16T00:00:00.000Z

ExposedDropdownMenuBox examples in Material 3 Compose - Composables

...

### ExposedDropdownMenuSample

```kotlin
@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Preview
@Sampled
@Composable
fun ExposedDropdownMenuSample() {
    val options: List<String> = SampleData.take(5)
    var expanded by remember { mutableStateOf(false) }
    val textFieldState = rememberTextFieldState(options[0])
    var checkedIndex by rememberSaveable { mutableIntStateOf(0) }

    ExposedDropdownMenuBox(expanded = expanded, onExpandedChange = { expanded = it }) {
        TextField(
            // The `menuAnchor` modifier must be passed to the text field to handle
            // expanding/collapsing the menu on click. A read-only text field has
            // the anchor type `PrimaryNotEditable`.
            modifier = Modifier.menuAnchor(ExposedDropdownMenuAnchorType.PrimaryNotEditable),
            state = textFieldState,
            readOnly = true,
            lineLimits = TextFieldLineLimits.SingleLine,
            label = { Text("Label") },
            trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded) },
            colors = ExposedDropdownMenuDefaults.textFieldColors(),
        )
        ExposedDropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false },
            containerColor = MenuDefaults.groupStandardContainerColor,
            shape = MenuDefaults.standaloneGroupShape,
        ) {
            val optionCount = options.size
            options.forEachIndexed { index, option ->
                SelectableDropdownMenuItem(
                    shapes = MenuDefaults.itemShape(index, optionCount),
                    text = { Text(option, style = MaterialTheme.typography.bodyLarge) },
                    selected = index == checkedIndex,
                    onClick = {
                        textFieldState.setTextAndPlaceCursorAtEnd(option)
                        checkedIndex = index
                        expanded = false
                    },
                    selectedLeadingIcon = {
                        Icon(
                            Icons.Filled.Check,
                            modifier = Modifier.size(MenuDefaults.LeadingIconSize),
                            contentDescription = null,
                        )
                    },
                    contentPadding = ExposedDropdownMenuDefaults.ItemContentPadding,
                )
            }
        }
    }
}
```

## [MenuAnchorType | compose-multiplatform – Kotlin Programming Language](https://kotlinlang.org/api/compose-multiplatform/material3/androidx.compose.material3/-menu-anchor-type/)

MenuAnchorType | compose-multiplatform – Kotlin Programming Language

Type

typealias MenuAnchorType = ExposedDropdownMenuAnchorType

### Deprecated

Renamed to ExposedDropdownMenuAnchorType

#### Replace with

```kotlin
ExposedDropdownMenuAnchorType
```

## [doc/components/ExposedDropdownMenus.md](https://github.com/cvs-health/android-compose-accessibility-techniques/blob/main/doc/components/ExposedDropdownMenus.md)

- Repository: cvs-health/android-compose-accessibility-techniques

...

The Material Design Exposed Dropdown Menu pattern works well with assistive technologies -- creating dropdown menu controls that announce their name, role, and value in accordance with the WCAG Success Criterion 4.1.2 Name, Role, Value, correctly express their relationships according to WCAG Success Criterion 1.3.1 Info and Relationships, and can be ... This pattern can be made very accessible in its read-only form, but it is less accessible when used to suggest values for an editable text entry field (i.e., an "auto-complete" control); such controls are harder to use with assistive technologies and may not fully conform to WCAG Success Criterion 1.3.2 Meaningful Sequence or Success Criterion 2.4.3 Focus Order.

...

## The read-only Compose Exposed Dropdown Menu pattern

The read-only Exposed Dropdown Menu pattern can be made fully accessibility.

Notes:

* Material 3 requires applying `Modifier.menuAnchor(ExposedDropdownMenuAnchorType.PrimaryNotEditable)` to the `TextField` in order to link the `TextView` with the menu with the proper semantics.
* Set `readOnly = true` and `onValueChange = {}` on the `TextField` to prevent it from accepting user keyboard text (only data from the dropdown selection list is allowed).
* Keyboard handling and focus management menu be applied at several points.

For example:

```kotlin
val options = listOf("Yes", "No", "Maybe")
var isExpanded by remember { mutableStateOf(false) }
var selectedValue by remember { mutableStateOf(options[0]) }
val focusRequester = remember { FocusRequester() }

// Key techniques for accessible read-only exposed dropdown menus:
// 1. Wrap the entire dropdown menu ensemble in an ExposedDropdownMenuBox.
// 2. Expand the dropdown list when the Enter key is pressed on the TextField.
// 3. Use Modifier.menuAnchor(ExposedDropdownMenuAnchorType.PrimaryNotEditable) to link the 
//    TextField to the ExposedDropdownMenuBox with correct semantics.
// 4. Use readOnly = true and onValueChange = {} to prevent editing.
// 5. Label the TextField.
// 6. Set trailingIcon to visually indicate the collapsed/expanded state.
// 7. Wrap the list of menu items in an ExposedDropdownMenu.
// 8: Close the dropdown list when Esc key is pressed. 
// 9. Hold each menu item in a DropdownMenuItem.
// 10. Set keyboard focus onto a newly-expanded dropdown menu pop-up.
ExposedDropdownMenuBox(
    expanded = isExpanded,
    onExpandedChange = { isExpanded = !isExpanded },
) {
    TextField(
        modifier = Modifier
            .onPreviewKeyEvent { keyEvent ->
                if (keyEvent.nativeKeyEvent.keyCode == KEYCODE_ENTER) {
                    if (keyEvent.nativeKeyEvent.action == ACTION_UP) {
                        isExpanded = true
                    }
                    true
                } else {
                    false
                }
            }
            .menuAnchor(ExposedDropdownMenuAnchorType.PrimaryNotEditable)
            .fillMaxWidth(),
        readOnly = true,
        value = selectedValue,
        onValueChange = {},
        label = { 
            Text("Are you sure?") 
        },
        trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = isExpanded) },
        colors = ExposedDropdownMenuDefaults.textFieldColors(),
    )
    ExposedDropdownMenu(
        expanded = isExpanded,
        onDismissRequest = { isExpanded = false },
        modifier = Modifier
            .focusRequester(focusRequester)
            .onPreviewKeyEvent { keyEvent ->
                if (keyEvent.nativeKeyEvent.keyCode == KEYCODE_ESCAPE) {
                    if (keyEvent.nativeKeyEvent.action == ACTION_UP) {
                        isExpanded = false
                    }
                    true
                } else {
                    false
                }
            }
    ) {
        options.forEach { option ->
            DropdownMenuItem(
                text = { Text(option) },
                onClick = {
                    selectedValue = option
                    isExpanded = false
                },
                contentPadding = ExposedDropdownMenuDefaults.ItemContentPadding,
            )
        }
    }
}
LaunchedEffect(isExpanded) {
    if (isExpanded) {
        delay(500)
        focusRequester.requestFocus()
    }
}
```

...

## The editable Compose Exposed Dropdown Menu pattern

The editable Exposed Dropdown Menu pattern can be made largely accessibility; although it may pose challenges for assistive technology users.

Notes:

* Material 3 requires applying `Modifier.menuAnchor(ExposedDropdownMenuAnchorType.PrimaryEditable)` to the `TextField` and `Modifier.menuAnchor(ExposedDropdownMenuAnchorType.SecondaryEditable)` to its `trailingIcon` in order to link the `TextView` with the menu with the proper semantics.
* Set `readOnly = false` and supply an `onValueChange` that sets the appropriate value state on the `TextField` to allow it to accept user keyboard input.
* Keyboard handling and focus management must be applied even more extensively than for the read-only case. See TextField Controls for details of the `Modifier.nextOnTabAndEnterHandler()` extension function used in the example below.

## [ExposedDropdownMenuBoxScope | compose-multiplatform – Kotlin Programming Language](https://kotlinlang.org/api/compose-multiplatform/material3/androidx.compose.material3/-exposed-dropdown-menu-box-scope/)

fun Modifier. menuAnchor(): Modifier

abstract fun Modifier. menuAnchor(type: ExposedDropdownMenuAnchorType, enabled: Boolean = true): Modifier

Modifier which should be applied to an element inside the ExposedDropdownMenuBoxScope, typically a text field or an icon within the text field. It's responsible for requesting focus, and if enabled, expanding/collapsing the menu on click and applying semantics.

---

## Assistant

_Thinking:_

The current API (2026) uses `ExposedDropdownMenuAnchorType.PrimaryNotEditable` and `ExposedDropdownMenuDefaults.outlinedTextFieldColors()` may be deprecated in favor of `OutlinedTextFieldDefaults.colors()`. Let's check what exists in Material3 1.5.0 specifically. Since BOM 2026.02.01 → material3 1.5.0 (released ~Feb 2026). Let's check docs for 1.5.0 API of `ExposedDropdownMenuDefaults` and `DropdownMenuItem` (does it require `selected` param now?). Search.

**Tool: websearch**

**Input:**
```json
{
  "query": "androidx.compose.material3 1.5.0 ExposedDropdownMenuDefaults outlinedTextFieldColors deprecated DropdownMenuItem selected"
}
```

## [ExposedDropdownMenuDefaults  |  API reference  |  Android Developers](https://developer.android.com/reference/kotlin/androidx/compose/material3/ExposedDropdownMenuDefaults?authuser=00)

Contains default values used by Exposed Dropdown Menu.

...

### outlinedTextFieldColors

Cmn

```
@Composablefun outlinedTextFieldColors(    focusedTextColor: Color = OutlinedAutocompleteTokens.FieldFocusInputTextColor.value,    unfocusedTextColor: Color = OutlinedAutocompleteTokens.FieldInputTextColor.value,    disabledTextColor: Color = OutlinedAutocompleteTokens.FieldDisabledInputTextColor.value.copy(
                alpha = OutlinedAutocompleteTokens.FieldDisabledInputTextOpacity
            ),    errorTextColor: Color = OutlinedAutocompleteTokens.FieldErrorInputTextColor.value,    focusedContainerColor: Color = Color.Transparent,    unfocusedContainerColor: Color = Color.Transparent,    disabledContainerColor: Color = Color.Transparent,    errorContainerColor: Color = Color.Transparent,    cursorColor: Color = OutlinedAutocompleteTokens.TextFieldCaretColor.value,    errorCursorColor: Color = OutlinedAutocompleteTokens.TextFieldErrorFocusCaretColor.value,    selectionColors: TextSelectionColors = LocalTextSelectionColors.current,    focusedBorderColor: Color = OutlinedAutocompleteTokens.TextFieldFocusOutlineColor.value,    unfocusedBorderColor: Color = OutlinedAutocompleteTokens.TextFieldOutlineColor.value,    disabledBorderColor: Color = OutlinedAutocompleteTokens.TextFieldDisabledOutlineColor.value.copy(
                alpha = OutlinedAutocompleteTokens.TextFieldDisabledOutlineOpacity
            ),    errorBorderColor: Color = OutlinedAutocompleteTokens.TextFieldErrorOutlineColor.value,    focusedLeadingIconColor: Color = OutlinedAutocompleteTokens.TextFieldFocusLeadingIconColor.value,    unfocusedLeadingIconColor: Color = OutlinedAutocompleteTokens.TextFieldLeadingIconColor.value,    disabledLeadingIconColor: Color = OutlinedAutocompleteTokens.TextFieldDisabledLeadingIconColor.value.copy(
                alpha = OutlinedAutocompleteTokens.TextFieldDisabledLeadingIconOpacity
            ),    errorLeadingIconColor: Color = OutlinedAutocompleteTokens.TextFieldErrorLeadingIconColor.value,    focusedTrailingIconColor: Color = OutlinedAutocompleteTokens.TextFieldFocusTrailingIconColor.value,    unfocusedTrailingIconColor: Color = OutlinedAutocompleteTokens.TextFieldTrailingIconColor.value,    disabledTrailingIconColor: Color = OutlinedAutocompleteTokens.TextFieldDisabledTrailingIconColor.value.copy(
                alpha = OutlinedAutocompleteTokens.TextFieldDisabledTrailingIconOpacity
            ),    errorTrailingIconColor: Color = OutlinedAutocompleteTokens.TextFieldErrorTrailingIconColor.value,    focusedLabelColor: Color = OutlinedAutocompleteTokens.FieldFocusLabelTextColor.value,    unfocusedLabelColor: Color = OutlinedAutocompleteTokens.FieldLabelTextColor.value,    disabledLabelColor: Color = OutlinedAutocompleteTokens.FieldDisabledLabelTextColor.value.copy(
                alpha = OutlinedAutocompleteTokens.FieldDisabledLabelTextOpacity
            ),    errorLabelColor: Color = OutlinedAutocompleteTokens.FieldErrorLabelTextColor.value,    focusedPlaceholderColor: Color = OutlinedAutocompleteTokens.FieldSupportingTextColor.value,    unfocusedPlaceholderColor: Color = OutlinedAutocompleteTokens.FieldSupportingTextColor.value,    disabledPlaceholderColor: Color = OutlinedAutocompleteTokens.FieldDisabledSupportingTextColor.value.copy(
                alpha = OutlinedAutocompleteTokens.FieldDisabledSupportingTextOpacity
            ),    errorPlaceholderColor: Color = OutlinedAutocompleteTokens.FieldSupportingTextColor.value,    focusedPrefixColor: Color = OutlinedAutocompleteTokens.FieldSupportingTextColor.value,    unfocusedPrefixColor: Color = OutlinedAutocompleteTokens.FieldSupportingTextColor.value,    disabledPrefixColor: Color = OutlinedAutocompleteTokens.FieldDisabledSupportingTextColor.value.copy(
                alpha = OutlinedAutocompleteTokens.FieldDisabledSupportingTextOpacity
            ),    errorPrefixColor: Color = OutlinedAutocompleteTokens.FieldSupportingTextColor.value,    focusedSuffixColor: Color = OutlinedAutocompleteTokens.FieldSupportingTextColor.value,    unfocusedSuffixColor: Color = OutlinedAutocompleteTokens.FieldSupportingTextColor.value,    disabledSuffixColor: Color = OutlinedAutocompleteTokens.FieldDisabledSupportingTextColor.value.copy(
                alpha = OutlinedAutocompleteTokens.FieldDisabledSupportingTextOpacity
            ),    errorSuffixColor: Color = OutlinedAutocompleteTokens.FieldSupportingTextColor.value): TextFieldColors
```

Creates a TextFieldColors that represents the default input text, container, and content colors (including label, placeholder, icons, etc.) used in an OutlinedTextField within an ExposedDropdownMenuBox.

the color used for the input text of this text field when focused

the color used for the input text of this text field when not focused

the color used for the input text of this text field when disabled

the color used for the input text of this text field when in error state

...

the cursor color for this text field

the cursor color for this text field when in error state

the colors used when the input text of this text field is selected

## [MenuItemColors  |  API reference  |  Android Developers](https://developer.android.com/reference/kotlin/androidx/compose/material3/MenuItemColors)
Published: 2026-12-08T00:00:00.000Z

Artifact: androidx.compose.material3:material3

...

| `Color` | `selectedContainerColor` This property is deprecated. Use SelectableMenuItemColors instead.

...

| `Color` | `selectedLeadingIconColor` This property is deprecated. Use SelectableMenuItemColors instead. | Cmn |
| `Color` | `selectedTextColor` This property is deprecated. Use SelectableMenuItemColors instead. | Cmn |

...

### MenuItemColors

Cmn 

Added in 1.5.0

```
MenuItemColors(    textColor: Color,    leadingIconColor: Color,    trailingIconColor: Color,    disabledTextColor: Color,    disabledLeadingIconColor: Color,    disabledTrailingIconColor: Color,    containerColor: Color,    disabledContainerColor: Color)
```

### MenuItemColors

Cmn 

Added in 1.5.0 Deprecated in 1.5.0

MenuItemColors

( textColor: Color = Color.Unspecified, leadingIconColor: Color = Color.Unspecified, trailingIconColor: Color = Color.Unspecified, disabledTextColor: Color = Color.Unspecified, disabledLeadingIconColor: Color = Color.Unspecified, disabledTrailingIconColor: Color = Color.Unspecified, selectedTextColor: Color = Color.Unspecified, selectedContainerColor: Color = Color.Unspecified, selectedLeadingIconColor: Color = Color.Unspecified, selectedTrailingIconColor: Color = Color.Unspecified )

This function is deprecated. MenuItemColors no longer supports selected colors. Use SelectableMenuItemColors instead.

### MenuItemColors

Cmn 

Added in 1.5.0 Deprecated in 1.5.0

MenuItemColors

( textColor: Color, leadingIconColor: Color, trailingIconColor: Color, disabledTextColor: Color, disabledLeadingIconColor: Color, disabledTrailingIconColor: Color, containerColor: Color, disabledContainerColor: Color, selectedTextColor: Color, selectedContainerColor: Color, selectedLeadingIconColor: Color, selectedTrailingIconColor: Color )

This function is deprecated. MenuItemColors no longer supports selected colors. Use SelectableMenuItemColors instead.

...

### selectedContainerColor

Cmn 

```
val selectedContainerColor: Color
```

This property is deprecated. Use SelectableMenuItemColors instead.

The container color of this menu item when enabled and selected.

### selectedLeadingIconColor

```
val selectedLeadingIconColor: Color
```

This property is deprecated. Use SelectableMenuItemColors instead.

The leading icon color of this menu item when enabled and selected.

### selectedTextColor

```
val selectedTextColor: Color
```

This property is deprecated. Use SelectableMenuItemColors instead.

The text color of this menu item when enabled and selected.

### selectedTrailingContentColor

Cmn 

```
val selectedTrailingContentColor: Color
```

This property is deprecated. Use SelectableMenuItemColors instead.

The trailing content color of this menu item when enabled and selected.

### selectedTrailingIconColor

Cmn 

```
val selectedTrailingIconColor: Color
```

This property is deprecated. Use SelectableMenuItemColors instead.

The trailing icon color of this menu item when enabled and selected.

## [ExposedDropdownMenuDefaults | compose-multiplatform – Kotlin Programming Language](https://kotlinlang.org/api/compose-multiplatform/material3/androidx.compose.material3/-exposed-dropdown-menu-defaults/)

@ Composable

fun outlinedTextFieldColors(focusedTextColor: Color = OutlinedAutocompleteTokens.FieldFocusInputTextColor.value, unfocusedTextColor: Color = OutlinedAutocompleteTokens.FieldInputTextColor.value, disabledTextColor: Color =

## [DropdownMenuItem | API reference | Android Developers](https://developer.android.google.cn/reference/kotlin/androidx/compose/material3/DropdownMenuItem.composable)
Published: 2026-12-08T00:00:00.000Z

### DropdownMenuItem

Cmn 

Artifact: androidx.compose.material3:material3

Added in 1.5.0

```
@Composablefun DropdownMenuItem(    onClick: () -> Unit,    text: @Composable () -> Unit,    shape: Shape,    modifier: Modifier = Modifier,    leadingIcon: (@Composable () -> Unit)? = null,    trailingContent: (@Composable () -> Unit)? = null,    supportingText: (@Composable () -> Unit)? = null,    enabled: Boolean = true,    colors: MenuItemColors = MenuDefaults.itemColors(),    horizontalArrangement: Arrangement.Horizontal = MenuDefaults.DropdownMenuItemHorizontalArrangement,    contentPadding: PaddingValues = MenuDefaults.DropdownMenuSelectableItemContentPadding,    interactionSource: MutableInteractionSource? = null): Unit
```

## [ExposedDropdownMenuDefaults](https://developer.android.google.cn/reference/kotlin/androidx/compose/material3/ExposedDropdownMenuDefaults)

### outlinedTextFieldColors

Cmn Added in 1.4.0

```
@Composable
fun outlinedTextFieldColors(
    focusedTextColor: Color = OutlinedAutocompleteTokens.FieldFocusInputTextColor.value,
    unfocusedTextColor: Color = OutlinedAutocompleteTokens.FieldInputTextColor.value,
    disabledTextColor: Color = OutlinedAutocompleteTokens.FieldDisabledInputTextColor.value.copy(
                alpha = OutlinedAutocompleteTokens.FieldDisabledInputTextOpacity
            ),
    errorTextColor: Color = OutlinedAutocompleteTokens.FieldErrorInputTextColor.value,
    focusedContainerColor: Color = Color.Transparent,
    unfocusedContainerColor: Color = Color.Transparent,
    disabledContainerColor: Color = Color.Transparent,
    errorContainerColor: Color = Color.Transparent,
    cursorColor: Color = OutlinedAutocompleteTokens.TextFieldCaretColor.value,
    errorCursorColor: Color = OutlinedAutocompleteTokens.TextFieldErrorFocusCaretColor.value,
    selectionColors: TextSelectionColors = LocalTextSelectionColors.current,
    focusedBorderColor: Color = OutlinedAutocompleteTokens.TextFieldFocusOutlineColor.value,
    unfocusedBorderColor: Color = OutlinedAutocompleteTokens.TextFieldOutlineColor.value,
    disabledBorderColor: Color = OutlinedAutocompleteTokens.TextFieldDisabledOutlineColor.value.copy(
                alpha = OutlinedAutocompleteTokens.TextFieldDisabledOutlineOpacity
            ),
    errorBorderColor: Color = OutlinedAutocompleteTokens.TextFieldErrorOutlineColor.value,
    focusedLeadingIconColor: Color = OutlinedAutocompleteTokens.TextFieldFocusLeadingIconColor.value,
    unfocusedLeadingIconColor: Color = OutlinedAutocompleteTokens.TextFieldLeadingIconColor.value,
    disabledLeadingIconColor: Color = OutlinedAutocompleteTokens.TextFieldDisabledLeadingIconColor.value.copy(
                alpha = OutlinedAutocompleteTokens.TextFieldDisabledLeadingIconOpacity
            ),
    errorLeadingIconColor: Color = OutlinedAutocompleteTokens.TextFieldErrorLeadingIconColor.value,
    focusedTrailingIconColor: Color = OutlinedAutocompleteTokens.TextFieldFocusTrailingIconColor.value,
    unfocusedTrailingIconColor: Color = OutlinedAutocompleteTokens.TextFieldTrailingIconColor.value,
    disabledTrailingIconColor: Color = OutlinedAutocompleteTokens.TextFieldDisabledTrailingIconColor.value.copy(
                alpha = OutlinedAutocompleteTokens.TextFieldDisabledTrailingIconOpacity
            ),
    errorTrailingIconColor: Color = OutlinedAutocompleteTokens.TextFieldErrorTrailingIconColor.value,
    focusedLabelColor: Color = OutlinedAutocompleteTokens.FieldFocusLabelTextColor.value,
    unfocusedLabelColor: Color = OutlinedAutocompleteTokens.FieldLabelTextColor.value,
    disabledLabelColor: Color = OutlinedAutocompleteTokens.FieldDisabledLabelTextColor.value.copy(
                alpha = OutlinedAutocompleteTokens.FieldDisabledLabelTextOpacity
            ),
    errorLabelColor: Color = OutlinedAutocompleteTokens.FieldErrorLabelTextColor.value,
    focusedPlaceholderColor: Color = OutlinedAutocompleteTokens.FieldSupportingTextColor.value,
    unfocusedPlaceholderColor: Color = OutlinedAutocompleteTokens.FieldSupportingTextColor.value,
    disabledPlaceholderColor: Color = OutlinedAutocompleteTokens.FieldDisabledSupportingTextColor.value.copy(
                alpha = OutlinedAutocompleteTokens.FieldDisabledSupportingTextOpacity
            ),
    errorPlaceholderColor: Color = OutlinedAutocompleteTokens.FieldSupportingTextColor.value,
    focusedPrefixColor: Color = OutlinedAutocompleteTokens.FieldSupportingTextColor.value,
    unfocusedPrefixColor: Color = OutlinedAutocompleteTokens.FieldSupportingTextColor.value,
    disabledPrefixColor: Color = OutlinedAutocompleteTokens.FieldDisabledSupportingTextColor.value.copy(
                alpha = OutlinedAutocompleteTokens.FieldDisabledSupportingTextOpacity
            ),
    errorPrefixColor: Color = OutlinedAutocompleteTokens.FieldSupportingTextColor.value,
    focusedSuffixColor: Color = OutlinedAutocompleteTokens.FieldSupportingTextColor.value,
    unfocusedSuffixColor: Color = OutlinedAutocompleteTokens.FieldSupportingTextColor.value,
    disabledSuffixColor: Color = OutlinedAutocompleteTokens.FieldDisabledSupportingTextColor.value.copy(
                alpha = OutlinedAutocompleteTokens.FieldDisabledSupportingTextOpacity
            ),
    errorSuffixColor: Color = OutlinedAutocompleteTokens.FieldSupportingTextColor.value
): TextFieldColors

```

Creates a `https://developer.android.com/reference/kotlin/androidx/compose/material3/TextFieldColors` that represents the default input text, container, and content colors (including label, placeholder, icons, etc.) used in an `https://developer.android.com/reference/kotlin/androidx/compose/material3/OutlinedTextField.composable#OutlinedTextField(androidx.compose.foundation.text.input.TextFieldState,androidx.compose.ui.Modifier,kotlin.Boolean,kotlin.Boolean,androidx.compose.ui.text.TextStyle,androidx.compose.material3.TextFieldLabelPosition,kotlin.Function1,kotlin.Function0,kotlin.Function0,kotlin.Function0,kotlin.Function0,kotlin.Function0,kotlin.Function0,kotlin.Boolean,androidx.compose.foundation.text.input.InputTransformation,androidx.compose.foundation.text.input.OutputTransformation,androidx.compose.foundation.text.KeyboardOptions,androidx.compose.foundation.text.input.KeyboardActionHandler,androidx.compose.foundation.text.input.TextFieldLineLimits,kotlin.Function2,androidx.compose.foundation.ScrollState,androidx.compose.ui.graphics.Shape,androidx.compose.material3.TextFieldColors,androidx.compose.foundation.layout.PaddingValues,androidx.compose.foundation.interaction.MutableInteractionSource)` within an `https://developer.android.com/reference/kotlin/androidx/compose/material3/ExposedDropdownMenuBox.composable#ExposedDropdownMenuBox(kotlin.Boolean,kotlin.Function1,androidx.compose.ui.Modifier,kotlin.Function1)`.

| Parameters |
|---|---|
| `focusedTextColor: https://developer.android.com/reference/kotlin/androidx/compose/ui/graphics/Color = OutlinedAutocompleteTokens.FieldFocusInputTextColor.value` | the color used for the input text of this text field when focused |
| `unfocusedTextColor: https://developer.android.com/reference/kotlin/androidx/compose/ui/graphics/Color = OutlinedAutocompleteTokens.FieldInputTextColor.value` | the color used for the input text of this text field when not focused |
| `disabledTextColor: https://developer.android.com/reference/kotlin/androidx/compose/ui/graphics/Color = OutlinedAutocompleteTokens.FieldDisabledInputTextColor.value.copy( alpha = OutlinedAutocompleteTokens.FieldDisabledInputTextOpacity )` | the color used for the input text of this text field when disabled |
| `errorTextColor: https://developer.android.com/reference/kotlin/androidx/compose/ui/graphics/Color = OutlinedAutocompleteTokens.FieldErrorInputTextColor.value` | the color used for the input text of this text field when in error state |
| `focusedContainerColor: https://developer.android.com/reference/kotlin/androidx/compose/ui/graphics/Color = Color.Transparent` | the container color for this text field when focused |
| `unfocusedContainerColor: https://developer.android.com/reference/kotlin/androidx/compose/ui/graphics/Color = Color.Transparent` | the container color for this text field when not focused |
| `disabledContainerColor: https://developer.android.com/reference/kotlin/androidx/compose/ui/graphics/Color = Color.Transparent` | the container color for this text field when disabled |
| `errorContainerColor: https://developer.android.com/reference/kotlin/androidx/compose/ui/graphics/Color = Color.Transparent` | the container color for this text field when in error state |
| `cursorColor: https://developer.android.com/reference/kotlin/androidx/compose/ui/graphics/Color = OutlinedAutocompleteTokens.TextFieldCaretColor.value` | the cursor color for this text field |
| `errorCursorColor: https://developer.android.com/reference/kotlin/androidx/compose/ui/graphics/Color = OutlinedAutocompleteTokens.TextFieldErrorFocusCaretColor.value` | the cursor color for this text field when in error state |
| `selectionColors: https://developer.android.com/reference/kotlin/androidx/compose/foundation/text/selection/TextSelectionColors = LocalTextSelectionColors.current` | the colors used when the input text of this text field is selected |
| `focusedBorderColor: https://developer.android.com/reference/kotlin/androidx/compose/ui/graphics/Color = OutlinedAutocompleteTokens.TextFieldFocusOutlineColor.value` | the border color for this text field when focused |
| `unfocusedBorderColor: https://developer.android.com/reference/kotlin/androidx/compose/ui/graphics/Color = OutlinedAutocompleteTokens.TextFieldOutlineColor.value` | the border color for this text field when not focused |
|

...

| `errorSuffixColor: https://developer.android.com/reference/kotlin/androidx/compose/ui/graphics/Color =

## [Compose Material 3 | Jetpack | Android Developers](https://developer.android.google.cn/jetpack/androidx/releases/compose-material3)

### Version 1.5.0

Nov 18 2026

`androidx.compose.material3:material3-*:1.5.0` is released. Version 1.5.0 contains these commits.

...

- Expressive Menus & Submenus: 

- `SelectableDropdownMenuItem` and `CheckableDropdownMenuItem`: Expressive menu items supporting radio and checkbox selection semantics, supporting text, and vibrant colors (I160ca, I89e4b).

...

- Renamed `trailingIcon` parameter to `trailingContent` in the shape, checked, and selected `DropdownMenuItem` overloads while maintaining binary compatibility. (I2ecbd)

...

May 19, 2026

...

- Deprecate the `DropdownMenuItem` APIs with checked and selected params that have `supportingText` as a trailing lambda. Moved `supportingText` to be a parameter right after `trailingIcon`. (Icaf79, b/503047115)

## [ExposedDropdownMenuDefaults API Reference in Material 3 Compose](https://composables.com/jetpack-compose/androidx.compose.material3/material3/objects/ExposedDropdownMenuDefaults/api)

### outlinedTextFieldColors

...

@Composable
    public fun outlinedTextFieldColors(
        focusedTextColor: Color = OutlinedAutocompleteTokens.FieldFocusInputTextColor.value,

...

),

...

used in an OutlinedTextField within an ExposedDropdownMenuBox.

## [compose/material3/material3/src/commonMain/kotlin/androidx/compose/material3/Menu.kt - platform/frameworks/support - Git at Google](https://android.googlesource.com/platform/frameworks/support/+/54b89d351d6f13c7426bba49f8597ecbfd458d60/compose/material3/material3/src/commonMain/kotlin/androidx/compose/material3/Menu.kt)

| * @sample androidx.compose.material3.samples.ExposedDropdownMenuSample |

...

| @Deprecated("Maintained for binary compatibility.", level = DeprecationLevel. HIDDEN) |
| @ExperimentalMaterial3ExpressiveApi |
| @Composable |
| fun DropdownMenuItem( |
| selected: Boolean, |
| onClick: () -> Unit, |
| text: @Composable () -> Unit, |
| shapes: MenuItemShapes, |
| modifier: Modifier = Modifier, |
| leadingIcon: @Composable (() -> Unit)? = null, |
| checkedLeadingIcon: @Composable (() -> Unit)? = null, |
| trailingIcon: @Composable (() -> Unit)? = null, |
| enabled: Boolean = true, |
| colors: MenuItemColors = MenuDefaults. selectableItemColors(), |
| contentPadding: PaddingValues = MenuDefaults. DropdownMenuSelectableItemContentPadding, |
| interactionSource: MutableInteractionSource? = null, |
| ) = |
| DropdownMenuItem( |
| selected = selected, |

...

| text = text, |

...

| modifier = modifier, |

...

| leadingIcon = leadingIcon, |

---

## Assistant

_Thinking:_

Important! In Material3 1.5.0, `DropdownMenuItem(onClick, text, ...)` — note `shape: Shape` has no default in that signature shown! Let's check the actual 1.5.0 `DropdownMenuItem` overloads to ensure we call a valid one. Search for "DropdownMenuItem" overloads in 1.5.0.

**Tool: webfetch**

**Input:**
```json
{
  "url": "https://developer.android.com/reference/kotlin/androidx/compose/material3/DropdownMenuItem"
}
```

StatusCode: non 2xx status code (404 GET https://developer.android.com/reference/kotlin/androidx/compose/material3/DropdownMenuItem)

---

## Assistant

**Tool: webfetch**

**Input:**
```json
{
  "url": "https://developer.android.google.cn/reference/kotlin/androidx/compose/material3/DropdownMenuItem.composable"
}
```

> Documentation index: https://developer.android.com/reference/llms.txt

# DropdownMenuItem

Common/AllAndroid/JVM

## Functions summary

|---|---|---|
| `Unit` | `@Composable DropdownMenuItem( text: @Composable () -> Unit, onClick: () -> Unit, modifier: Modifier, leadingIcon: (@Composable () -> Unit)?, trailingIcon: (@Composable () -> Unit)?, enabled: Boolean, colors: MenuItemColors, contentPadding: PaddingValues, interactionSource: MutableInteractionSource? )` [Material Design dropdown menu](https://m3.material.io/components/menus/overview) | Cmn android |
| `Unit` | `@Composable DropdownMenuItem( onClick: () -> Unit, text: @Composable () -> Unit, shape: Shape, modifier: Modifier, leadingIcon: (@Composable () -> Unit)?, trailingContent: (@Composable () -> Unit)?, supportingText: (@Composable () -> Unit)?, enabled: Boolean, colors: MenuItemColors, horizontalArrangement: Arrangement.Horizontal, contentPadding: PaddingValues, interactionSource: MutableInteractionSource? )` [Material Design dropdown menu](https://m3.material.io/components/menus/overview) | Cmn |

## Functions

### DropdownMenuItem

Cmn android Artifact: [androidx.compose.material3:material3](https://developer.android.com/jetpack/androidx/releases/compose-material3.md.txt) [View Source](https://cs.android.com/search?q=file:androidx/compose/material3/+function:DropdownMenuItem)

```
@Composable
fun DropdownMenuItem(
    text: @Composable () -> Unit,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    leadingIcon: (@Composable () -> Unit)? = null,
    trailingIcon: (@Composable () -> Unit)? = null,
    enabled: Boolean = true,
    colors: MenuItemColors = MenuDefaults.itemColors(),
    contentPadding: PaddingValues = MenuDefaults.DropdownMenuItemContentPadding,
    interactionSource: MutableInteractionSource? = null
): Unit
```

[Material Design dropdown menu](https://m3.material.io/components/menus/overview)

Menus display a list of choices on a temporary surface. They appear when users interact with a button, action, or other control.

![Dropdown menu
image](https://developer.android.com/images/reference/androidx/compose/material3/menu.png)

Example usage:

```kotlin
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.outlined.Edit
import androidx.compose.material.icons.outlined.Email
import androidx.compose.material.icons.outlined.MoreVert
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.PlainTooltip
import androidx.compose.material3.Text
import androidx.compose.material3.TooltipAnchorPosition
import androidx.compose.material3.TooltipBox
import androidx.compose.material3.TooltipDefaults
import androidx.compose.material3.rememberTooltipState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.LiveRegionMode
import androidx.compose.ui.semantics.liveRegion
import androidx.compose.ui.semantics.paneTitle
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.style.TextAlign

var expanded by remember { mutableStateOf(false) }

Box(modifier = Modifier.fillMaxSize().wrapContentSize(Alignment.TopStart)) {
    // Icon button should have a tooltip associated with it for a11y.
    TooltipBox(
        positionProvider =
            TooltipDefaults.rememberTooltipPositionProvider(TooltipAnchorPosition.Above),
        tooltip = {
            PlainTooltip(
                Modifier.semantics {
                    // TODO(b/496338253): Remove this modifier once bug where tooltip text is
                    //  not announced by a11y screen readers is resolved.
                    liveRegion = LiveRegionMode.Assertive
                    paneTitle = "Localized description"
                }
            ) {
                Text("Localized description")
            }
        },
        state = rememberTooltipState(),
    ) {
        IconButton(onClick = { expanded = true }) {
            Icon(Icons.Default.MoreVert, contentDescription = "Localized description")
        }
    }
    DropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }) {
        DropdownMenuItem(
            text = { Text("Edit") },
            onClick = { /* Handle edit! */ },
            leadingIcon = { Icon(Icons.Outlined.Edit, contentDescription = null) },
        )
        DropdownMenuItem(
            text = { Text("Settings") },
            onClick = { /* Handle settings! */ },
            leadingIcon = { Icon(Icons.Outlined.Settings, contentDescription = null) },
        )
        HorizontalDivider()
        DropdownMenuItem(
            text = { Text("Send Feedback") },
            onClick = { /* Handle send feedback! */ },
            leadingIcon = { Icon(Icons.Outlined.Email, contentDescription = null) },
            trailingIcon = { Text("F11", textAlign = TextAlign.Center) },
        )
    }
}
```

| Parameters |
|---|---|
| `text: @Composable () -> Unit` | text of the menu item |
| `onClick: () -> Unit` | called when this menu item is clicked |
| `modifier: Modifier = Modifier` | the `Modifier` to be applied to this menu item |
| `leadingIcon: (@Composable () -> Unit)? = null` | optional leading icon to be displayed at the beginning of the item's text |
| `trailingIcon: (@Composable () -> Unit)? = null` | optional trailing icon to be displayed at the end of the item's text. This trailing icon slot can also accept `Text` to indicate a keyboard shortcut. |
| `enabled: Boolean = true` | controls the enabled state of this menu item. When `false`, this component will not respond to user input, and it will appear visually disabled and disabled to accessibility services. |
| `colors: MenuItemColors = MenuDefaults.itemColors()` | `MenuItemColors` that will be used to resolve the colors used for this menu item in different states. See `MenuDefaults.itemColors`. |
| `contentPadding: PaddingValues = MenuDefaults.DropdownMenuItemContentPadding` | the padding applied to the content of this menu item |
| `interactionSource: MutableInteractionSource? = null` | an optional hoisted `MutableInteractionSource` for observing and emitting `Interaction`s for this menu item. You can use this to change the menu item's appearance or preview the menu item in different states. Note that if `null` is provided, interactions will still happen internally. |

### DropdownMenuItem

Cmn Artifact: [androidx.compose.material3:material3](https://developer.android.com/jetpack/androidx/releases/compose-material3.md.txt) [View Source](https://cs.android.com/search?q=file:androidx/compose/material3/Menu.kt+function:DropdownMenuItem) Added in [1.5.0](https://developer.android.com/jetpack/androidx/releases/compose-material3.md.txt#1.5.0)

```
@Composable
fun DropdownMenuItem(
    onClick: () -> Unit,
    text: @Composable () -> Unit,
    shape: Shape,
    modifier: Modifier = Modifier,
    leadingIcon: (@Composable () -> Unit)? = null,
    trailingContent: (@Composable () -> Unit)? = null,
    supportingText: (@Composable () -> Unit)? = null,
    enabled: Boolean = true,
    colors: MenuItemColors = MenuDefaults.itemColors(),
    horizontalArrangement: Arrangement.Horizontal = MenuDefaults.DropdownMenuItemHorizontalArrangement,
    contentPadding: PaddingValues = MenuDefaults.DropdownMenuSelectableItemContentPadding,
    interactionSource: MutableInteractionSource? = null
): Unit
```

[Material Design dropdown menu](https://m3.material.io/components/menus/overview)

Menus display a list of choices on a temporary surface. They appear when users interact with a button, action, or other control.

![Dropdown menu
image](https://developer.android.com/images/reference/androidx/compose/material3/exposed-dropdown-menu-selectable-items.png)

Example usage:

```kotlin
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.outlined.Edit
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material.icons.outlined.MoreVert
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.material3.ButtonGroup
import androidx.compose.material3.CheckableDropdownMenuItem
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuGroup
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.DropdownMenuPopup
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MenuDefaults
import androidx.compose.material3.PlainTooltip
import androidx.compose.material3.Text
import androidx.compose.material3.TooltipAnchorPosition
import androidx.compose.material3.TooltipBox
import androidx.compose.material3.TooltipDefaults
import androidx.compose.material3.rememberTooltipState
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.listSaver
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.snapshots.SnapshotStateList
import androidx.compose.runtime.toMutableStateList
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.semantics.LiveRegionMode
import androidx.compose.ui.semantics.liveRegion
import androidx.compose.ui.semantics.paneTitle
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.util.fastForEachIndexed

val groupInteractionSource = remember { MutableInteractionSource() }
var expanded by rememberSaveable { mutableStateOf(false) }
val groupLabels = listOf("Modification", "Navigation")
val groupItemLabels = listOf(listOf("Edit", "Settings"), listOf("Home", "More Options"))
val groupItemLeadingIcons =
    listOf(
        listOf(Icons.Outlined.Edit, Icons.Outlined.Settings),
        listOf(null, Icons.Outlined.Info),
    )
val groupItemCheckedLeadingIcons =
    listOf(
        listOf(Icons.Filled.Edit, Icons.Filled.Settings),
        listOf(Icons.Filled.Check, Icons.Filled.Info),
    )
val groupItemTrailingIcons: List<List<ImageVector?>> =
    listOf(listOf(null, null), listOf(Icons.Outlined.Home, Icons.Outlined.MoreVert))
val groupItemCheckedTrailingIcons: List<List<ImageVector?>> =
    listOf(listOf(null, null), listOf(Icons.Filled.Home, Icons.Filled.MoreVert))
val groupItemSupportingText: List<List<String?>> =
    listOf(listOf("Edit mode", null), listOf(null, "Opens menu"))
val checked: List<SnapshotStateList<Boolean>> =
    rememberSaveable(
        saver =
            listSaver(
                save = { groups -> groups.map { ArrayList(it) } },
                restore = { groups -> groups.map { it.toMutableStateList() } },
            )
    ) {
        listOf(mutableStateListOf(false, false), mutableStateListOf(false, false))
    }

Box(modifier = Modifier.fillMaxSize().wrapContentSize(Alignment.TopStart)) {
    // Icon button should have a tooltip associated with it for a11y.
    TooltipBox(
        positionProvider =
            TooltipDefaults.rememberTooltipPositionProvider(TooltipAnchorPosition.Above),
        tooltip = {
            PlainTooltip(
                Modifier.semantics {
                    // TODO(b/496338253): Remove this modifier once bug where tooltip text is
                    //  not announced by a11y screen readers is resolved.
                    liveRegion = LiveRegionMode.Assertive
                    paneTitle = "Localized description"
                }
            ) {
                Text("Localized description")
            }
        },
        state = rememberTooltipState(),
    ) {
        IconButton(onClick = { expanded = true }) {
            Icon(Icons.Default.MoreVert, contentDescription = "Localized description")
        }
    }
    DropdownMenuPopup(expanded = expanded, onDismissRequest = { expanded = false }) {
        val groupCount = groupLabels.size
        groupLabels.fastForEachIndexed { groupIndex, label ->
            DropdownMenuGroup(
                shapes = MenuDefaults.groupShape(groupIndex, groupCount),
                interactionSource = groupInteractionSource,
            ) {
                MenuDefaults.DropdownMenuGroupLabel { Text(label) }
                HorizontalDivider(
                    modifier = Modifier.padding(MenuDefaults.HorizontalDividerPadding)
                )
                val groupItemCount = groupItemLabels[groupIndex].size
                groupItemLabels[groupIndex].fastForEachIndexed { itemIndex, itemLabel ->
                    CheckableDropdownMenuItem(
                        text = { Text(itemLabel) },
                        supportingText =
                            groupItemSupportingText[groupIndex][itemIndex]?.let { supportingText
                                ->
                                { Text(supportingText) }
                            },
                        shapes = MenuDefaults.itemShape(itemIndex, groupItemCount),
                        leadingIcon =
                            groupItemLeadingIcons[groupIndex][itemIndex]?.let { iconData ->
                                {
                                    Icon(
                                        iconData,
                                        modifier = Modifier.size(MenuDefaults.LeadingIconSize),
                                        contentDescription = null,
                                    )
                                }
                            },
                        checkedLeadingIcon = {
                            Icon(
                                groupItemCheckedLeadingIcons[groupIndex][itemIndex],
                                modifier = Modifier.size(MenuDefaults.LeadingIconSize),
                                contentDescription = null,
                            )
                        },
                        trailingContent =
                            if (checked[groupIndex][itemIndex]) {
                                groupItemCheckedTrailingIcons[groupIndex][itemIndex]?.let {
                                    iconData ->
                                    {
                                        Icon(
                                            iconData,
                                            modifier =
                                                Modifier.size(MenuDefaults.TrailingIconSize),
                                            contentDescription = null,
                                        )
                                    }
                                }
                            } else {
                                groupItemTrailingIcons[groupIndex][itemIndex]?.let { iconData ->
                                    {
                                        Icon(
                                            iconData,
                                            modifier =
                                                Modifier.size(MenuDefaults.TrailingIconSize),
                                            contentDescription = null,
                                        )
                                    }
                                }
                            },
                        checked = checked[groupIndex][itemIndex],
                        onCheckedChange = { checked[groupIndex][itemIndex] = it },
                    )
                }
            }

            if (groupIndex != groupCount - 1) {
                Spacer(Modifier.height(MenuDefaults.GroupSpacing))
            }
        }
        if (checked.last().last()) {
            DropdownMenuButtonGroup()
        }
    }
}
```

| Parameters |
|---|---|
| `onClick: () -> Unit` | called when this menu item is clicked |
| `text: @Composable () -> Unit` | text of the menu item. |
| `shape: Shape` | `Shape` of this menu item. The shapes provided should be determined by the number of items in the group or menu as well as the item's position in the menu. Please use `MenuDefaults.leadingItemShape` for the first item in a list, `MenuDefaults.middleItemShape` for the middle items in a list, and `MenuDefaults.trailingItemShape` for the last item in a list. |
| `modifier: Modifier = Modifier` | the `Modifier` to be applied to this menu item. |
| `leadingIcon: (@Composable () -> Unit)? = null` | optional leading icon to be displayed when the item is unchecked. |
| `trailingContent: (@Composable () -> Unit)? = null` | optional trailing content to be displayed at the end of the item's text. |
| `supportingText: (@Composable () -> Unit)? = null` | optional supporting text of the menu item. |
| `enabled: Boolean = true` | controls the enabled state of this menu item. When `false`, this component will not respond to user input. |
| `colors: MenuItemColors = MenuDefaults.itemColors()` | `MenuItemColors` that will be used to resolve the colors for this menu item. Please see `MenuDefaults.itemColors`. |
| `horizontalArrangement: Arrangement.Horizontal = MenuDefaults.DropdownMenuItemHorizontalArrangement` | the horizontal arrangement of the menu item's children. |
| `contentPadding: PaddingValues = MenuDefaults.DropdownMenuSelectableItemContentPadding` | the padding applied to the content of this menu item. |
| `interactionSource: MutableInteractionSource? = null` | an optional hoisted `MutableInteractionSource` for observing and emitting `Interaction`s for this menu item. |

---

## Assistant

_Thinking:_

There are two overloads: the legacy `DropdownMenuItem(text, onClick, ...)` (Cmn android) and the new expressive `DropdownMenuItem(onClick, text, shape, ...)`. Calling `DropdownMenuItem(text = { ... }, onClick = { ... })` unambiguously resolves to the first (legacy) overload since the second requires `shape`. Good — that's stable and works.

`menuAnchor`: in 1.5.0, `Modifier.menuAnchor(ExposedDropdownMenuAnchorType.PrimaryNotEditable)` is recommended; `menuAnchor()` deprecated but still present. Let's use `ExposedDropdownMenuAnchorType.PrimaryNotEditable` since docs from 1.5.0 sample use it. Verify `ExposedDropdownMenuAnchorType` exists in 1.5.0 (Added in 1.3.0 probably). Yes, docs show it's in current Material3 and 1.5.0 release notes mention expressive menus; the sample in the API docs uses `ExposedDropdownMenuAnchorType.PrimaryNotEditable`. Good.

Actually let me double-check availability in 1.5.0 specifically by checking the "Added in" on `ExposedDropdownMenuAnchorType` via webfetch.

**Tool: webfetch**

**Input:**
```json
{
  "url": "https://developer.android.google.cn/reference/kotlin/androidx/compose/material3/ExposedDropdownMenuAnchorType"
}
```

> Documentation index: https://developer.android.com/reference/llms.txt

# ExposedDropdownMenuAnchorType

Artifact: [androidx.compose.material3:material3](https://developer.android.com/jetpack/androidx/releases/compose-material3.md.txt) [View Source](https://cs.android.com/search?q=file:androidx/compose/material3/ExposedDropdownMenu.kt+class:androidx.compose.material3.ExposedDropdownMenuAnchorType) Added in [1.4.0](https://developer.android.com/jetpack/androidx/releases/compose-material3.md.txt#1.4.0) Common/AllAndroid/JVM
- Cmn

  ```
  value class ExposedDropdownMenuAnchorType
  ```

*** ** * ** ***

The type of anchor for an exposed dropdown menu.

## Summary

| ### Public companion properties |
|---|---|---|
| `ExposedDropdownMenuAnchorType` | `PrimaryEditable` An editable primary anchor of the dropdown menu, such as a text field that allows user input. | Cmn |
| `ExposedDropdownMenuAnchorType` | `PrimaryNotEditable` A non-editable primary anchor of the dropdown menu, such as a read-only text field. | Cmn |
| `ExposedDropdownMenuAnchorType` | `SecondaryEditable` A secondary anchor of the dropdown menu that lives alongside an editable primary anchor, such as an icon within an editable text field. | Cmn |

| ### Public functions |
|---|---|---|
| `open String` | `toString()` | Cmn |

## Public companion properties

### PrimaryEditable

Cmn

```
val PrimaryEditable: ExposedDropdownMenuAnchorType
```

An editable primary anchor of the dropdown menu, such as a text field that allows user input.

When this anchor opens the menu, focus will remain on the text field in order to allow typing.

### PrimaryNotEditable

Cmn

```
val PrimaryNotEditable: ExposedDropdownMenuAnchorType
```

A non-editable primary anchor of the dropdown menu, such as a read-only text field.

When this anchor opens the menu, focus will move to the menu.

### SecondaryEditable

Cmn

```
val SecondaryEditable: ExposedDropdownMenuAnchorType
```

A secondary anchor of the dropdown menu that lives alongside an editable primary anchor, such as an icon within an editable text field.

When this anchor opens the menu, if accessibility services are enabled, focus will move to the menu. Otherwise, focus will remain on the text field in order to allow typing.

## Public functions

### toString

Cmn

```
open fun toString(): String
```

---

## Assistant

_Thinking:_

Added in 1.4.0, so 1.5.0 has it. Also `ExposedDropdownMenuDefaults.outlinedTextFieldColors()` added in 1.4.0, and `TrailingIcon` exists. Good.

Also check `OutlinedTextField` legacy overload with `value: String`, `onValueChange`, `label`, `readOnly`, `singleLine`, `isError`, `trailingIcon`, `colors`, `modifier`, `supportingText`, `keyboardOptions`: is that still available in 1.5.0? Yes (Cmn android overload). The docs mention new TextFieldState-based overload, but legacy String overload remains (with deprecation maybe). Our project already uses Material3 components like ListItem, TopAppBar, ModalBottomSheet, so consistent.

Now design `PantallaAnadirJuego.kt`:

```kotlin
package com.example.gameshelf.ui.anadir

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringArrayResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.ui.unit.dp
import com.example.gameshelf.R
import com.example.gameshelf.ui.componentes.SelectorCerrado

/**
 * P-03: formulario de alta de videojuegos (RF-05).
 *
 * Solo lee el estado del ViewModel y envía acciones; no guarda datos en remember.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PantallaAnadirJuego(
    uiState: AnadirJuegoUiState,
    onNombreCambiar: (String) -> Unit,
    onPlataformaElegir: (String?) -> Unit,
    onGeneroElegir: (String?) -> Unit,
    onEstadoElegir: (String) -> Unit,
    onValoracionElegir: (Int) -> Unit,
    onGuardar: () -> Unit,
    onVolver: () -> Unit,
    modifier: Modifier = Modifier
) {
    val plataformas = stringArrayResource(R.array.plataformas).toList()
    val generos = stringArrayResource(R.array.generos).toList()
    val estados = stringArrayResource(R.array.estados).toList()
    val selecciona = stringResource(R.string.selecciona)
    val estrella = stringResource(R.string.estrella)

    LaunchedEffect(uiState.guardado) {
        if (uiState.guardado) onVolver()
    }

    Scaffold(
        modifier = modifier.fillMaxSize(),
        topBar = {
            TopAppBar(
                title = { Text(text = stringResource(R.string.anadir_juego)) },
                navigationIcon = {
                    IconButton(onClick = onVolver) {
                        Icon(
                            imageVector = ImageVector.vectorResource(R.drawable.ic_atras),
                            contentDescription = stringResource(R.string.volver)
                        )
                    }
                }
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            OutlinedTextField(
                value = uiState.nombre,
                onValueChange = onNombreCambiar,
                label = { Text(text = stringResource(R.string.campo_nombre_juego)) },
                singleLine = true,
                isError = uiState.errorNombre,
                keyboardOptions = KeyboardOptions(imeAction = ImeAction.Next),
                modifier = Modifier.fillMaxWidth()
            )
            TextoError(
                visible = uiState.errorNombre,
                texto = stringResource(R.string.error_nombre_juego)
            )

            SelectorCerrado(
                etiqueta = stringResource(R.string.campo_plataforma),
                valor = uiState.plataforma,
                opciones = plataformas,
                textoSelecciona = selecciona,
                error = stringResource(R.string.error_plataforma).takeIf { uiState.errorPlataforma },
                onElegir = onPlataformaElegir
            )

            SelectorCerrado(
                etiqueta = stringResource(R.string.campo_genero),
                valor = uiState.genero,
                opciones = generos,
                textoSelecciona = selecciona,
                error = stringResource(R.string.error_genero).takeIf { uiState.errorGenero },
                onElegir = onGeneroElegir
            )

            SelectorCerrado(
                etiqueta = stringResource(R.string.campo_estado),
                valor = uiState.estado,
                opciones = estados,
                textoSelecciona = selecciona,
                permitirVacio = false,
                error = null,
                onElegir = { opcion -> opcion?.let(onEstadoElegir) }
            )

            Column {
                Text(
                    text = stringResource(R.string.campo_valoracion),
                    style = MaterialTheme.typography.bodyLarge
                )
                Spacer(modifier = Modifier.height(8.dp))
                FilaEstrellas(
                    valoracion = uiState.valoracion,
                    estrella = estrella,
                    onElegir = onValoracionElegir
                )
                TextoError(
                    visible = uiState.errorValoracion,
                    texto = stringResource(R.string.error_valoracion)
                )
            }

            Button(
                onClick = onGuardar,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(text = stringResource(R.string.guardar))
            }
        }
    }
}

/** Cinco botones de estrella, sin valor por defecto. */
@Composable
private fun FilaEstrellas(
    valoracion: Int?,
    estrella: String,
    onElegir: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        (1..5).forEach { numero ->
            val seleccionada = numero <= (valoracion ?: 0)
            IconButton(
                onClick = { onElegir(numero) },
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = estrella,
                    style = MaterialTheme.typography.headlineMedium,
                    color = if (seleccionada) {
                        MaterialTheme.colorScheme.primary
                    } else {
                        MaterialTheme.colorScheme.onSurface.copy(alpha = 0.3f)
                    },
                    modifier = Modifier.padding(4.dp)
                )
            }
        }
    }
}
```

For `contentDescription` of star buttons: we want accessibility text from strings.xml (`valoracion_estrellas` with `%1$d`). `IconButton` doesn't take contentDescription directly; can add `Modifier.semantics { contentDescription = stringResource(R.string.valoracion_estrellas, numero) }` — requires import `androidx.compose.ui.semantics.contentDescription` and `semantics`. But then the inner Text also has semantics text "★", which might override/merge; with `clearAndSetSemantics { contentDescription = ... }` on the Text or IconButton. Simpler: use `TextButton` with `contentDescription`? TextButton also has no contentDescription param; adding `Modifier.semantics(mergeDescendants = true) { contentDescription = ... }` on the IconButton works and merges child text. Let's use `Modifier.semantics(mergeDescendants = true) { contentDescription = stringResource(R.string.valoracion_estrellas, numero) }` on the IconButton, so screen reader reads "Valorar con 3 estrellas". Need `import androidx.compose.ui.semantics.contentDescription` and `import androidx.compose.ui.semantics.semantics`. That's clean and uses strings.xml.

`TextoError` helper in same file:
```
@Composable
private fun TextoError(visible: Boolean, texto: String, modifier: Modifier = Modifier) {
    if (visible) {
        Text(
            text = texto,
            color = MaterialTheme.colorScheme.error,
            style = MaterialTheme.typography.bodySmall,
            modifier = modifier.padding(start = 16.dp)
        )
    }
}
```
But spacing: use verticalArrangement.spacedBy(16.dp) on the whole column; error text appears with 16.dp gap after field and 16.dp before next field, which is a bit large but acceptable. Alternatively group each field+error in a Column with `TextoError` using top padding 4.dp, and space between groups 12.dp. Let's structure with grouped fields to make errors visually紧 under each field:

```
Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
    Column {
        OutlinedTextField(...)
        TextoError(visible = ..., texto = ...)
    }
    SelectorCerrado(...)  // includes its own error text
    ...
}
```
Good.

`SelectorCerrado` implementation details:

```kotlin
package com.example.gameshelf.ui.componentes

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuAnchorType
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

/**
 * Selector de una opción de una lista cerrada.
 *
 * Las opciones y «Selecciona…» llegan desde strings.xml; este componente
 * no contiene ningún valor de las listas cerradas.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SelectorCerrado(
    etiqueta: String,
    valor: String?,
    opciones: List<String>,
    textoSelecciona: String,
    error: String?,
    onElegir: (String?) -> Unit,
    permitirVacio: Boolean = true,
    modifier: Modifier = Modifier
) {
    var expandido by remember { mutableStateOf(false) }
    val entradas = remember(permitirVacio, textoSelecciona, opciones) {
        if (permitirVacio) listOf(textoSelecciona) + opciones else opciones
    }

    Column(modifier = modifier.fillMaxWidth()) {
        ExposedDropdownMenuBox(
            expanded = expandido,
            onExpandedChange = { expandido = it }
        ) {
            OutlinedTextField(
                value = valor ?: textoSelecciona,
                onValueChange = {},
                label = { Text(text = etiqueta) },
                readOnly = true,
                singleLine = true,
                isError = error != null,
                trailingIcon = {
                    ExposedDropdownMenuDefaults.TrailingIcon(expanded = expandido)
                },
                colors = ExposedDropdownMenuDefaults.outlinedTextFieldColors(),
                modifier = Modifier
                    .menuAnchor(ExposedDropdownMenuAnchorType.PrimaryNotEditable)
                    .fillMaxWidth()
            )
            ExposedDropdownMenu(
                expanded = expandido,
                onDismissRequest = { expandido = false }
            ) {
                entradas.forEach { entrada ->
                    DropdownMenuItem(
                        text = { Text(text = entrada) },
                        onClick = {
                            onElegir(entrada.takeIf { permitirVacio && it != textoSelecciona })
                            expandido = false
                        }
                    )
                }
            }
        }
        if (error != null) {
            Text(
                text = error,
                color = MaterialTheme.colorScheme.error,
                style = MaterialTheme.typography.bodySmall,
                modifier = Modifier.padding(start = 16.dp, top = 4.dp)
            )
        }
    }
}
```

Note: `entrada.takeIf { permitirVacio && it != textoSelecciona }` for estado with permitirVacio=false returns non-null String; for other fields selecting "Selecciona…" returns null. Good.

Potential ambiguity with `DropdownMenuItem`: with named args `text` and `onClick`, only first overload has defaults for all other params; second requires `shape`, so no ambiguity. Good.

`menuAnchor` extension is inside `ExposedDropdownMenuBoxScope` and available in the content lambda; import is not needed for extension within scope (it's a member extension of the receiver scope). `ExposedDropdownMenuAnchorType` import needed.

Wait: does `Modifier.menuAnchor(ExposedDropdownMenuAnchorType.PrimaryNotEditable)` require `@ExperimentalMaterial3Api`? `ExposedDropdownMenuBox` is ExperimentalMaterial3Api and we already have the opt-in; menuAnchor might also be annotated ExperimentalMaterial3Api, covered by the same opt-in at composable level (opt-in on the composable propagates to its body). Good.

Now NavHost wiring:

```kotlin
import androidx.compose.ui.res.stringArrayResource
...
import com.example.gameshelf.ui.anadir.AnadirJuegoViewModel
import com.example.gameshelf.ui.anadir.AnadirJuegoViewModelFactory
import com.example.gameshelf.ui.anadir.PantallaAnadirJuego
...
        composable(Rutas.ANADIR) {
            val contenedor =
                (LocalContext.current.applicationContext as GameShelfApplication).contenedor
            val plataformas = stringArrayResource(R.array.plataformas).toList()
            val generos = stringArrayResource(R.array.generos).toList()
            val estados = stringArrayResource(R.array.estados).toList()
            val factoria = remember(contenedor, plataformas, generos, estados) {
                AnadirJuegoViewModelFactory(
                    contenedor.juegosRepositorio,
                    plataformas,
                    generos,
                    estados.first()
                )
            }
            val anadirJuegoViewModel: AnadirJuegoViewModel = viewModel(factory = factoria)
            val uiState by anadirJuegoViewModel.uiState.collectAsStateWithLifecycle()

            PantallaAnadirJuego(
                uiState = uiState,
                onNombreCambiar = anadirJuegoViewModel::onNombreCambiar,
                onPlataformaElegir = anadirJuegoViewModel::onPlataformaElegir,
                onGeneroElegir = anadirJuegoViewModel::onGeneroElegir,
                onEstadoElegir = anadirJuegoViewModel::onEstadoElegir,
                onValoracionElegir = anadirJuegoViewModel::onValoracionElegir,
                onGuardar = anadirJuegoViewModel::guardar,
                onVolver = { navController.popBackStack() }
            )
        }
```

Careful: `remember(contenedor, plataformas, generos, estados)` with list keys — Compose remembers based on equality of keys; lists from stringArrayResource are equal across recompositions, so factory is stable. On rotation, NavHost composable is recreated but ViewModelStore keeps the same ViewModel; even if factory is recreated, `viewModel()` returns existing instance. Good.

One more: `onValoracionElegir = anadirJuegoViewModel::onValoracionElegir` — bound reference `(Int) -> Unit`, fine.

Also note `GameShelfNavHost` doc comment says "Arranca siempre en Biblioteca; RF-02 cambiará el destino inicial en la fase 7." leave unchanged.

Now let's apply step 1 (strings.xml).

Empiezo por el paso 1: listas cerradas y textos de P-03 en `strings.xml`.

**Tool: edit**

**Input:**
```json
{
  "path": "app/src/main/res/values/strings.xml",
  "oldString": "    <!-- P-02 y P-03 provisionales -->\n    <string name=\"perfil_titulo\">Perfil</string>\n    <string name=\"volver\">Volver</string>\n    <string name=\"pantalla_provisional\">Pantalla en construcción</string>\n\n    <!-- Valor de la lista cerrada de estados que usa el resumen -->\n    <string name=\"estado_terminado\">Terminado</string>\n</resources>",
  "newString": "    <!-- P-03 Añadir juego -->\n    <string name=\"campo_nombre_juego\">Nombre</string>\n    <string name=\"campo_plataforma\">Plataforma</string>\n    <string name=\"campo_genero\">Género</string>\n    <string name=\"campo_estado\">Estado</string>\n    <string name=\"campo_valoracion\">Valoración</string>\n    <string name=\"selecciona\">Selecciona…</string>\n    <string name=\"guardar\">Guardar</string>\n    <string name=\"valoracion_estrellas\">Valorar con %1$d estrellas</string>\n    <string name=\"error_nombre_juego\">Escribe el nombre del juego</string>\n    <string name=\"error_plataforma\">Elige una plataforma</string>\n    <string name=\"error_genero\">Elige un género</string>\n    <string name=\"error_valoracion\">Elige una valoración</string>\n\n    <!-- P-02 provisional -->\n    <string name=\"perfil_titulo\">Perfil</string>\n    <string name=\"volver\">Volver</string>\n    <string name=\"pantalla_provisional\">Pantalla en construcción</string>\n\n    <!-- Valor de la lista cerrada de estados que usa el resumen -->\n    <string name=\"estado_terminado\">Terminado</string>\n\n    <!-- Listas cerradas: única fuente de plataformas, géneros y estados (apartado 4) -->\n    <string-array name=\"plataformas\">\n        <item>PC</item>\n        <item>PlayStation</item>\n        <item>Xbox</item>\n        <item>Nintendo Switch</item>\n        <item>Móvil</item>\n    </string-array>\n\n    <string-array name=\"generos\">\n        <item>Acción</item>\n        <item>Aventura</item>\n        <item>RPG</item>\n        <item>Estrategia</item>\n        <item>Deportes</item>\n        <item>Otro</item>\n    </string-array>\n\n    <string-array name=\"estados\">\n        <item>Pendiente</item>\n        <item>Jugando</item>\n        <item>@string/estado_terminado</item>\n        <item>Abandonado</item>\n    </string-array>\n</resources>"
}
```

Edited app/src/main/res/values/strings.xml (1 replacement)

---

## Assistant

_Thinking:_

Now Step 2: create `AnadirJuegoUiState.kt` and `AnadirJuegoViewModel.kt`.

Paso 2: estado y ViewModel con las validaciones del apartado 7 y la inserción en Room.

**Tool: write**

**Input:**
```json
{
  "path": "app/src/main/java/com/example/gameshelf/ui/anadir/AnadirJuegoUiState.kt",
  "content": "package com.example.gameshelf.ui.anadir\n\n/**\n * Estado del formulario de P-03 (Añadir juego).\n *\n * Vive en el ViewModel para conservarse al girar el dispositivo. Los errores\n * son indicadores: sus textos se resuelven en la pantalla desde strings.xml.\n */\ndata class AnadirJuegoUiState(\n    val nombre: String = \"\",\n    val plataforma: String? = null,\n    val genero: String? = null,\n    val estado: String = \"\",\n    val valoracion: Int? = null,\n    val errorNombre: Boolean = false,\n    val errorPlataforma: Boolean = false,\n    val errorGenero: Boolean = false,\n    val errorValoracion: Boolean = false,\n    val guardando: Boolean = false,\n    val guardado: Boolean = false\n)\n"
}
```

Created file successfully: app/src/main/java/com/example/gameshelf/ui/anadir/AnadirJuegoUiState.kt

---

## Assistant

**Tool: write**

**Input:**
```json
{
  "path": "app/src/main/java/com/example/gameshelf/ui/anadir/AnadirJuegoViewModel.kt",
  "content": "package com.example.gameshelf.ui.anadir\n\nimport androidx.lifecycle.ViewModel\nimport androidx.lifecycle.ViewModelProvider\nimport androidx.lifecycle.viewModelScope\nimport com.example.gameshelf.data.JuegosRepositorio\nimport com.example.gameshelf.data.Videojuego\nimport kotlinx.coroutines.flow.MutableStateFlow\nimport kotlinx.coroutines.flow.StateFlow\nimport kotlinx.coroutines.flow.asStateFlow\nimport kotlinx.coroutines.flow.update\nimport kotlinx.coroutines.launch\n\n/**\n * Lógica del alta de videojuegos (P-03, RF-05).\n *\n * Las listas cerradas y el estado por defecto llegan de strings.xml a través\n * de la factoría; así el código no repite ninguno de sus valores.\n */\nclass AnadirJuegoViewModel(\n    private val juegosRepositorio: JuegosRepositorio,\n    private val plataformas: List<String>,\n    private val generos: List<String>,\n    estadoPorDefecto: String\n) : ViewModel() {\n\n    private val _uiState = MutableStateFlow(AnadirJuegoUiState(estado = estadoPorDefecto))\n    val uiState: StateFlow<AnadirJuegoUiState> = _uiState.asStateFlow()\n\n    fun onNombreCambiar(nombre: String) {\n        _uiState.update { it.copy(nombre = nombre, errorNombre = false) }\n    }\n\n    fun onPlataformaElegir(plataforma: String?) {\n        _uiState.update { it.copy(plataforma = plataforma, errorPlataforma = false) }\n    }\n\n    fun onGeneroElegir(genero: String?) {\n        _uiState.update { it.copy(genero = genero, errorGenero = false) }\n    }\n\n    fun onEstadoElegir(estado: String) {\n        _uiState.update { it.copy(estado = estado) }\n    }\n\n    fun onValoracionElegir(valoracion: Int) {\n        _uiState.update { it.copy(valoracion = valoracion, errorValoracion = false) }\n    }\n\n    /**\n     * Aplica las validaciones del apartado 7 y, si pasan, inserta el juego.\n     * La longitud del nombre se comprueba sobre el texto sin recortar (1..60)\n     * junto con la regla de que no esté en blanco; el recorte se aplica solo\n     * al guardar, para no almacenar espacios sobrantes.\n     */\n    fun guardar() {\n        val actual = _uiState.value\n        if (actual.guardando || actual.guardado) return\n\n        val nombreValido = actual.nombre.isNotBlank() && actual.nombre.length in 1..60\n        val plataformaValida = actual.plataforma != null && actual.plataforma in plataformas\n        val generoValido = actual.genero != null && actual.genero in generos\n        val valoracionValida = actual.valoracion != null && actual.valoracion in 1..5\n\n        val hayErrores = !nombreValido || !plataformaValida || !generoValido || !valoracionValida\n        _uiState.update {\n            it.copy(\n                errorNombre = !nombreValido,\n                errorPlataforma = !plataformaValida,\n                errorGenero = !generoValido,\n                errorValoracion = !valoracionValida\n            )\n        }\n        if (hayErrores) return\n\n        val juego = Videojuego(\n            nombre = actual.nombre.trim(),\n            plataforma = actual.plataforma!!,\n            genero = actual.genero!!,\n            estado = actual.estado,\n            valoracion = actual.valoracion!!\n        )\n        _uiState.update { it.copy(guardando = true) }\n        viewModelScope.launch {\n            // La operación suspendida de Room se ejecuta fuera del hilo principal.\n            juegosRepositorio.insertar(listOf(juego))\n            _uiState.update { it.copy(guardado = true) }\n        }\n    }\n}\n\n/**\n * Factoría del [AnadirJuegoViewModel]: entrega el repositorio y las listas\n * cerradas leídas de los recursos, que Android no puede inyectar por su cuenta.\n */\nclass AnadirJuegoViewModelFactory(\n    private val juegosRepositorio: JuegosRepositorio,\n    private val plataformas: List<String>,\n    private val generos: List<String>,\n    private val estadoPorDefecto: String\n) : ViewModelProvider.Factory {\n\n    @Suppress(\"UNCHECKED_CAST\")\n    override fun <T : ViewModel> create(modelClass: Class<T>): T {\n        if (modelClass.isAssignableFrom(AnadirJuegoViewModel::class.java)) {\n            return AnadirJuegoViewModel(\n                juegosRepositorio,\n                plataformas,\n                generos,\n                estadoPorDefecto\n            ) as T\n        }\n        throw IllegalArgumentException(\"ViewModel desconocido: ${modelClass.name}\")\n    }\n}\n"
}
```

Created file successfully: app/src/main/java/com/example/gameshelf/ui/anadir/AnadirJuegoViewModel.kt

---

## Assistant

_Thinking:_

Now Step 3: `SelectorCerrado.kt`, `PantallaAnadirJuego.kt`, and `GameShelfNavHost.kt` update.

Before writing, double-check `ExposedDropdownMenuDefaults.TrailingIcon` signature in 1.5.0 — it takes `expanded: Boolean`, `modifier: Modifier = Modifier`. Fine.

Let's write SelectorCerrado.

Paso 3: componente de selector, pantalla P-03 y cableado en el `NavHost`.

**Tool: write**

**Input:**
```json
{
  "path": "app/src/main/java/com/example/gameshelf/ui/componentes/SelectorCerrado.kt",
  "content": "package com.example.gameshelf.ui.componentes\n\nimport androidx.compose.foundation.layout.Column\nimport androidx.compose.foundation.layout.fillMaxWidth\nimport androidx.compose.foundation.layout.padding\nimport androidx.compose.material3.DropdownMenuItem\nimport androidx.compose.material3.ExperimentalMaterial3Api\nimport androidx.compose.material3.ExposedDropdownMenuAnchorType\nimport androidx.compose.material3.ExposedDropdownMenuBox\nimport androidx.compose.material3.ExposedDropdownMenuDefaults\nimport androidx.compose.material3.MaterialTheme\nimport androidx.compose.material3.OutlinedTextField\nimport androidx.compose.material3.Text\nimport androidx.compose.runtime.Composable\nimport androidx.compose.runtime.getValue\nimport androidx.compose.runtime.mutableStateOf\nimport androidx.compose.runtime.remember\nimport androidx.compose.runtime.setValue\nimport androidx.compose.ui.Modifier\nimport androidx.compose.ui.unit.dp\n\n/**\n * Selector de un valor de una lista cerrada, con «Selecciona…» como opción vacía.\n *\n * Las opciones y el texto de «Selecciona…» llegan desde strings.xml; este\n * componente no escribe a mano ningún valor de las listas cerradas.\n */\n@OptIn(ExperimentalMaterial3Api::class)\n@Composable\nfun SelectorCerrado(\n    etiqueta: String,\n    valor: String?,\n    opciones: List<String>,\n    textoSelecciona: String,\n    error: String?,\n    onElegir: (String?) -> Unit,\n    permitirVacio: Boolean = true,\n    modifier: Modifier = Modifier\n) {\n    // El desplegable es estado de UI efímero; el valor elegido vive en el ViewModel.\n    var expandido by remember { mutableStateOf(false) }\n    val entradas = remember(permitirVacio, textoSelecciona, opciones) {\n        if (permitirVacio) listOf(textoSelecciona) + opciones else opciones\n    }\n\n    Column(modifier = modifier.fillMaxWidth()) {\n        ExposedDropdownMenuBox(\n            expanded = expandido,\n            onExpandedChange = { expandido = it }\n        ) {\n            OutlinedTextField(\n                value = valor ?: textoSelecciona,\n                onValueChange = {},\n                label = { Text(text = etiqueta) },\n                readOnly = true,\n                singleLine = true,\n                isError = error != null,\n                trailingIcon = {\n                    ExposedDropdownMenuDefaults.TrailingIcon(expanded = expandido)\n                },\n                colors = ExposedDropdownMenuDefaults.outlinedTextFieldColors(),\n                modifier = Modifier\n                    .menuAnchor(ExposedDropdownMenuAnchorType.PrimaryNotEditable)\n                    .fillMaxWidth()\n            )\n            ExposedDropdownMenu(\n                expanded = expandido,\n                onDismissRequest = { expandido = false }\n            ) {\n                entradas.forEach { entrada ->\n                    DropdownMenuItem(\n                        text = { Text(text = entrada) },\n                        onClick = {\n                            onElegir(entrada.takeIf { permitirVacio && it != textoSelecciona })\n                            expandido = false\n                        }\n                    )\n                }\n            }\n        }\n        if (error != null) {\n            TextoError(texto = error)\n        }\n    }\n}\n\n/** Texto de error bajo un campo, con el color de error del tema. */\n@Composable\nfun TextoError(texto: String, modifier: Modifier = Modifier) {\n    Text(\n        text = texto,\n        color = MaterialTheme.colorScheme.error,\n        style = MaterialTheme.typography.bodySmall,\n        modifier = modifier.padding(start = 16.dp, top = 4.dp)\n    )\n}\n"
}
```

Created file successfully: app/src/main/java/com/example/gameshelf/ui/componentes/SelectorCerrado.kt

---

## Assistant

_Thinking:_

Now PantallaAnadirJuego.kt.

**Tool: write**

**Input:**
```json
{
  "path": "app/src/main/java/com/example/gameshelf/ui/anadir/PantallaAnadirJuego.kt",
  "content": "package com.example.gameshelf.ui.anadir\n\nimport androidx.compose.foundation.layout.Arrangement\nimport androidx.compose.foundation.layout.Column\nimport androidx.compose.foundation.layout.Row\nimport androidx.compose.foundation.layout.Spacer\nimport androidx.compose.foundation.layout.fillMaxSize\nimport androidx.compose.foundation.layout.fillMaxWidth\nimport androidx.compose.foundation.layout.height\nimport androidx.compose.foundation.layout.padding\nimport androidx.compose.foundation.text.KeyboardOptions\nimport androidx.compose.foundation.rememberScrollState\nimport androidx.compose.foundation.verticalScroll\nimport androidx.compose.material3.Button\nimport androidx.compose.material3.ExperimentalMaterial3Api\nimport androidx.compose.material3.Icon\nimport androidx.compose.material3.IconButton\nimport androidx.compose.material3.MaterialTheme\nimport androidx.compose.material3.OutlinedTextField\nimport androidx.compose.material3.Scaffold\nimport androidx.compose.material3.Text\nimport androidx.compose.material3.TopAppBar\nimport androidx.compose.runtime.Composable\nimport androidx.compose.runtime.LaunchedEffect\nimport androidx.compose.ui.Alignment\nimport androidx.compose.ui.Modifier\nimport androidx.compose.ui.graphics.vector.ImageVector\nimport androidx.compose.ui.res.stringArrayResource\nimport androidx.compose.ui.res.stringResource\nimport androidx.compose.ui.res.vectorResource\nimport androidx.compose.ui.semantics.contentDescription\nimport androidx.compose.ui.semantics.semantics\nimport androidx.compose.ui.text.input.ImeAction\nimport androidx.compose.ui.unit.dp\nimport com.example.gameshelf.R\nimport com.example.gameshelf.ui.componentes.SelectorCerrado\nimport com.example.gameshelf.ui.componentes.TextoError\n\n/**\n * P-03: formulario de alta de videojuegos (RF-05).\n *\n * La pantalla solo lee el estado que recibe y envía acciones al ViewModel;\n * el contenido del formulario no se guarda en remember, sino en el UiState.\n */\n@OptIn(ExperimentalMaterial3Api::class)\n@Composable\nfun PantallaAnadirJuego(\n    uiState: AnadirJuegoUiState,\n    onNombreCambiar: (String) -> Unit,\n    onPlataformaElegir: (String?) -> Unit,\n    onGeneroElegir: (String?) -> Unit,\n    onEstadoElegir: (String) -> Unit,\n    onValoracionElegir: (Int) -> Unit,\n    onGuardar: () -> Unit,\n    onVolver: () -> Unit,\n    modifier: Modifier = Modifier\n) {\n    val plataformas = stringArrayResource(R.array.plataformas).toList()\n    val generos = stringArrayResource(R.array.generos).toList()\n    val estados = stringArrayResource(R.array.estados).toList()\n    val selecciona = stringResource(R.string.selecciona)\n\n    // Vuelve a Biblioteca solo cuando la inserción en Room ha terminado.\n    LaunchedEffect(uiState.guardado) {\n        if (uiState.guardado) onVolver()\n    }\n\n    Scaffold(\n        modifier = modifier.fillMaxSize(),\n        topBar = {\n            TopAppBar(\n                title = { Text(text = stringResource(R.string.anadir_juego)) },\n                navigationIcon = {\n                    IconButton(onClick = onVolver) {\n                        Icon(\n                            imageVector = ImageVector.vectorResource(R.drawable.ic_atras),\n                            contentDescription = stringResource(R.string.volver)\n                        )\n                    }\n                }\n            )\n        }\n    ) { innerPadding ->\n        Column(\n            modifier = Modifier\n                .padding(innerPadding)\n                .fillMaxSize()\n                .verticalScroll(rememberScrollState())\n                .padding(horizontal = 16.dp, vertical = 8.dp),\n            verticalArrangement = Arrangement.spacedBy(12.dp)\n        ) {\n            Column(modifier = Modifier.fillMaxWidth()) {\n                OutlinedTextField(\n                    value = uiState.nombre,\n                    onValueChange = onNombreCambiar,\n                    label = { Text(text = stringResource(R.string.campo_nombre_juego)) },\n                    singleLine = true,\n                    isError = uiState.errorNombre,\n                    keyboardOptions = KeyboardOptions(imeAction = ImeAction.Next),\n                    modifier = Modifier.fillMaxWidth()\n                )\n                if (uiState.errorNombre) {\n                    TextoError(texto = stringResource(R.string.error_nombre_juego))\n                }\n            }\n\n            SelectorCerrado(\n                etiqueta = stringResource(R.string.campo_plataforma),\n                valor = uiState.plataforma,\n                opciones = plataformas,\n                textoSelecciona = selecciona,\n                error = stringResource(R.string.error_plataforma).takeIf { uiState.errorPlataforma },\n                onElegir = onPlataformaElegir\n            )\n\n            SelectorCerrado(\n                etiqueta = stringResource(R.string.campo_genero),\n                valor = uiState.genero,\n                opciones = generos,\n                textoSelecciona = selecciona,\n                error = stringResource(R.string.error_genero).takeIf { uiState.errorGenero },\n                onElegir = onGeneroElegir\n            )\n\n            SelectorCerrado(\n                etiqueta = stringResource(R.string.campo_estado),\n                valor = uiState.estado,\n                opciones = estados,\n                textoSelecciona = selecciona,\n                permitirVacio = false,\n                error = null,\n                onElegir = { opcion -> opcion?.let(onEstadoElegir) }\n            )\n\n            Column(modifier = Modifier.fillMaxWidth()) {\n                Text(\n                    text = stringResource(R.string.campo_valoracion),\n                    style = MaterialTheme.typography.bodyLarge\n                )\n                Spacer(modifier = Modifier.height(8.dp))\n                FilaEstrellas(\n                    valoracion = uiState.valoracion,\n                    onElegir = onValoracionElegir\n                )\n                if (uiState.errorValoracion) {\n                    TextoError(texto = stringResource(R.string.error_valoracion))\n                }\n            }\n\n            Button(\n                onClick = onGuardar,\n                modifier = Modifier.fillMaxWidth()\n            ) {\n                Text(text = stringResource(R.string.guardar))\n            }\n        }\n    }\n}\n\n/** Selector de 1 a 5 estrellas sin valor por defecto. */\n@Composable\nprivate fun FilaEstrellas(\n    valoracion: Int?,\n    onElegir: (Int) -> Unit,\n    modifier: Modifier = Modifier\n) {\n    val estrella = stringResource(R.string.estrella)\n    Row(\n        modifier = modifier.fillMaxWidth(),\n        horizontalArrangement = Arrangement.spacedBy(8.dp),\n        verticalAlignment = Alignment.CenterVertically\n    ) {\n        (1..5).forEach { numero ->\n            val seleccionada = numero <= (valoracion ?: 0)\n            IconButton(\n                onClick = { onElegir(numero) },\n                modifier = Modifier\n                    .weight(1f)\n                    .semantics(mergeDescendants = true) {\n                        contentDescription = stringResource(R.string.valoracion_estrellas, numero)\n                    }\n            ) {\n                Text(\n                    text = estrella,\n                    style = MaterialTheme.typography.headlineMedium,\n                    color = if (seleccionada) {\n                        MaterialTheme.colorScheme.primary\n                    } else {\n                        MaterialTheme.colorScheme.onSurface.copy(alpha = 0.3f)\n                    }\n                )\n            }\n        }\n    }\n}\n"
}
```

Created file successfully: app/src/main/java/com/example/gameshelf/ui/anadir/PantallaAnadirJuego.kt

---

## Assistant

**Tool: edit**

**Input:**
```json
{
  "path": "app/src/main/java/com/example/gameshelf/ui/navegacion/GameShelfNavHost.kt",
  "oldString": "import androidx.compose.ui.Modifier\nimport androidx.compose.ui.platform.LocalContext\nimport androidx.compose.ui.res.stringResource\nimport androidx.lifecycle.compose.collectAsStateWithLifecycle\nimport androidx.lifecycle.viewmodel.compose.viewModel\nimport androidx.navigation.NavHostController\nimport androidx.navigation.compose.NavHost\nimport androidx.navigation.compose.composable\nimport androidx.navigation.compose.rememberNavController\nimport com.example.gameshelf.GameShelfApplication\nimport com.example.gameshelf.R\nimport com.example.gameshelf.ui.PantallaProvisional\nimport com.example.gameshelf.ui.biblioteca.BibliotecaViewModel\nimport com.example.gameshelf.ui.biblioteca.BibliotecaViewModelFactory\nimport com.example.gameshelf.ui.biblioteca.PantallaBiblioteca",
  "newString": "import androidx.compose.ui.Modifier\nimport androidx.compose.ui.platform.LocalContext\nimport androidx.compose.ui.res.stringArrayResource\nimport androidx.compose.ui.res.stringResource\nimport androidx.lifecycle.compose.collectAsStateWithLifecycle\nimport androidx.lifecycle.viewmodel.compose.viewModel\nimport androidx.navigation.NavHostController\nimport androidx.navigation.compose.NavHost\nimport androidx.navigation.compose.composable\nimport androidx.navigation.compose.rememberNavController\nimport com.example.gameshelf.GameShelfApplication\nimport com.example.gameshelf.R\nimport com.example.gameshelf.ui.PantallaProvisional\nimport com.example.gameshelf.ui.anadir.AnadirJuegoViewModel\nimport com.example.gameshelf.ui.anadir.AnadirJuegoViewModelFactory\nimport com.example.gameshelf.ui.anadir.PantallaAnadirJuego\nimport com.example.gameshelf.ui.biblioteca.BibliotecaViewModel\nimport com.example.gameshelf.ui.biblioteca.BibliotecaViewModelFactory\nimport com.example.gameshelf.ui.biblioteca.PantallaBiblioteca"
}
```

Edited app/src/main/java/com/example/gameshelf/ui/navegacion/GameShelfNavHost.kt (1 replacement)

---

## Assistant

**Tool: edit**

**Input:**
```json
{
  "path": "app/src/main/java/com/example/gameshelf/ui/navegacion/GameShelfNavHost.kt",
  "oldString": "        composable(Rutas.ANADIR) {\n            PantallaProvisional(\n                titulo = stringResource(R.string.anadir_juego),\n                onVolver = { navController.popBackStack() }\n            )\n        }",
  "newString": "        composable(Rutas.ANADIR) {\n            val contenedor =\n                (LocalContext.current.applicationContext as GameShelfApplication).contenedor\n            val plataformas = stringArrayResource(R.array.plataformas).toList()\n            val generos = stringArrayResource(R.array.generos).toList()\n            val estados = stringArrayResource(R.array.estados).toList()\n            val factoria = remember(contenedor, plataformas, generos, estados) {\n                AnadirJuegoViewModelFactory(\n                    contenedor.juegosRepositorio,\n                    plataformas,\n                    generos,\n                    estados.first()\n                )\n            }\n            val anadirJuegoViewModel: AnadirJuegoViewModel = viewModel(factory = factoria)\n            val uiState by anadirJuegoViewModel.uiState.collectAsStateWithLifecycle()\n\n            PantallaAnadirJuego(\n                uiState = uiState,\n                onNombreCambiar = anadirJuegoViewModel::onNombreCambiar,\n                onPlataformaElegir = anadirJuegoViewModel::onPlataformaElegir,\n                onGeneroElegir = anadirJuegoViewModel::onGeneroElegir,\n                onEstadoElegir = anadirJuegoViewModel::onEstadoElegir,\n                onValoracionElegir = anadirJuegoViewModel::onValoracionElegir,\n                onGuardar = anadirJuegoViewModel::guardar,\n                onVolver = { navController.popBackStack() }\n            )\n        }"
}
```

Edited app/src/main/java/com/example/gameshelf/ui/navegacion/GameShelfNavHost.kt (1 replacement)

---

## Assistant

_Thinking:_

Now let's carefully review all changed/created files for potential compile issues (we can't run gradlew per AGENTS.md). Let's read them back.

Reviso los archivos finales para comprobar importaciones, API y coherencia (sin ejecutar Gradle, según `AGENTS.md`).

**Tool: read**

**Input:**
```json
{
  "path": "app/src/main/res/values/strings.xml"
}
```

Read file app/src/main/res/values/strings.xml, lines 1-62
1: <?xml version="1.0" encoding="utf-8"?>
2: <resources>
3:     <string name="app_name">GameShelf</string>
4: 
5:     <!-- P-01 Biblioteca -->
6:     <string name="biblioteca_titulo">Biblioteca</string>
7:     <string name="resumen_biblioteca">%1$d juegos · %2$d terminados</string>
8:     <string name="biblioteca_vacia">Todavía no hay juegos</string>
9:     <string name="detalle_juego">%1$s · %2$s · %3$s</string>
10:     <string name="estrella">★</string>
11:     <string name="abrir_perfil">Abrir perfil</string>
12:     <string name="anadir_juego">Añadir juego</string>
13:     <string name="estadisticas">Estadísticas</string>
14:     <string name="estadisticas_pendientes">Estadísticas pendientes</string>
15: 
16:     <!-- P-03 Añadir juego -->
17:     <string name="campo_nombre_juego">Nombre</string>
18:     <string name="campo_plataforma">Plataforma</string>
19:     <string name="campo_genero">Género</string>
20:     <string name="campo_estado">Estado</string>
21:     <string name="campo_valoracion">Valoración</string>
22:     <string name="selecciona">Selecciona…</string>
23:     <string name="guardar">Guardar</string>
24:     <string name="valoracion_estrellas">Valorar con %1$d estrellas</string>
25:     <string name="error_nombre_juego">Escribe el nombre del juego</string>
26:     <string name="error_plataforma">Elige una plataforma</string>
27:     <string name="error_genero">Elige un género</string>
28:     <string name="error_valoracion">Elige una valoración</string>
29: 
30:     <!-- P-02 provisional -->
31:     <string name="perfil_titulo">Perfil</string>
32:     <string name="volver">Volver</string>
33:     <string name="pantalla_provisional">Pantalla en construcción</string>
34: 
35:     <!-- Valor de la lista cerrada de estados que usa el resumen -->
36:     <string name="estado_terminado">Terminado</string>
37: 
38:     <!-- Listas cerradas: única fuente de plataformas, géneros y estados (apartado 4) -->
39:     <string-array name="plataformas">
40:         <item>PC</item>
41:         <item>PlayStation</item>
42:         <item>Xbox</item>
43:         <item>Nintendo Switch</item>
44:         <item>Móvil</item>
45:     </string-array>
46: 
47:     <string-array name="generos">
48:         <item>Acción</item>
49:         <item>Aventura</item>
50:         <item>RPG</item>
51:         <item>Estrategia</item>
52:         <item>Deportes</item>
53:         <item>Otro</item>
54:     </string-array>
55: 
56:     <string-array name="estados">
57:         <item>Pendiente</item>
58:         <item>Jugando</item>
59:         <item>@string/estado_terminado</item>
60:         <item>Abandonado</item>
61:     </string-array>
62: </resources>

**Tool: read**

**Input:**
```json
{
  "path": "app/src/main/java/com/example/gameshelf/ui/navegacion/GameShelfNavHost.kt"
}
```

Read file app/src/main/java/com/example/gameshelf/ui/navegacion/GameShelfNavHost.kt, lines 1-101
1: package com.example.gameshelf.ui.navegacion
2: 
3: import androidx.compose.runtime.Composable
4: import androidx.compose.runtime.getValue
5: import androidx.compose.runtime.remember
6: import androidx.compose.ui.Modifier
7: import androidx.compose.ui.platform.LocalContext
8: import androidx.compose.ui.res.stringArrayResource
9: import androidx.compose.ui.res.stringResource
10: import androidx.lifecycle.compose.collectAsStateWithLifecycle
11: import androidx.lifecycle.viewmodel.compose.viewModel
12: import androidx.navigation.NavHostController
13: import androidx.navigation.compose.NavHost
14: import androidx.navigation.compose.composable
15: import androidx.navigation.compose.rememberNavController
16: import com.example.gameshelf.GameShelfApplication
17: import com.example.gameshelf.R
18: import com.example.gameshelf.ui.PantallaProvisional
19: import com.example.gameshelf.ui.anadir.AnadirJuegoViewModel
20: import com.example.gameshelf.ui.anadir.AnadirJuegoViewModelFactory
21: import com.example.gameshelf.ui.anadir.PantallaAnadirJuego
22: import com.example.gameshelf.ui.biblioteca.BibliotecaViewModel
23: import com.example.gameshelf.ui.biblioteca.BibliotecaViewModelFactory
24: import com.example.gameshelf.ui.biblioteca.PantallaBiblioteca
25: 
26: /** Rutas de navegación de la app. */
27: object Rutas {
28:     const val BIBLIOTECA = "biblioteca"
29:     const val PERFIL = "perfil"
30:     const val ANADIR = "anadir"
31: }
32: 
33: /**
34:  * Grafo de navegación de GameShelf.
35:  *
36:  * Arranca siempre en Biblioteca; RF-02 cambiará el destino inicial en la fase 7.
37:  */
38: @Composable
39: fun GameShelfNavHost(
40:     navController: NavHostController = rememberNavController(),
41:     modifier: Modifier = Modifier
42: ) {
43:     NavHost(
44:         navController = navController,
45:         startDestination = Rutas.BIBLIOTECA,
46:         modifier = modifier
47:     ) {
48:         composable(Rutas.BIBLIOTECA) {
49:             val contenedor =
50:                 (LocalContext.current.applicationContext as GameShelfApplication).contenedor
51:             val estadoTerminado = stringResource(R.string.estado_terminado)
52:             val factoria = remember(contenedor, estadoTerminado) {
53:                 BibliotecaViewModelFactory(contenedor.juegosRepositorio, estadoTerminado)
54:             }
55:             val bibliotecaViewModel: BibliotecaViewModel = viewModel(factory = factoria)
56:             val uiState by bibliotecaViewModel.uiState.collectAsStateWithLifecycle()
57: 
58:             PantallaBiblioteca(
59:                 uiState = uiState,
60:                 onAbrirPerfil = { navController.navigate(Rutas.PERFIL) },
61:                 onAbrirAnadir = { navController.navigate(Rutas.ANADIR) }
62:             )
63:         }
64: 
65:         composable(Rutas.PERFIL) {
66:             PantallaProvisional(
67:                 titulo = stringResource(R.string.perfil_titulo),
68:                 onVolver = { navController.popBackStack() }
69:             )
70:         }
71: 
72:         composable(Rutas.ANADIR) {
73:             val contenedor =
74:                 (LocalContext.current.applicationContext as GameShelfApplication).contenedor
75:             val plataformas = stringArrayResource(R.array.plataformas).toList()
76:             val generos = stringArrayResource(R.array.generos).toList()
77:             val estados = stringArrayResource(R.array.estados).toList()
78:             val factoria = remember(contenedor, plataformas, generos, estados) {
79:                 AnadirJuegoViewModelFactory(
80:                     contenedor.juegosRepositorio,
81:                     plataformas,
82:                     generos,
83:                     estados.first()
84:                 )
85:             }
86:             val anadirJuegoViewModel: AnadirJuegoViewModel = viewModel(factory = factoria)
87:             val uiState by anadirJuegoViewModel.uiState.collectAsStateWithLifecycle()
88: 
89:             PantallaAnadirJuego(
90:                 uiState = uiState,
91:                 onNombreCambiar = anadirJuegoViewModel::onNombreCambiar,
92:                 onPlataformaElegir = anadirJuegoViewModel::onPlataformaElegir,
93:                 onGeneroElegir = anadirJuegoViewModel::onGeneroElegir,
94:                 onEstadoElegir = anadirJuegoViewModel::onEstadoElegir,
95:                 onValoracionElegir = anadirJuegoViewModel::onValoracionElegir,
96:                 onGuardar = anadirJuegoViewModel::guardar,
97:                 onVolver = { navController.popBackStack() }
98:             )
99:         }
100:     }
101: }

---

## Assistant

_Thinking:_

Check potential issue: `<string-array name="estados">` containing `<item>@string/estado_terminado</item>` — Android AAPT2 supports references to string resources inside string-array items, yes. But is there any lint warning about translated strings? no.

Now check possible compile issue: `ExposedDropdownMenuDefaults.outlinedTextFieldColors()` — we verified added in 1.4.0. `ExposedDropdownMenuDefaults.TrailingIcon(expanded = expandido)` — let's verify signature in 1.5.0; might now require additional args or be deprecated. Let's check quickly.

**Tool: webfetch**

**Input:**
```json
{
  "url": "https://developer.android.google.cn/reference/kotlin/androidx/compose/material3/ExposedDropdownMenuDefaults"
}
```

> Documentation index: https://developer.android.com/reference/llms.txt

# ExposedDropdownMenuDefaults

Artifact: [androidx.compose.material3:material3](https://developer.android.com/jetpack/androidx/releases/compose-material3.md.txt) [View Source](https://cs.android.com/search?q=file:androidx/compose/material3/ExposedDropdownMenu.kt+class:androidx.compose.material3.ExposedDropdownMenuDefaults) Added in [1.0.0](https://developer.android.com/jetpack/androidx/releases/compose-material3.md.txt#1.0.0) Common/AllAndroid/JVM
- Cmn

  ```
  object ExposedDropdownMenuDefaults
  ```

*** ** * ** ***

Contains default values used by Exposed Dropdown Menu.

## Summary

| ### Public functions |
|---|---|---|
| `Unit` | `@Composable TrailingIcon(expanded: Boolean, modifier: Modifier)` Default trailing icon for Exposed Dropdown Menu. | Cmn |
| `TextFieldColors` | `@Composable outlinedTextFieldColors( focusedTextColor: Color, unfocusedTextColor: Color, disabledTextColor: Color, errorTextColor: Color, focusedContainerColor: Color, unfocusedContainerColor: Color, disabledContainerColor: Color, errorContainerColor: Color, cursorColor: Color, errorCursorColor: Color, selectionColors: TextSelectionColors, focusedBorderColor: Color, unfocusedBorderColor: Color, disabledBorderColor: Color, errorBorderColor: Color, focusedLeadingIconColor: Color, unfocusedLeadingIconColor: Color, disabledLeadingIconColor: Color, errorLeadingIconColor: Color, focusedTrailingIconColor: Color, unfocusedTrailingIconColor: Color, disabledTrailingIconColor: Color, errorTrailingIconColor: Color, focusedLabelColor: Color, unfocusedLabelColor: Color, disabledLabelColor: Color, errorLabelColor: Color, focusedPlaceholderColor: Color, unfocusedPlaceholderColor: Color, disabledPlaceholderColor: Color, errorPlaceholderColor: Color, focusedPrefixColor: Color, unfocusedPrefixColor: Color, disabledPrefixColor: Color, errorPrefixColor: Color, focusedSuffixColor: Color, unfocusedSuffixColor: Color, disabledSuffixColor: Color, errorSuffixColor: Color )` Creates a `TextFieldColors` that represents the default input text, container, and content colors (including label, placeholder, icons, etc.) used in an `OutlinedTextField` within an `ExposedDropdownMenuBox`. | Cmn |
| `TextFieldColors` | `@Composable textFieldColors( focusedTextColor: Color, unfocusedTextColor: Color, disabledTextColor: Color, errorTextColor: Color, focusedContainerColor: Color, unfocusedContainerColor: Color, disabledContainerColor: Color, errorContainerColor: Color, cursorColor: Color, errorCursorColor: Color, selectionColors: TextSelectionColors, focusedIndicatorColor: Color, unfocusedIndicatorColor: Color, disabledIndicatorColor: Color, errorIndicatorColor: Color, focusedLeadingIconColor: Color, unfocusedLeadingIconColor: Color, disabledLeadingIconColor: Color, errorLeadingIconColor: Color, focusedTrailingIconColor: Color, unfocusedTrailingIconColor: Color, disabledTrailingIconColor: Color, errorTrailingIconColor: Color, focusedLabelColor: Color, unfocusedLabelColor: Color, disabledLabelColor: Color, errorLabelColor: Color, focusedPlaceholderColor: Color, unfocusedPlaceholderColor: Color, disabledPlaceholderColor: Color, errorPlaceholderColor: Color, focusedPrefixColor: Color, unfocusedPrefixColor: Color, disabledPrefixColor: Color, errorPrefixColor: Color, focusedSuffixColor: Color, unfocusedSuffixColor: Color, disabledSuffixColor: Color, errorSuffixColor: Color )` Creates a `TextFieldColors` that represents the default input text, container, and content colors (including label, placeholder, icons, etc.) used in a `TextField` within an `ExposedDropdownMenuBox`. | Cmn |

| ### Public properties |
|---|---|---|
| `PaddingValues` | `ItemContentPadding` Padding for `DropdownMenuItem`s within `ExposedDropdownMenuBoxScope.ExposedDropdownMenu` to align them properly with `TextField` components. | Cmn |

## Public functions

### TrailingIcon

Cmn Added in [1.3.0](https://developer.android.com/jetpack/androidx/releases/compose-material3.md.txt#1.3.0)

```
@Composable
fun TrailingIcon(expanded: Boolean, modifier: Modifier = Modifier): Unit
```

Default trailing icon for Exposed Dropdown Menu.

| Parameters |
|---|---|
| `expanded: Boolean` | whether the menu is expanded or not. Affects the appearance of the icon. |
| `modifier: Modifier = Modifier` | the `Modifier` to be applied to this icon |

### outlinedTextFieldColors

Cmn Added in [1.4.0](https://developer.android.com/jetpack/androidx/releases/compose-material3.md.txt#1.4.0)

```
@Composable
fun outlinedTextFieldColors(
    focusedTextColor: Color = OutlinedAutocompleteTokens.FocusInputTextColor.value,
    unfocusedTextColor: Color = OutlinedAutocompleteTokens.InputTextColor.value,
    disabledTextColor: Color = OutlinedAutocompleteTokens.DisabledInputTextColor.value.copy(
                alpha = OutlinedAutocompleteTokens.DisabledInputTextOpacity
            ),
    errorTextColor: Color = OutlinedAutocompleteTokens.ErrorInputTextColor.value,
    focusedContainerColor: Color = Color.Transparent,
    unfocusedContainerColor: Color = Color.Transparent,
    disabledContainerColor: Color = Color.Transparent,
    errorContainerColor: Color = Color.Transparent,
    cursorColor: Color = OutlinedAutocompleteTokens.CaretColor.value,
    errorCursorColor: Color = OutlinedAutocompleteTokens.ErrorFocusCaretColor.value,
    selectionColors: TextSelectionColors = LocalTextSelectionColors.current,
    focusedBorderColor: Color = OutlinedAutocompleteTokens.FocusOutlineColor.value,
    unfocusedBorderColor: Color = OutlinedAutocompleteTokens.OutlineColor.value,
    disabledBorderColor: Color = OutlinedAutocompleteTokens.DisabledOutlineColor.value.copy(
                alpha = OutlinedAutocompleteTokens.DisabledOutlineOpacity
            ),
    errorBorderColor: Color = OutlinedAutocompleteTokens.ErrorOutlineColor.value,
    focusedLeadingIconColor: Color = OutlinedAutocompleteTokens.FocusLeadingIconColor.value,
    unfocusedLeadingIconColor: Color = OutlinedAutocompleteTokens.LeadingIconColor.value,
    disabledLeadingIconColor: Color = OutlinedAutocompleteTokens.DisabledLeadingIconColor.value.copy(
                alpha = OutlinedAutocompleteTokens.DisabledLeadingIconOpacity
            ),
    errorLeadingIconColor: Color = OutlinedAutocompleteTokens.ErrorLeadingIconColor.value,
    focusedTrailingIconColor: Color = OutlinedAutocompleteTokens.FocusTrailingIconColor.value,
    unfocusedTrailingIconColor: Color = OutlinedAutocompleteTokens.TrailingIconColor.value,
    disabledTrailingIconColor: Color = OutlinedAutocompleteTokens.DisabledTrailingIconColor.value.copy(
                alpha = OutlinedAutocompleteTokens.DisabledTrailingIconOpacity
            ),
    errorTrailingIconColor: Color = OutlinedAutocompleteTokens.ErrorTrailingIconColor.value,
    focusedLabelColor: Color = OutlinedAutocompleteTokens.FocusLabelTextColor.value,
    unfocusedLabelColor: Color = OutlinedAutocompleteTokens.LabelTextColor.value,
    disabledLabelColor: Color = OutlinedAutocompleteTokens.DisabledLabelTextColor.value.copy(
                alpha = OutlinedAutocompleteTokens.DisabledLabelTextOpacity
            ),
    errorLabelColor: Color = OutlinedAutocompleteTokens.ErrorLabelTextColor.value,
    focusedPlaceholderColor: Color = OutlinedAutocompleteTokens.SupportingTextColor.value,
    unfocusedPlaceholderColor: Color = OutlinedAutocompleteTokens.SupportingTextColor.value,
    disabledPlaceholderColor: Color = OutlinedAutocompleteTokens.DisabledSupportingTextColor.value.copy(
                alpha = OutlinedAutocompleteTokens.DisabledSupportingTextOpacity
            ),
    errorPlaceholderColor: Color = OutlinedAutocompleteTokens.SupportingTextColor.value,
    focusedPrefixColor: Color = OutlinedAutocompleteTokens.SupportingTextColor.value,
    unfocusedPrefixColor: Color = OutlinedAutocompleteTokens.SupportingTextColor.value,
    disabledPrefixColor: Color = OutlinedAutocompleteTokens.DisabledSupportingTextColor.value.copy(
                alpha = OutlinedAutocompleteTokens.DisabledSupportingTextOpacity
            ),
    errorPrefixColor: Color = OutlinedAutocompleteTokens.SupportingTextColor.value,
    focusedSuffixColor: Color = OutlinedAutocompleteTokens.SupportingTextColor.value,
    unfocusedSuffixColor: Color = OutlinedAutocompleteTokens.SupportingTextColor.value,
    disabledSuffixColor: Color = OutlinedAutocompleteTokens.DisabledSupportingTextColor.value.copy(
                alpha = OutlinedAutocompleteTokens.DisabledSupportingTextOpacity
            ),
    errorSuffixColor: Color = OutlinedAutocompleteTokens.SupportingTextColor.value
): TextFieldColors
```

Creates a `TextFieldColors` that represents the default input text, container, and content colors (including label, placeholder, icons, etc.) used in an `OutlinedTextField` within an `ExposedDropdownMenuBox`.

| Parameters |
|---|---|
| `focusedTextColor: Color = OutlinedAutocompleteTokens.FocusInputTextColor.value` | the color used for the input text of this text field when focused |
| `unfocusedTextColor: Color = OutlinedAutocompleteTokens.InputTextColor.value` | the color used for the input text of this text field when not focused |
| `disabledTextColor: Color = OutlinedAutocompleteTokens.DisabledInputTextColor.value.copy( alpha = OutlinedAutocompleteTokens.DisabledInputTextOpacity )` | the color used for the input text of this text field when disabled |
| `errorTextColor: Color = OutlinedAutocompleteTokens.ErrorInputTextColor.value` | the color used for the input text of this text field when in error state |
| `focusedContainerColor: Color = Color.Transparent` | the container color for this text field when focused |
| `unfocusedContainerColor: Color = Color.Transparent` | the container color for this text field when not focused |
| `disabledContainerColor: Color = Color.Transparent` | the container color for this text field when disabled |
| `errorContainerColor: Color = Color.Transparent` | the container color for this text field when in error state |
| `cursorColor: Color = OutlinedAutocompleteTokens.CaretColor.value` | the cursor color for this text field |
| `errorCursorColor: Color = OutlinedAutocompleteTokens.ErrorFocusCaretColor.value` | the cursor color for this text field when in error state |
| `selectionColors: TextSelectionColors = LocalTextSelectionColors.current` | the colors used when the input text of this text field is selected |
| `focusedBorderColor: Color = OutlinedAutocompleteTokens.FocusOutlineColor.value` | the border color for this text field when focused |
| `unfocusedBorderColor: Color = OutlinedAutocompleteTokens.OutlineColor.value` | the border color for this text field when not focused |
| `disabledBorderColor: Color = OutlinedAutocompleteTokens.DisabledOutlineColor.value.copy( alpha = OutlinedAutocompleteTokens.DisabledOutlineOpacity )` | the border color for this text field when disabled |
| `errorBorderColor: Color = OutlinedAutocompleteTokens.ErrorOutlineColor.value` | the border color for this text field when in error state |
| `focusedLeadingIconColor: Color = OutlinedAutocompleteTokens.FocusLeadingIconColor.value` | the leading icon color for this text field when focused |
| `unfocusedLeadingIconColor: Color = OutlinedAutocompleteTokens.LeadingIconColor.value` | the leading icon color for this text field when not focused |
| `disabledLeadingIconColor: Color = OutlinedAutocompleteTokens.DisabledLeadingIconColor.value.copy( alpha = OutlinedAutocompleteTokens.DisabledLeadingIconOpacity )` | the leading icon color for this text field when disabled |
| `errorLeadingIconColor: Color = OutlinedAutocompleteTokens.ErrorLeadingIconColor.value` | the leading icon color for this text field when in error state |
| `focusedTrailingIconColor: Color = OutlinedAutocompleteTokens.FocusTrailingIconColor.value` | the trailing icon color for this text field when focused |
| `unfocusedTrailingIconColor: Color = OutlinedAutocompleteTokens.TrailingIconColor.value` | the trailing icon color for this text field when not focused |
| `disabledTrailingIconColor: Color = OutlinedAutocompleteTokens.DisabledTrailingIconColor.value.copy( alpha = OutlinedAutocompleteTokens.DisabledTrailingIconOpacity )` | the trailing icon color for this text field when disabled |
| `errorTrailingIconColor: Color = OutlinedAutocompleteTokens.ErrorTrailingIconColor.value` | the trailing icon color for this text field when in error state |
| `focusedLabelColor: Color = OutlinedAutocompleteTokens.FocusLabelTextColor.value` | the label color for this text field when focused |
| `unfocusedLabelColor: Color = OutlinedAutocompleteTokens.LabelTextColor.value` | the label color for this text field when not focused |
| `disabledLabelColor: Color = OutlinedAutocompleteTokens.DisabledLabelTextColor.value.copy( alpha = OutlinedAutocompleteTokens.DisabledLabelTextOpacity )` | the label color for this text field when disabled |
| `errorLabelColor: Color = OutlinedAutocompleteTokens.ErrorLabelTextColor.value` | the label color for this text field when in error state |
| `focusedPlaceholderColor: Color = OutlinedAutocompleteTokens.SupportingTextColor.value` | the placeholder color for this text field when focused |
| `unfocusedPlaceholderColor: Color = OutlinedAutocompleteTokens.SupportingTextColor.value` | the placeholder color for this text field when not focused |
| `disabledPlaceholderColor: Color = OutlinedAutocompleteTokens.DisabledSupportingTextColor.value.copy( alpha = OutlinedAutocompleteTokens.DisabledSupportingTextOpacity )` | the placeholder color for this text field when disabled |
| `errorPlaceholderColor: Color = OutlinedAutocompleteTokens.SupportingTextColor.value` | the placeholder color for this text field when in error state |
| `focusedPrefixColor: Color = OutlinedAutocompleteTokens.SupportingTextColor.value` | the prefix color for this text field when focused |
| `unfocusedPrefixColor: Color = OutlinedAutocompleteTokens.SupportingTextColor.value` | the prefix color for this text field when not focused |
| `disabledPrefixColor: Color = OutlinedAutocompleteTokens.DisabledSupportingTextColor.value.copy( alpha = OutlinedAutocompleteTokens.DisabledSupportingTextOpacity )` | the prefix color for this text field when disabled |
| `errorPrefixColor: Color = OutlinedAutocompleteTokens.SupportingTextColor.value` | the prefix color for this text field when in error state |
| `focusedSuffixColor: Color = OutlinedAutocompleteTokens.SupportingTextColor.value` | the suffix color for this text field when focused |
| `unfocusedSuffixColor: Color = OutlinedAutocompleteTokens.SupportingTextColor.value` | the suffix color for this text field when not focused |
| `disabledSuffixColor: Color = OutlinedAutocompleteTokens.DisabledSupportingTextColor.value.copy( alpha = OutlinedAutocompleteTokens.DisabledSupportingTextOpacity )` | the suffix color for this text field when disabled |
| `errorSuffixColor: Color = OutlinedAutocompleteTokens.SupportingTextColor.value` | the suffix color for this text field when in error state |

### textFieldColors

Cmn Added in [1.4.0](https://developer.android.com/jetpack/androidx/releases/compose-material3.md.txt#1.4.0)

```
@Composable
fun textFieldColors(
    focusedTextColor: Color = FilledAutocompleteTokens.FocusInputTextColor.value,
    unfocusedTextColor: Color = FilledAutocompleteTokens.InputTextColor.value,
    disabledTextColor: Color = FilledAutocompleteTokens.DisabledInputTextColor.value.copy(
                alpha = FilledAutocompleteTokens.DisabledInputTextOpacity
            ),
    errorTextColor: Color = FilledAutocompleteTokens.ErrorInputTextColor.value,
    focusedContainerColor: Color = FilledAutocompleteTokens.ContainerColor.value,
    unfocusedContainerColor: Color = FilledAutocompleteTokens.ContainerColor.value,
    disabledContainerColor: Color = FilledAutocompleteTokens.ContainerColor.value,
    errorContainerColor: Color = FilledAutocompleteTokens.ContainerColor.value,
    cursorColor: Color = FilledAutocompleteTokens.CaretColor.value,
    errorCursorColor: Color = FilledAutocompleteTokens.ErrorFocusCaretColor.value,
    selectionColors: TextSelectionColors = LocalTextSelectionColors.current,
    focusedIndicatorColor: Color = FilledAutocompleteTokens.FocusActiveIndicatorColor.value,
    unfocusedIndicatorColor: Color = FilledAutocompleteTokens.ActiveIndicatorColor.value,
    disabledIndicatorColor: Color = FilledAutocompleteTokens.DisabledActiveIndicatorColor.value.copy(
                alpha = FilledAutocompleteTokens.DisabledActiveIndicatorOpacity
            ),
    errorIndicatorColor: Color = FilledAutocompleteTokens.ErrorActiveIndicatorColor.value,
    focusedLeadingIconColor: Color = FilledAutocompleteTokens.FocusLeadingIconColor.value,
    unfocusedLeadingIconColor: Color = FilledAutocompleteTokens.LeadingIconColor.value,
    disabledLeadingIconColor: Color = FilledAutocompleteTokens.DisabledLeadingIconColor.value.copy(
                alpha = FilledAutocompleteTokens.DisabledLeadingIconOpacity
            ),
    errorLeadingIconColor: Color = FilledAutocompleteTokens.ErrorLeadingIconColor.value,
    focusedTrailingIconColor: Color = FilledAutocompleteTokens.FocusTrailingIconColor.value,
    unfocusedTrailingIconColor: Color = FilledAutocompleteTokens.TrailingIconColor.value,
    disabledTrailingIconColor: Color = FilledAutocompleteTokens.DisabledTrailingIconColor.value.copy(
                alpha = FilledAutocompleteTokens.DisabledTrailingIconOpacity
            ),
    errorTrailingIconColor: Color = FilledAutocompleteTokens.ErrorTrailingIconColor.value,
    focusedLabelColor: Color = FilledAutocompleteTokens.FocusLabelTextColor.value,
    unfocusedLabelColor: Color = FilledAutocompleteTokens.LabelTextColor.value,
    disabledLabelColor: Color = FilledAutocompleteTokens.DisabledLabelTextColor.value,
    errorLabelColor: Color = FilledAutocompleteTokens.ErrorLabelTextColor.value,
    focusedPlaceholderColor: Color = FilledAutocompleteTokens.SupportingTextColor.value,
    unfocusedPlaceholderColor: Color = FilledAutocompleteTokens.SupportingTextColor.value,
    disabledPlaceholderColor: Color = FilledAutocompleteTokens.DisabledSupportingTextColor.value.copy(
                alpha = FilledAutocompleteTokens.DisabledSupportingTextOpacity
            ),
    errorPlaceholderColor: Color = FilledAutocompleteTokens.SupportingTextColor.value,
    focusedPrefixColor: Color = FilledAutocompleteTokens.SupportingTextColor.value,
    unfocusedPrefixColor: Color = FilledAutocompleteTokens.SupportingTextColor.value,
    disabledPrefixColor: Color = FilledAutocompleteTokens.DisabledSupportingTextColor.value.copy(
                alpha = FilledAutocompleteTokens.DisabledSupportingTextOpacity
            ),
    errorPrefixColor: Color = FilledAutocompleteTokens.SupportingTextColor.value,
    focusedSuffixColor: Color = FilledAutocompleteTokens.SupportingTextColor.value,
    unfocusedSuffixColor: Color = FilledAutocompleteTokens.SupportingTextColor.value,
    disabledSuffixColor: Color = FilledAutocompleteTokens.DisabledSupportingTextColor.value.copy(
                alpha = FilledAutocompleteTokens.DisabledSupportingTextOpacity
            ),
    errorSuffixColor: Color = FilledAutocompleteTokens.SupportingTextColor.value
): TextFieldColors
```

Creates a `TextFieldColors` that represents the default input text, container, and content colors (including label, placeholder, icons, etc.) used in a `TextField` within an `ExposedDropdownMenuBox`.

| Parameters |
|---|---|
| `focusedTextColor: Color = FilledAutocompleteTokens.FocusInputTextColor.value` | the color used for the input text of this text field when focused |
| `unfocusedTextColor: Color = FilledAutocompleteTokens.InputTextColor.value` | the color used for the input text of this text field when not focused |
| `disabledTextColor: Color = FilledAutocompleteTokens.DisabledInputTextColor.value.copy( alpha = FilledAutocompleteTokens.DisabledInputTextOpacity )` | the color used for the input text of this text field when disabled |
| `errorTextColor: Color = FilledAutocompleteTokens.ErrorInputTextColor.value` | the color used for the input text of this text field when in error state |
| `focusedContainerColor: Color = FilledAutocompleteTokens.ContainerColor.value` | the container color for this text field when focused |
| `unfocusedContainerColor: Color = FilledAutocompleteTokens.ContainerColor.value` | the container color for this text field when not focused |
| `disabledContainerColor: Color = FilledAutocompleteTokens.ContainerColor.value` | the container color for this text field when disabled |
| `errorContainerColor: Color = FilledAutocompleteTokens.ContainerColor.value` | the container color for this text field when in error state |
| `cursorColor: Color = FilledAutocompleteTokens.CaretColor.value` | the cursor color for this text field |
| `errorCursorColor: Color = FilledAutocompleteTokens.ErrorFocusCaretColor.value` | the cursor color for this text field when in error state |
| `selectionColors: TextSelectionColors = LocalTextSelectionColors.current` | the colors used when the input text of this text field is selected |
| `focusedIndicatorColor: Color = FilledAutocompleteTokens.FocusActiveIndicatorColor.value` | the indicator color for this text field when focused |
| `unfocusedIndicatorColor: Color = FilledAutocompleteTokens.ActiveIndicatorColor.value` | the indicator color for this text field when not focused |
| `disabledIndicatorColor: Color = FilledAutocompleteTokens.DisabledActiveIndicatorColor.value.copy( alpha = FilledAutocompleteTokens.DisabledActiveIndicatorOpacity )` | the indicator color for this text field when disabled |
| `errorIndicatorColor: Color = FilledAutocompleteTokens.ErrorActiveIndicatorColor.value` | the indicator color for this text field when in error state |
| `focusedLeadingIconColor: Color = FilledAutocompleteTokens.FocusLeadingIconColor.value` | the leading icon color for this text field when focused |
| `unfocusedLeadingIconColor: Color = FilledAutocompleteTokens.LeadingIconColor.value` | the leading icon color for this text field when not focused |
| `disabledLeadingIconColor: Color = FilledAutocompleteTokens.DisabledLeadingIconColor.value.copy( alpha = FilledAutocompleteTokens.DisabledLeadingIconOpacity )` | the leading icon color for this text field when disabled |
| `errorLeadingIconColor: Color = FilledAutocompleteTokens.ErrorLeadingIconColor.value` | the leading icon color for this text field when in error state |
| `focusedTrailingIconColor: Color = FilledAutocompleteTokens.FocusTrailingIconColor.value` | the trailing icon color for this text field when focused |
| `unfocusedTrailingIconColor: Color = FilledAutocompleteTokens.TrailingIconColor.value` | the trailing icon color for this text field when not focused |
| `disabledTrailingIconColor: Color = FilledAutocompleteTokens.DisabledTrailingIconColor.value.copy( alpha = FilledAutocompleteTokens.DisabledTrailingIconOpacity )` | the trailing icon color for this text field when disabled |
| `errorTrailingIconColor: Color = FilledAutocompleteTokens.ErrorTrailingIconColor.value` | the trailing icon color for this text field when in error state |
| `focusedLabelColor: Color = FilledAutocompleteTokens.FocusLabelTextColor.value` | the label color for this text field when focused |
| `unfocusedLabelColor: Color = FilledAutocompleteTokens.LabelTextColor.value` | the label color for this text field when not focused |
| `disabledLabelColor: Color = FilledAutocompleteTokens.DisabledLabelTextColor.value` | the label color for this text field when disabled |
| `errorLabelColor: Color = FilledAutocompleteTokens.ErrorLabelTextColor.value` | the label color for this text field when in error state |
| `focusedPlaceholderColor: Color = FilledAutocompleteTokens.SupportingTextColor.value` | the placeholder color for this text field when focused |
| `unfocusedPlaceholderColor: Color = FilledAutocompleteTokens.SupportingTextColor.value` | the placeholder color for this text field when not focused |
| `disabledPlaceholderColor: Color = FilledAutocompleteTokens.DisabledSupportingTextColor.value.copy( alpha = FilledAutocompleteTokens.DisabledSupportingTextOpacity )` | the placeholder color for this text field when disabled |
| `errorPlaceholderColor: Color = FilledAutocompleteTokens.SupportingTextColor.value` | the placeholder color for this text field when in error state |
| `focusedPrefixColor: Color = FilledAutocompleteTokens.SupportingTextColor.value` | the prefix color for this text field when focused |
| `unfocusedPrefixColor: Color = FilledAutocompleteTokens.SupportingTextColor.value` | the prefix color for this text field when not focused |
| `disabledPrefixColor: Color = FilledAutocompleteTokens.DisabledSupportingTextColor.value.copy( alpha = FilledAutocompleteTokens.DisabledSupportingTextOpacity )` | the prefix color for this text field when disabled |
| `errorPrefixColor: Color = FilledAutocompleteTokens.SupportingTextColor.value` | the prefix color for this text field when in error state |
| `focusedSuffixColor: Color = FilledAutocompleteTokens.SupportingTextColor.value` | the suffix color for this text field when focused |
| `unfocusedSuffixColor: Color = FilledAutocompleteTokens.SupportingTextColor.value` | the suffix color for this text field when not focused |
| `disabledSuffixColor: Color = FilledAutocompleteTokens.DisabledSupportingTextColor.value.copy( alpha = FilledAutocompleteTokens.DisabledSupportingTextOpacity )` | the suffix color for this text field when disabled |
| `errorSuffixColor: Color = FilledAutocompleteTokens.SupportingTextColor.value` | the suffix color for this text field when in error state |

## Public properties

### ItemContentPadding

Cmn Added in [1.0.0](https://developer.android.com/jetpack/androidx/releases/compose-material3.md.txt#1.0.0)

```
val ItemContentPadding: PaddingValues
```

Padding for `DropdownMenuItem`s within `ExposedDropdownMenuBoxScope.ExposedDropdownMenu` to align them properly with `TextField` components.

---

## Assistant

_Thinking:_

All good. One more: `Modifier.weight(1f)` inside `Row` — imported? We used `Modifier.weight` which is an extension in `androidx.compose.foundation.layout` — we imported `Arrangement`, `Column`, `Row`, `Spacer`, `fillMaxSize`, `fillMaxWidth`, `height`, `padding` but not `weight`. In Kotlin, `RowScope.weight` is a member extension of `RowScope` (defined in Row.kt inside `androidx.compose.foundation.layout`), so it's available in the RowScope receiver without extra import — actually `weight` is a `fun Modifier.weight(...)` extension on `RowScope`, declared as member of RowScope interface? In Compose, `RowScope` has `fun Modifier.weight(weight: Float, fill: Boolean = true): Modifier` as an abstract/extension member of the interface, so no import needed when inside RowScope. Yes, standard usage inside Row children works with just `androidx.compose.foundation.layout.*` imports? Many codebases call `Modifier.weight(1f)` inside Row without importing weight explicitly — because it's a member of RowScope interface. Let's verify: `interface RowScope { fun Modifier.weight(...) }` — yes, defined as member extension function in RowScope. Good.

Check `stringArrayResource` import: `androidx.compose.ui.res.stringArrayResource` — correct.

Check `semantics(mergeDescendants = true) { contentDescription = ... }` — `contentDescription` is a `SemanticsPropertyReceiver` extension in `androidx.compose.ui.semantics.contentDescription`, imported. Good. Note `IconButton` already sets `Role.Button` and `onClick` semantics, merging descendants sets contentDescription properly. Good.

Potential issue with `LaunchedEffect(uiState.guardado)` and `onVolver` capturing navController: fine.

Potential issue: `remember(contenedor, plataformas, generos, estados)` — Compose `remember` with 4 keys plus calculation lambda compiles (there are overloads up to 4 keys; actually `remember(vararg keys: Any?, calculation: @DisallowComposableCalls () -> T)` exists). Good.

Now, `TextoError` is in `ui.componentes` package while its name suggests generic; fine.

One thing to verify: The spec says "estado (selector, por defecto Pendiente)" — we set `estados.first()` = "Pendiente" from resources, good.

Also check: "El contenido del formulario se conserva al girar el móvil" — the `expandido` ephemeral dropdown state is in remember (resets on rotation), but that's not form content; selected values are in ViewModel. Good.

Let's check git status/diff to confirm only intended files changed, no builds run.

**Tool: shell**

**Input:**
```json
{
  "command": "git status --short"
}
```

 M app/src/main/java/com/example/gameshelf/ui/navegacion/GameShelfNavHost.kt
 M app/src/main/res/values/strings.xml
?? app/src/main/java/com/example/gameshelf/ui/anadir/
?? app/src/main/java/com/example/gameshelf/ui/componentes/


---

## Assistant

_Thinking:_

Everything as expected. Let's double check the untracked files list.

**Tool: shell**

**Input:**
```json
{
  "command": "git status --short --untracked-files=all"
}
```

 M app/src/main/java/com/example/gameshelf/ui/navegacion/GameShelfNavHost.kt
 M app/src/main/res/values/strings.xml
?? app/src/main/java/com/example/gameshelf/ui/anadir/AnadirJuegoUiState.kt
?? app/src/main/java/com/example/gameshelf/ui/anadir/AnadirJuegoViewModel.kt
?? app/src/main/java/com/example/gameshelf/ui/anadir/PantallaAnadirJuego.kt
?? app/src/main/java/com/example/gameshelf/ui/componentes/SelectorCerrado.kt


---

## Assistant

_Thinking:_

Now summarize in Spanish: what RF/PA covered, files, validation details, how to test, note no builds/commits, suggested 3 commits. Keep clear and concise.

Fase 3 implementada (RF-05). No he ejecutado Gradle ni hecho commits, según `AGENTS.md`.

**Archivos modificados / creados**
- `app/src/main/res/values/strings.xml`: `string-array` únicos (`plataformas`, `generos`, `estados`, con `<item>@string/estado_terminado</item>` para no duplicar «Terminado»), etiquetas, «Selecciona…», «Guardar», descripciones de estrellas y los cuatro mensajes de error del apartado 7.
- `app/src/main/java/com/example/gameshelf/ui/anadir/AnadirJuegoUiState.kt` y `AnadirJuegoViewModel.kt`: estado del formulario y validación; recibe las listas cerradas y el estado por defecto desde los recursos. Añade un flag `guardando` para evitar inserciones duplicadas por doble pulsación.
- `app/src/main/java/com/example/gameshelf/ui/componentes/SelectorCerrado.kt`: desplegable reutilizable (para P-03 y luego P-02), sin valores escritos a mano; incluye `TextoError`.
- `app/src/main/java/com/example/gameshelf/ui/anadir/PantallaAnadirJuego.kt`: P-03 con nombre, tres selectores, estrellas 1..5 sin valor por defecto, errores bajo cada campo y botón Guardar.
- `app/src/main/java/com/example/gameshelf/ui/navegacion/GameShelfNavHost.kt`: ruta `anadir` conectada al ViewModel y a `PantallaAnadirJuego`; `onVolver` vuelve a Biblioteca sin guardar y `onGuardado` solo tras completar la inserción.

**Validaciones (apartado 7)** — sobre el texto sin recortar: `nombre.isNotBlank() && nombre.length in 1..60` → «Escribe el nombre del juego»; plataforma y género distintos de «Selecciona…» y presentes en su `string-array`; estado siempre válido (Pendiente por defecto); valoración `1..5`. El `trim()` se aplica solo al construir el `Videojuego` tras validar. El estado del formulario vive en el ViewModel asociado a la ruta, así que sobrevive al giro del móvil.

**Cobertura y comprobación**
- Cubre **PA-08**, **PA-09**, **PA-10** (RF-05) y contribuye a **PA-24**, **PA-25**, **PA-26**.
- Para probarlo: pulsar «+» en Biblioteca, guardar sin rellenar (cuatro errores), probar nombre con solo espacios o >60 caracteres, rellenar medio formulario y girar el móvil, y finalmente guardar un juego completo y reabrir la app para verificar que persiste.

**Commits sugeridos (a tu cargo, un paso por commit):** (1) `strings.xml`; (2) `AnadirJuegoUiState` + `AnadirJuegoViewModel`; (3) `SelectorCerrado` + `PantallaAnadirJuego` + `GameShelfNavHost`.

---

## User

Quiero revisar y corregir tres aspectos de la implementación de la fase 3:

1. En AnadirJuegoViewModel.kt, controla los posibles errores al insertar el videojuego en Room. Si falla la inserción, restablece el estado guardando para que se pueda volver a intentar y muestra un mensaje comprensible en la pantalla. El texto debe estar en strings.xml.
2. En PantallaAnadirJuego.kt, deshabilita el botón Guardar mientras se está realizando la inserción.
3. En FilaEstrellas, evita llamar a stringResource dentro del bloque semantics. Obtén la descripción accesible antes de entrar en ese bloque

---

## Assistant

_Thinking:_

Let's address the three points carefully.

1. Error control on Room insert in `AnadirJuegoViewModel.kt`:
   - Add `errorInsercion: String?` or Boolean flag + strings.xml resource `error_insercion` ("No se pudo guardar el juego. Inténtalo de nuevo."). Given existing pattern (Boolean error flags + stringResource in screen), use `errorInsercion: Boolean = false` (or `String?` resolved in screen). Following existing pattern: `val errorInsercion: Boolean = false`, string in strings.xml `error_guardar_juego` with comprensible message.
   - Wrap `juegosRepositorio.insertar(listOf(juego))` in `try/catch`, on `Exception` (or `Throwable`? catch `Exception` is standard; Room errors are Exceptions), reset `guardando = false` and set `errorInsercion = true`. On success: `_uiState.update { it.copy(guardando = false, guardado = true) }` (or leave guardando true and guardado true — since dialog popped, doesn't matter, but resetting guardando clean is better). Also clear `errorInsercion` on next `guardar()` attempt or on any field change? Better: clear at start of `guardar()` so when retrying it disappears; and also clear when user edits a field (optional). I'll clear at start of `guardar()` (before validation) and also on each `on...Cambiar/Elegir`? Simplest: clear in `guardar()` at start; if user changes fields, error message stays until retry, acceptable. Could clear on any edit too for nicer UX; let's add a small helper or just include `errorInsercion = false` in each update? That adds repetition. Let's clear at start of `guardar()` and on edits via `_uiState.update { it.copy(..., errorInsercion = false) }` in each handler (5 handlers) — manageable. Actually keeping it simple: clear at start of `guardar()`; no need on edits, but might be confusing if user fixes a field and error still shows. It's an insertion error, not a validation error; retry triggers clear. I'll clear on `guardar()` start only, keeping handlers untouched.
   - Note: `_uiState.update` called from `viewModelScope.launch` (main dispatcher) after suspension; fine.
   - "muestra un mensaje comprensible en la pantalla" — no Snackbar per spec ("No hay Snackbars... errores de validación bajo cada campo"), but this is an insertion error, not validation. Show a visible error text above/below the Guardar button using `TextoError(texto = stringResource(R.string.error_guardar_juego))` or a styled error message. Since spec says no snackbars, inline message is consistent. Add `error_guardar_juego` in strings.xml: "No se pudo guardar el juego. Inténtalo otra vez." That's comprensible and in Spanish.

2. Disable Guardar while inserting: `Button(onClick = onGuardar, enabled = !uiState.guardando, modifier = Modifier.fillMaxWidth())`.

3. `FilaEstrellas`: avoid `stringResource` inside `semantics` block. Currently:
```
modifier = Modifier
    .weight(1f)
    .semantics(mergeDescendants = true) {
        contentDescription = stringResource(R.string.valoracion_estrellas, numero)
    }
```
Fix: compute descriptions before entering semantics, e.g. compute a list of descriptions once before the `Row`:
```
val descripciones = (1..5).map { numero ->
    stringResource(R.string.valoracion_estrellas, numero)
}
```
Then inside forEachIndexed:
```
(1..5).forEach { numero ->
    val descripcion = descripciones[numero - 1]
    IconButton(
        onClick = { onElegir(numero) },
        modifier = Modifier
            .weight(1f)
            .semantics(mergeDescendants = true) {
                contentDescription = descripcion
            }
    ) { ... }
}
```
That's cleaner: `stringResource` called outside `semantics` (composable context), plain String captured inside. We could also call `val descripcion = stringResource(...)` directly inside the forEach before `IconButton` (still outside semantics block). That is minimal and avoids an extra list. Let's do:
```
(1..5).forEach { numero ->
    val descripcion = stringResource(R.string.valoracion_estrellas, numero)
    val seleccionada = numero <= (valoracion ?: 0)
    IconButton(
        onClick = { onElegir(numero) },
        modifier = Modifier
            .weight(1f)
            .semantics(mergeDescendants = true) {
                contentDescription = descripcion
            }
    ) { ... }
}
```
Both call stringResource in composable context, outside semantics. The user specifically said "Obtén la descripción accesible antes de entrar en ese bloque" — this satisfies it directly.

Let's apply the edits.

First strings.xml: add `error_guardar_juego` under P-03 errors.

Aplico las tres correcciones, empezando por el texto del error de inserción en `strings.xml`.

**Tool: edit**

**Input:**
```json
{
  "path": "app/src/main/res/values/strings.xml",
  "oldString": "    <string name=\"error_valoracion\">Elige una valoración</string>\n",
  "newString": "    <string name=\"error_valoracion\">Elige una valoración</string>\n    <string name=\"error_guardar_juego\">No se pudo guardar el juego. Inténtalo otra vez.</string>\n"
}
```

Edited app/src/main/res/values/strings.xml (1 replacement)

---

## Assistant

_Thinking:_

Now AnadirJuegoViewModel.kt edits: add `errorInsercion` to UiState, handle try/catch, clear error on retry, reset guardando.

Let's edit AnadirJuegoUiState.kt first.

**Tool: edit**

**Input:**
```json
{
  "path": "app/src/main/java/com/example/gameshelf/ui/anadir/AnadirJuegoUiState.kt",
  "oldString": "    val errorValoracion: Boolean = false,\n    val guardando: Boolean = false,\n    val guardado: Boolean = false",
  "newString": "    val errorValoracion: Boolean = false,\n    val errorInsercion: Boolean = false,\n    val guardando: Boolean = false,\n    val guardado: Boolean = false"
}
```

Edited app/src/main/java/com/example/gameshelf/ui/anadir/AnadirJuegoUiState.kt (1 replacement)

---

## Assistant

**Tool: edit**

**Input:**
```json
{
  "path": "app/src/main/java/com/example/gameshelf/ui/anadir/AnadirJuegoViewModel.kt",
  "oldString": "        val actual = _uiState.value\n        if (actual.guardando || actual.guardado) return\n\n        val nombreValido = actual.nombre.isNotBlank() && actual.nombre.length in 1..60",
  "newString": "        val actual = _uiState.value\n        if (actual.guardando || actual.guardado) return\n        _uiState.update { it.copy(errorInsercion = false) }\n\n        val nombreValido = actual.nombre.isNotBlank() && actual.nombre.length in 1..60"
}
```

Edited app/src/main/java/com/example/gameshelf/ui/anadir/AnadirJuegoViewModel.kt (1 replacement)

---

## Assistant

**Tool: edit**

**Input:**
```json
{
  "path": "app/src/main/java/com/example/gameshelf/ui/anadir/AnadirJuegoViewModel.kt",
  "oldString": "        _uiState.update { it.copy(guardando = true) }\n        viewModelScope.launch {\n            // La operación suspendida de Room se ejecuta fuera del hilo principal.\n            juegosRepositorio.insertar(listOf(juego))\n            _uiState.update { it.copy(guardado = true) }\n        }",
  "newString": "        _uiState.update { it.copy(guardando = true) }\n        viewModelScope.launch {\n            try {\n                // La operación suspendida de Room se ejecuta fuera del hilo principal.\n                juegosRepositorio.insertar(listOf(juego))\n                _uiState.update { it.copy(guardando = false, guardado = true) }\n            } catch (error: Exception) {\n                // Si falla la inserción, se permite reintentar y se avisa en la pantalla.\n                _uiState.update { it.copy(guardando = false, errorInsercion = true) }\n            }\n        }"
}
```

Edited app/src/main/java/com/example/gameshelf/ui/anadir/AnadirJuegoViewModel.kt (1 replacement)

---

## Assistant

_Thinking:_

Now PantallaAnadirJuego.kt:
- Add error message above Guardar button when `uiState.errorInsercion`.
- Disable Guardar while `uiState.guardando`.
- Fix FilaEstrellas to get description outside semantics block.

Let's do targeted edits.

**Tool: edit**

**Input:**
```json
{
  "path": "app/src/main/java/com/example/gameshelf/ui/anadir/PantallaAnadirJuego.kt",
  "oldString": "            Button(\n                onClick = onGuardar,\n                modifier = Modifier.fillMaxWidth()\n            ) {\n                Text(text = stringResource(R.string.guardar))\n            }",
  "newString": "            if (uiState.errorInsercion) {\n                TextoError(texto = stringResource(R.string.error_guardar_juego))\n            }\n\n            Button(\n                onClick = onGuardar,\n                enabled = !uiState.guardando,\n                modifier = Modifier.fillMaxWidth()\n            ) {\n                Text(text = stringResource(R.string.guardar))\n            }"
}
```

Edited app/src/main/java/com/example/gameshelf/ui/anadir/PantallaAnadirJuego.kt (1 replacement)

---

## Assistant

**Tool: edit**

**Input:**
```json
{
  "path": "app/src/main/java/com/example/gameshelf/ui/anadir/PantallaAnadirJuego.kt",
  "oldString": "        (1..5).forEach { numero ->\n            val seleccionada = numero <= (valoracion ?: 0)\n            IconButton(\n                onClick = { onElegir(numero) },\n                modifier = Modifier\n                    .weight(1f)\n                    .semantics(mergeDescendants = true) {\n                        contentDescription = stringResource(R.string.valoracion_estrellas, numero)\n                    }\n            ) {",
  "newString": "        (1..5).forEach { numero ->\n            val descripcion = stringResource(R.string.valoracion_estrellas, numero)\n            val seleccionada = numero <= (valoracion ?: 0)\n            IconButton(\n                onClick = { onElegir(numero) },\n                modifier = Modifier\n                    .weight(1f)\n                    .semantics(mergeDescendants = true) {\n                        contentDescription = descripcion\n                    }\n            ) {"
}
```

Edited app/src/main/java/com/example/gameshelf/ui/anadir/PantallaAnadirJuego.kt (1 replacement)

---

## Assistant

_Thinking:_

Let's review the resulting files for correctness.

**Tool: read**

**Input:**
```json
{
  "path": "app/src/main/java/com/example/gameshelf/ui/anadir/AnadirJuegoViewModel.kt"
}
```

Read file app/src/main/java/com/example/gameshelf/ui/anadir/AnadirJuegoViewModel.kt, lines 1-121
1: package com.example.gameshelf.ui.anadir
2: 
3: import androidx.lifecycle.ViewModel
4: import androidx.lifecycle.ViewModelProvider
5: import androidx.lifecycle.viewModelScope
6: import com.example.gameshelf.data.JuegosRepositorio
7: import com.example.gameshelf.data.Videojuego
8: import kotlinx.coroutines.flow.MutableStateFlow
9: import kotlinx.coroutines.flow.StateFlow
10: import kotlinx.coroutines.flow.asStateFlow
11: import kotlinx.coroutines.flow.update
12: import kotlinx.coroutines.launch
13: 
14: /**
15:  * Lógica del alta de videojuegos (P-03, RF-05).
16:  *
17:  * Las listas cerradas y el estado por defecto llegan de strings.xml a través
18:  * de la factoría; así el código no repite ninguno de sus valores.
19:  */
20: class AnadirJuegoViewModel(
21:     private val juegosRepositorio: JuegosRepositorio,
22:     private val plataformas: List<String>,
23:     private val generos: List<String>,
24:     estadoPorDefecto: String
25: ) : ViewModel() {
26: 
27:     private val _uiState = MutableStateFlow(AnadirJuegoUiState(estado = estadoPorDefecto))
28:     val uiState: StateFlow<AnadirJuegoUiState> = _uiState.asStateFlow()
29: 
30:     fun onNombreCambiar(nombre: String) {
31:         _uiState.update { it.copy(nombre = nombre, errorNombre = false) }
32:     }
33: 
34:     fun onPlataformaElegir(plataforma: String?) {
35:         _uiState.update { it.copy(plataforma = plataforma, errorPlataforma = false) }
36:     }
37: 
38:     fun onGeneroElegir(genero: String?) {
39:         _uiState.update { it.copy(genero = genero, errorGenero = false) }
40:     }
41: 
42:     fun onEstadoElegir(estado: String) {
43:         _uiState.update { it.copy(estado = estado) }
44:     }
45: 
46:     fun onValoracionElegir(valoracion: Int) {
47:         _uiState.update { it.copy(valoracion = valoracion, errorValoracion = false) }
48:     }
49: 
50:     /**
51:      * Aplica las validaciones del apartado 7 y, si pasan, inserta el juego.
52:      * La longitud del nombre se comprueba sobre el texto sin recortar (1..60)
53:      * junto con la regla de que no esté en blanco; el recorte se aplica solo
54:      * al guardar, para no almacenar espacios sobrantes.
55:      */
56:     fun guardar() {
57:         val actual = _uiState.value
58:         if (actual.guardando || actual.guardado) return
59:         _uiState.update { it.copy(errorInsercion = false) }
60: 
61:         val nombreValido = actual.nombre.isNotBlank() && actual.nombre.length in 1..60
62:         val plataformaValida = actual.plataforma != null && actual.plataforma in plataformas
63:         val generoValido = actual.genero != null && actual.genero in generos
64:         val valoracionValida = actual.valoracion != null && actual.valoracion in 1..5
65: 
66:         val hayErrores = !nombreValido || !plataformaValida || !generoValido || !valoracionValida
67:         _uiState.update {
68:             it.copy(
69:                 errorNombre = !nombreValido,
70:                 errorPlataforma = !plataformaValida,
71:                 errorGenero = !generoValido,
72:                 errorValoracion = !valoracionValida
73:             )
74:         }
75:         if (hayErrores) return
76: 
77:         val juego = Videojuego(
78:             nombre = actual.nombre.trim(),
79:             plataforma = actual.plataforma!!,
80:             genero = actual.genero!!,
81:             estado = actual.estado,
82:             valoracion = actual.valoracion!!
83:         )
84:         _uiState.update { it.copy(guardando = true) }
85:         viewModelScope.launch {
86:             try {
87:                 // La operación suspendida de Room se ejecuta fuera del hilo principal.
88:                 juegosRepositorio.insertar(listOf(juego))
89:                 _uiState.update { it.copy(guardando = false, guardado = true) }
90:             } catch (error: Exception) {
91:                 // Si falla la inserción, se permite reintentar y se avisa en la pantalla.
92:                 _uiState.update { it.copy(guardando = false, errorInsercion = true) }
93:             }
94:         }
95:     }
96: }
97: 
98: /**
99:  * Factoría del [AnadirJuegoViewModel]: entrega el repositorio y las listas
100:  * cerradas leídas de los recursos, que Android no puede inyectar por su cuenta.
101:  */
102: class AnadirJuegoViewModelFactory(
103:     private val juegosRepositorio: JuegosRepositorio,
104:     private val plataformas: List<String>,
105:     private val generos: List<String>,
106:     private val estadoPorDefecto: String
107: ) : ViewModelProvider.Factory {
108: 
109:     @Suppress("UNCHECKED_CAST")
110:     override fun <T : ViewModel> create(modelClass: Class<T>): T {
111:         if (modelClass.isAssignableFrom(AnadirJuegoViewModel::class.java)) {
112:             return AnadirJuegoViewModel(
113:                 juegosRepositorio,
114:                 plataformas,
115:                 generos,
116:                 estadoPorDefecto
117:             ) as T
118:         }
119:         throw IllegalArgumentException("ViewModel desconocido: ${modelClass.name}")
120:     }
121: }

**Tool: read**

**Input:**
```json
{
  "path": "app/src/main/java/com/example/gameshelf/ui/anadir/PantallaAnadirJuego.kt"
}
```

Read file app/src/main/java/com/example/gameshelf/ui/anadir/PantallaAnadirJuego.kt, lines 1-201
1: package com.example.gameshelf.ui.anadir
2: 
3: import androidx.compose.foundation.layout.Arrangement
4: import androidx.compose.foundation.layout.Column
5: import androidx.compose.foundation.layout.Row
6: import androidx.compose.foundation.layout.Spacer
7: import androidx.compose.foundation.layout.fillMaxSize
8: import androidx.compose.foundation.layout.fillMaxWidth
9: import androidx.compose.foundation.layout.height
10: import androidx.compose.foundation.layout.padding
11: import androidx.compose.foundation.text.KeyboardOptions
12: import androidx.compose.foundation.rememberScrollState
13: import androidx.compose.foundation.verticalScroll
14: import androidx.compose.material3.Button
15: import androidx.compose.material3.ExperimentalMaterial3Api
16: import androidx.compose.material3.Icon
17: import androidx.compose.material3.IconButton
18: import androidx.compose.material3.MaterialTheme
19: import androidx.compose.material3.OutlinedTextField
20: import androidx.compose.material3.Scaffold
21: import androidx.compose.material3.Text
22: import androidx.compose.material3.TopAppBar
23: import androidx.compose.runtime.Composable
24: import androidx.compose.runtime.LaunchedEffect
25: import androidx.compose.ui.Alignment
26: import androidx.compose.ui.Modifier
27: import androidx.compose.ui.graphics.vector.ImageVector
28: import androidx.compose.ui.res.stringArrayResource
29: import androidx.compose.ui.res.stringResource
30: import androidx.compose.ui.res.vectorResource
31: import androidx.compose.ui.semantics.contentDescription
32: import androidx.compose.ui.semantics.semantics
33: import androidx.compose.ui.text.input.ImeAction
34: import androidx.compose.ui.unit.dp
35: import com.example.gameshelf.R
36: import com.example.gameshelf.ui.componentes.SelectorCerrado
37: import com.example.gameshelf.ui.componentes.TextoError
38: 
39: /**
40:  * P-03: formulario de alta de videojuegos (RF-05).
41:  *
42:  * La pantalla solo lee el estado que recibe y envía acciones al ViewModel;
43:  * el contenido del formulario no se guarda en remember, sino en el UiState.
44:  */
45: @OptIn(ExperimentalMaterial3Api::class)
46: @Composable
47: fun PantallaAnadirJuego(
48:     uiState: AnadirJuegoUiState,
49:     onNombreCambiar: (String) -> Unit,
50:     onPlataformaElegir: (String?) -> Unit,
51:     onGeneroElegir: (String?) -> Unit,
52:     onEstadoElegir: (String) -> Unit,
53:     onValoracionElegir: (Int) -> Unit,
54:     onGuardar: () -> Unit,
55:     onVolver: () -> Unit,
56:     modifier: Modifier = Modifier
57: ) {
58:     val plataformas = stringArrayResource(R.array.plataformas).toList()
59:     val generos = stringArrayResource(R.array.generos).toList()
60:     val estados = stringArrayResource(R.array.estados).toList()
61:     val selecciona = stringResource(R.string.selecciona)
62: 
63:     // Vuelve a Biblioteca solo cuando la inserción en Room ha terminado.
64:     LaunchedEffect(uiState.guardado) {
65:         if (uiState.guardado) onVolver()
66:     }
67: 
68:     Scaffold(
69:         modifier = modifier.fillMaxSize(),
70:         topBar = {
71:             TopAppBar(
72:                 title = { Text(text = stringResource(R.string.anadir_juego)) },
73:                 navigationIcon = {
74:                     IconButton(onClick = onVolver) {
75:                         Icon(
76:                             imageVector = ImageVector.vectorResource(R.drawable.ic_atras),
77:                             contentDescription = stringResource(R.string.volver)
78:                         )
79:                     }
80:                 }
81:             )
82:         }
83:     ) { innerPadding ->
84:         Column(
85:             modifier = Modifier
86:                 .padding(innerPadding)
87:                 .fillMaxSize()
88:                 .verticalScroll(rememberScrollState())
89:                 .padding(horizontal = 16.dp, vertical = 8.dp),
90:             verticalArrangement = Arrangement.spacedBy(12.dp)
91:         ) {
92:             Column(modifier = Modifier.fillMaxWidth()) {
93:                 OutlinedTextField(
94:                     value = uiState.nombre,
95:                     onValueChange = onNombreCambiar,
96:                     label = { Text(text = stringResource(R.string.campo_nombre_juego)) },
97:                     singleLine = true,
98:                     isError = uiState.errorNombre,
99:                     keyboardOptions = KeyboardOptions(imeAction = ImeAction.Next),
100:                     modifier = Modifier.fillMaxWidth()
101:                 )
102:                 if (uiState.errorNombre) {
103:                     TextoError(texto = stringResource(R.string.error_nombre_juego))
104:                 }
105:             }
106: 
107:             SelectorCerrado(
108:                 etiqueta = stringResource(R.string.campo_plataforma),
109:                 valor = uiState.plataforma,
110:                 opciones = plataformas,
111:                 textoSelecciona = selecciona,
112:                 error = stringResource(R.string.error_plataforma).takeIf { uiState.errorPlataforma },
113:                 onElegir = onPlataformaElegir
114:             )
115: 
116:             SelectorCerrado(
117:                 etiqueta = stringResource(R.string.campo_genero),
118:                 valor = uiState.genero,
119:                 opciones = generos,
120:                 textoSelecciona = selecciona,
121:                 error = stringResource(R.string.error_genero).takeIf { uiState.errorGenero },
122:                 onElegir = onGeneroElegir
123:             )
124: 
125:             SelectorCerrado(
126:                 etiqueta = stringResource(R.string.campo_estado),
127:                 valor = uiState.estado,
128:                 opciones = estados,
129:                 textoSelecciona = selecciona,
130:                 permitirVacio = false,
131:                 error = null,
132:                 onElegir = { opcion -> opcion?.let(onEstadoElegir) }
133:             )
134: 
135:             Column(modifier = Modifier.fillMaxWidth()) {
136:                 Text(
137:                     text = stringResource(R.string.campo_valoracion),
138:                     style = MaterialTheme.typography.bodyLarge
139:                 )
140:                 Spacer(modifier = Modifier.height(8.dp))
141:                 FilaEstrellas(
142:                     valoracion = uiState.valoracion,
143:                     onElegir = onValoracionElegir
144:                 )
145:                 if (uiState.errorValoracion) {
146:                     TextoError(texto = stringResource(R.string.error_valoracion))
147:                 }
148:             }
149: 
150:             if (uiState.errorInsercion) {
151:                 TextoError(texto = stringResource(R.string.error_guardar_juego))
152:             }
153: 
154:             Button(
155:                 onClick = onGuardar,
156:                 enabled = !uiState.guardando,
157:                 modifier = Modifier.fillMaxWidth()
158:             ) {
159:                 Text(text = stringResource(R.string.guardar))
160:             }
161:         }
162:     }
163: }
164: 
165: /** Selector de 1 a 5 estrellas sin valor por defecto. */
166: @Composable
167: private fun FilaEstrellas(
168:     valoracion: Int?,
169:     onElegir: (Int) -> Unit,
170:     modifier: Modifier = Modifier
171: ) {
172:     val estrella = stringResource(R.string.estrella)
173:     Row(
174:         modifier = modifier.fillMaxWidth(),
175:         horizontalArrangement = Arrangement.spacedBy(8.dp),
176:         verticalAlignment = Alignment.CenterVertically
177:     ) {
178:         (1..5).forEach { numero ->
179:             val descripcion = stringResource(R.string.valoracion_estrellas, numero)
180:             val seleccionada = numero <= (valoracion ?: 0)
181:             IconButton(
182:                 onClick = { onElegir(numero) },
183:                 modifier = Modifier
184:                     .weight(1f)
185:                     .semantics(mergeDescendants = true) {
186:                         contentDescription = descripcion
187:                     }
188:             ) {
189:                 Text(
190:                     text = estrella,
191:                     style = MaterialTheme.typography.headlineMedium,
192:                     color = if (seleccionada) {
193:                         MaterialTheme.colorScheme.primary
194:                     } else {
195:                         MaterialTheme.colorScheme.onSurface.copy(alpha = 0.3f)
196:                     }
197:                 )
198:             }
199:         }
200:     }
201: }

---

## Assistant

_Thinking:_

Everything looks consistent. One nuance: `catch (error: Exception)` — unused variable `error` may trigger a Kotlin warning ("Variable 'error' is never used")? In Kotlin, catch parameter unused is not a compile error, only a warning from IDE/lint possibly. Better to use `catch (_: Exception)`? Kotlin supports `catch (_: Exception)`? Since Kotlin 1.1 underscore for unused lambda params, but catch parameters? I think `catch (e: Exception)` unused is fine; no warning from kotlinc by default (only IDE inspection). Actually Kotlin compiler doesn't warn on unused catch parameters. It's fine. Could also log it, but no logging dependency needed (`Log.e` from android.util is available) — but spec doesn't require logging; keep simple.

Another nuance: on insertion failure, `guardando = false` and `errorInsercion = true`; on next `guardar()` call, `errorInsercion` cleared at start. Good.

Also: `Button(enabled = !uiState.guardando)` — while inserting disabled; if error occurs, re-enabled. Good.

Check also we should make sure `TextoError` placement is visible; it's above the button in the scrollable column. Good.

Now final response in Spanish, concise, listing the three fixes and files, noting no builds/commits, PA coverage remains.

Tres correcciones aplicadas:

1. **Control de errores en la inserción** (`AnadirJuegoViewModel.kt`, `AnadirJuegoUiState.kt`, `strings.xml`):
   - `guardar()` envuelve `juegosRepositorio.insertar(...)` en `try/catch`. Si falla, restablece `guardando = false` y activa `errorInsercion = true` para poder reintentar; también limpia ese indicador al iniciar un nuevo intento.
   - Nuevo recurso `error_guardar_juego`: «No se pudo guardar el juego. Inténtalo otra vez.», mostrado en `PantallaAnadirJuego` sobre el botón Guardar con `TextoError` (sin Snackbar, coherente con la especificación).

2. **Botón Guardar deshabilitado durante la inserción** (`PantallaAnadirJuego.kt`): `enabled = !uiState.guardando`, junto con la protección `guardando` ya existente en el ViewModel frente a dobles pulsaciones.

3. **Descripción accesible fuera de `semantics`** (`FilaEstrellas` en `PantallaAnadirJuego.kt`): se calcula `val descripcion = stringResource(R.string.valoracion_estrellas, numero)` antes de `IconButton` y el bloque `semantics` solo asigna `contentDescription = descripcion`.

Sigue cubriendo **PA-08, PA-09, PA-10** (RF-05) y **PA-24, PA-25, PA-26**. No he ejecutado builds ni hecho commits.

---

## User

Implementalo

---

## Assistant

_Thinking:_

The user says "Implementalo" — but we already implemented the three corrections in the previous turn. Let's check git status/diff to confirm the current state matches what we described, in case there's something missing. Possibly the user wants us to implement something else? Context: previous message was "Quiero revisar y corregir tres aspectos..." and we applied them, then user says "Implementalo". It might be a redundant confirmation, or they think we only proposed? We should verify the files contain the three corrections and confirm they are already implemented, rather than duplicating changes.

Let's check git diff for the three aspects quickly.

**Tool: shell**

**Input:**
```json
{
  "command": "git status --short --untracked-files=all"
}
```

 A app/src/main/java/com/example/gameshelf/ui/anadir/AnadirJuegoUiState.kt
 A app/src/main/java/com/example/gameshelf/ui/anadir/AnadirJuegoViewModel.kt
 A app/src/main/java/com/example/gameshelf/ui/anadir/PantallaAnadirJuego.kt
 A app/src/main/java/com/example/gameshelf/ui/componentes/SelectorCerrado.kt
 M app/src/main/java/com/example/gameshelf/ui/navegacion/GameShelfNavHost.kt
 M app/src/main/res/values/strings.xml
?? diff-fase3-completo.txt


---

## Assistant

_Thinking:_

Interesting! Files are staged (`A `, `M `) now — the user apparently staged them themselves, and there's an untracked `diff-fase3-completo.txt`. Treat unfamiliar file as user work; do not delete/overwrite. Let's inspect the staged files to verify our three corrections are present (maybe user staged before our last edits? Staged `A` means they staged at some point; working tree matches index? `A ` with no second-column letter means working tree == index, so our last edits are included in the staged version — meaning user staged after our edits, or git add was run by harness/user after). Let's verify by grepping the three key patterns.

**Tool: grep**

**Input:**
```json
{
  "pattern": "errorInsercion|error_guardar_juego|catch|enabled =|descripcion =",
  "path": "app/src/main"
}
```

Found 9 matches
C:\codigoPMDM\tema2\GameShelf\app\src\main\res\values\strings.xml:
  Line 29:     <string name="error_guardar_juego">No se pudo guardar el juego. Inténtalo otra vez.</string>


C:\codigoPMDM\tema2\GameShelf\app\src\main\java\com\example\gameshelf\ui\anadir\PantallaAnadirJuego.kt:
  Line 150:             if (uiState.errorInsercion) {

  Line 151:                 TextoError(texto = stringResource(R.string.error_guardar_juego))

  Line 156:                 enabled = !uiState.guardando,

  Line 179:             val descripcion = stringResource(R.string.valoracion_estrellas, numero)


C:\codigoPMDM\tema2\GameShelf\app\src\main\java\com\example\gameshelf\ui\anadir\AnadirJuegoViewModel.kt:
  Line 59:         _uiState.update { it.copy(errorInsercion = false) }

  Line 90:             } catch (error: Exception) {

  Line 92:                 _uiState.update { it.copy(guardando = false, errorInsercion = true) }


C:\codigoPMDM\tema2\GameShelf\app\src\main\java\com\example\gameshelf\ui\anadir\AnadirJuegoUiState.kt:
  Line 19:     val errorInsercion: Boolean = false,


---

## Assistant

_Thinking:_

Everything is already implemented. Also there's `diff-fase3-completo.txt` untracked (user work) — don't touch. We should reply that the three corrections are already applied in the working tree (and staged), list exact files/lines, and note no builds/commits were run, and ask if they meant something else (maybe they wanted a commit? But AGENTS.md says no commits by us). Keep concise.

Let's also check `git diff --cached --stat` to confirm staged content matches working tree (no unstaged changes).

**Tool: shell**

**Input:**
```json
{
  "command": "git diff --stat && git diff --cached --stat"
}
```

En l�nea: 1 Car�cter: 17
+ git diff --stat && git diff --cached --stat
+                 ~~
El token '&&' no es un separador de instrucciones v�lido en esta versi�n.
    + CategoryInfo          : ParserError: (:) [], ParentContainsErrorRecordException
    + FullyQualifiedErrorId : InvalidEndOfLine
 

Exit code: 1

---

## Assistant

**Tool: shell**

**Input:**
```json
{
  "command": "git diff --stat"
}
```

warning: in the working copy of 'app/src/main/java/com/example/gameshelf/ui/navegacion/GameShelfNavHost.kt', LF will be replaced by CRLF the next time Git touches it
warning: in the working copy of 'app/src/main/res/values/strings.xml', LF will be replaced by CRLF the next time Git touches it
warning: in the working copy of 'app/src/main/java/com/example/gameshelf/ui/anadir/AnadirJuegoUiState.kt', LF will be replaced by CRLF the next time Git touches it
warning: in the working copy of 'app/src/main/java/com/example/gameshelf/ui/anadir/AnadirJuegoViewModel.kt', LF will be replaced by CRLF the next time Git touches it
warning: in the working copy of 'app/src/main/java/com/example/gameshelf/ui/anadir/PantallaAnadirJuego.kt', LF will be replaced by CRLF the next time Git touches it
warning: in the working copy of 'app/src/main/java/com/example/gameshelf/ui/componentes/SelectorCerrado.kt', LF will be replaced by CRLF the next time Git touches it
 .../gameshelf/ui/anadir/AnadirJuegoUiState.kt      |  22 +++
 .../gameshelf/ui/anadir/AnadirJuegoViewModel.kt    | 121 +++++++++++++
 .../gameshelf/ui/anadir/PantallaAnadirJuego.kt     | 201 +++++++++++++++++++++
 .../gameshelf/ui/componentes/SelectorCerrado.kt    |  96 ++++++++++
 .../gameshelf/ui/navegacion/GameShelfNavHost.kt    |  30 ++-
 app/src/main/res/values/strings.xml                |  42 ++++-
 6 files changed, 509 insertions(+), 3 deletions(-)


---

## Assistant

_Thinking:_

Whoa: `git diff --stat` (unstaged) shows all files as changed — meaning they are staged as empty/older versions? Wait `git status --short` showed `A ` (added in index) and `M ` (modified in index), and no second column changes... but `git diff --stat` shows differences! That's contradictory unless index has different content (e.g. staged earlier version without our three fixes) AND status second column is blank? Let's re-run git status to see. Actually earlier `git status --short` output showed " A" or "A "? Let's look carefully at the output:

```
 A app/src/main/java/com/example/gameshelf/ui/anadir/AnadirJuegoUiState.kt
 A app/src/main/java/com/example/gameshelf/ui/anadir/AnadirJuegoViewModel.kt
 A app/src/main/java/com/example/gameshelf/ui/anadir/PantallaAnadirJuego.kt
 A app/src/main/java/com/example/gameshelf/ui/componentes/SelectorCerrado.kt
 M app/src/main/java/com/example/gameshelf/ui/navegacion/GameShelfNavHost.kt
 M app/src/main/res/values/strings.xml
?? diff-fase3-completo.txt
```
There is a leading space then `A` — so files are NOT staged; they're untracked with a leading space? Wait `??` is untracked normally. " A" means... Actually git status --short format is XY PATH where X=index status, Y=worktree status. Leading space + A means X=' ', Y='A'? No, Y can be 'A'? For untracked files normally `??`. In `git status --short`, an added file in worktree not in index shows as `??`. But with `--untracked-files=all` it shows `?? file`. Hmm, why " A"? Let's check `git status --porcelain=v1` raw output with repr to be sure. Maybe the output was trimmed leading spaces by tool rendering. Let's run `git status --porcelain=v1 | Format-Hex`? Simpler: `git status --short | ForEach-Object { '[' + $_ + ']' }`.

**Tool: shell**

**Input:**
```json
{
  "command": "git status --short | ForEach-Object { '[' + $_ + ']' }"
}
```

[ A app/src/main/java/com/example/gameshelf/ui/anadir/AnadirJuegoUiState.kt]
[ A app/src/main/java/com/example/gameshelf/ui/anadir/AnadirJuegoViewModel.kt]
[ A app/src/main/java/com/example/gameshelf/ui/anadir/PantallaAnadirJuego.kt]
[ A app/src/main/java/com/example/gameshelf/ui/componentes/SelectorCerrado.kt]
[ M app/src/main/java/com/example/gameshelf/ui/navegacion/GameShelfNavHost.kt]
[ M app/src/main/res/values/strings.xml]
[?? diff-fase3-completo.txt]


---

## Assistant

_Thinking:_

Odd: git status --short showing " A" for untracked? Actually when `git status --short` is run with `--untracked-files=all`, untracked files show `??`. But here it's " A" — that would mean index unchanged, worktree "A" (added)?? Git's Y column uses `?` for untracked, `M` for modified, `D` for deleted, `A` isn't valid in Y... unless git config `status.short` combined with something? Wait — maybe there is an `intent-to-add` (`git add -N`), which shows as ` A` in porcelain! Yes: `git add -N` marks intent-to-add, showing " A" (index knows path but no content, worktree has content), and `git diff` shows the full new file content. That explains `git diff --stat` showing all six files as working-tree changes. The user probably ran `git add -N` to preview the diff in `diff-fase3-completo.txt`.

So current state: files exist with all three corrections applied, intent-to-add staged (or just not committed), and a user-created `diff-fase3-completo.txt`. We should not commit or modify user files.

Now respond: the three corrections are already implemented in the working tree (verified), list them with line numbers, note that `diff-fase3-completo.txt` appears to be their own file which I haven't touched, and no builds/commits made. Ask if they want any further change (e.g. commit is theirs per AGENTS.md).

Keep it short and clear.

Las tres correcciones ya están implementadas en el árbol de trabajo; acabo de verificarlas en los archivos:

1. `AnadirJuegoViewModel.kt:85-94`: `try/catch` alrededor de `juegosRepositorio.insertar(...)`; si falla, `guardando = false` y `errorInsercion = true` (se limpia al reintentar en la línea 59). Mensaje en `strings.xml:29` (`error_guardar_juego`: «No se pudo guardar el juego. Inténtalo otra vez.»), mostrado en `PantallaAnadirJuego.kt:150-152`.
2. `PantallaAnadirJuego.kt:154-160`: `enabled = !uiState.guardando` en el botón Guardar.
3. `PantallaAnadirJuego.kt:179-187`: `val descripcion = stringResource(...)` se obtiene antes de `IconButton` y el bloque `semantics` solo asigna `contentDescription = descripcion`.

No he tenido que modificar nada más. Veo también `diff-fase3-completo.txt` sin rastrear, que no he tocado, y los archivos aparecen marcados con intent-to-add (`git add -N`), sin commits ni builds ejecutados (según `AGENTS.md`, las pruebas y los commits los haces tú). Si te referías a algún cambio adicional, dime cuál y lo aplico.
