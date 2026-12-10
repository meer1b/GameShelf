# Manual: GameShelf

Proyecto propio con IA local. Unidad 2, PMDM. Autora: María Buceta.

## 1. Entorno

- **Equipo:** Windows 11, 16 GB de RAM y tarjeta gráfica con 4 GB.
- **Instalación de Ollama:** instalador oficial para Windows. Se ejecuta desde la bandeja del sistema.
- **Modelo local:** `qwen3:8b`, descargado con `ollama pull qwen3:8b`.
- **Contexto:** `OLLAMA_CONTEXT_LENGTH` a 8K, para que el modelo use la GPU todo lo posible pero sin perder demasiado contexto.
- **Comprobación con `ollama ps`:**
  ```
  NAME        ID              SIZE      PROCESSOR          CONTEXT       
  qwen3:8b    500a1f067a9f    6.6 GB    64%/36% CPU/GPU    8192     
  ```
- **Rendimiento del modelo local:** las tres pruebas de la sección 3 tardaron entre 1 min 58 s y 10 min 29 s. La lectura del proyecto tardó 8 min 17 s, la creación de un fichero 1 min 58 s y un cambio pequeño en `strings.xml` 10 min 29 s. Detalle en la sección 3.
- **Modelos usados para desarrollar la app:** no uso el modelo local para desarrollar, porque con esos tiempos no es viable trabajar fase a fase. Uso Big Pickle y, cuando se agota, DeepSeek.
- **Agente:** OpenCode, con `AGENTS.md` generado con `/init` y revisado a mano (entre otras cosas, prohíbe añadir dependencias sin pedir permiso).
- **Repositorio:** Git con commit inicial, subido a GitHub. La carpeta `.idea/` se quitó del repositorio con `git rm --cached` y se añadió a `.gitignore`.

## 2. Especificación

### Versiones

- **v1.0 (07/12/2026):** primera versión, escrita por mí: 8 funcionalidades, modelo de datos, claves de DataStore, pantallas y tabla de criterios.
- **v1.1 (10/12/2026):** reescrita siguiendo la guía del profesor «Cómo escribir la especificación»: IDs de requisitos (RF-01 a RF-09), pantallas (P-01 a P-04), diálogo (D-01) y pruebas de aceptación (PA-01 a PA-26), apartado de alcance, tabla de validaciones, arquitectura, tabla de versiones y marca [A MANO] en las estadísticas. Además, recoge las decisiones que cerré en la sesión de Plan (alta en pantalla propia, perfil con nombre y edad obligatorios, CSV con `;`).
- **v1.2 (10/12/2026):** tras los comentarios del profesor: listas cerradas de plataforma, género y estado como `string-array` en `strings.xml`; RF-07 y RF-08 pasan a opcionales; la función de estadísticas no calcula nada con la biblioteca vacía.


### Preguntas del agente en modo Plan y mis respuestas

Le pedí al agente (modo Plan, con `@ESPECIFICACION.md`) un plan por fases en el que cada fase compilase, se pudiese probar y terminase en un commit, y que antes me preguntase todo lo ambiguo. Revisó el proyecto (solo el esqueleto de Compose, sin Room, DataStore, ViewModel ni navegación, y sin `catalogo.csv`) e hizo tres rondas de preguntas.

**Primera ronda**

| Pregunta | Recomendación del agente | Mi respuesta |
|---|---|---|
| Dependencias | Room 2.8.5 + KSP 2.3.6, DataStore Preferences 1.3.0, lifecycle-compose 2.11.1 y Navigation Compose | La recomendada |
| Catálogo CSV | Que lo crease él con unos 15 juegos | Lo aporto yo; él solo hace el parser y la carga |
| Estadísticas a mano | Dejar `data class`, firma de la función pura con TODO y hoja provisional | Solo el botón y la hoja con texto provisional; el resto lo diseño yo |
| Campos obligatorios del perfil | Nombre, edad, plataforma y al menos un género | Solo nombre y edad; el resto opcional |
| «Perfil vacío» en el primer arranque | Nombre ausente o en blanco | La recomendada |
| Sentido del orden | Nombre A-Z, valoración 5→1, estado Pendiente → Jugando → Terminado → Abandonado | La recomendada |
| Formulario de alta | Estrellas, selectores con «Selecciona…», estado Pendiente por defecto | La recomendada |
| Cómo se borra | Icono de papelera en la fila | La recomendada |
| Pruebas | Tests unitarios de lógica + checklist en emulador | Sin tests nuevos: solo compilar y probar a mano |

**Segunda ronda**

| Pregunta | Recomendación del agente | Mi respuesta |
|---|---|---|
| Formato del CSV | Cabecera y coma | Cabecera y coma (luego cambiado, ver tercera ronda) |
| Qué hacer mientras no exista el CSV | Dejar uno provisional | Esperar a mi fichero: la fase 8 queda bloqueada |
| Filas inválidas en el CSV | Saltarlas y cargar el resto | La recomendada |
| Dónde va el formulario de alta | Pantalla propia | La recomendada (ruta `anadir`) |

**Tercera ronda (tras pasar la especificación a v1.1)**

Le dije que la especificación había pasado a v1.1, que el plan de 9 fases no cambiaba y que en cada fase me indicase qué RF y qué PA cubre. Releyó la especificación, hizo la tabla de cobertura y detectó una contradicción: en la segunda ronda yo había elegido coma y la v1.1 dice `;`.

| Pregunta | Recomendación del agente | Mi respuesta |
|---|---|---|
| Separador del CSV | Punto y coma, como la v1.1 | La recomendada |
| Quién crea el CSV | (sin recomendación) | Lo aporto yo, como habíamos acordado |

### Qué cambié respecto a lo que proponía la IA, y por qué

- **Catálogo:** el agente quería generar unos 15 juegos. Lo hago yo con 5 juegos, porque es lo que pide la especificación y así controlo los datos de prueba.
- **Estadísticas:** el agente quería dejar preparada la `data class` y la firma de la función. Le pedí solo el botón y la hoja provisional, porque esa parte tiene que ser mía de principio a fin.
- **Perfil:** el agente proponía todos los campos obligatorios. Solo son obligatorios nombre y edad, porque la plataforma y los géneros favoritos son preferencias que el usuario puede no tener.
- **Pruebas:** el agente proponía tests unitarios, que implicaban dependencias nuevas. Me quedo con `assembleDebug` y la tabla de pruebas en el emulador, como dice la especificación.

### Comentarios del profesor sobre la especificación

| Comentario | Qué hice |
|---|---|
| Indicador «ejemplos cargados» en DataStore | Clave `juegos_cargados` (RF-03); PA-14 comprueba que al borrar todo no vuelve el CSV |
| Listas fijas para género y plataforma | `string-array` en `strings.xml` (`plataformas`, `generos`, `estados`) con desplegables; se guarda el mismo texto de la lista, y el CSV debe coincidir con ella |
| Géneros favoritos como conjunto de textos | Clave `generos_favoritos` de tipo `Set<String>` en DataStore, con selección múltiple |
| Estadísticas desde el Flow y biblioteca vacía | Función pura en el ViewModel sobre la lista del `Flow`; con lista vacía no calcula barras; PA-22 lo prueba |
| Rango de valoración | Entero de 1 a 5, con estrellas; error «Elige una valoración» |
| Imprescindible y opcional | Imprescindibles RF-01 a RF-06 y RF-09; opcionales RF-07 (filtro) y RF-08 (orden) |

### Plan resultante

Nueve fases, cada una con su commit: 1 Room, DataStore y contenedor de dependencias; 2 navegación y Biblioteca en solo lectura; 3 alta de juego; 4 borrado con confirmación; 5 filtro por estado; 6 orden persistente; 7 perfil y primer arranque; 8 carga del CSV (bloqueada hasta que exista mi fichero); 9 estadísticas (a mano, mías).

| Fase | RF | PA |
|---|---|---|
| 1 | Soporte de RF-01 a RF-09 | PA-26 |
| 2 | RF-04; botón y hoja provisional de RF-09 | PA-23; PA-24 y PA-25 parciales; PA-26 |
| 3 | RF-05 | PA-08, PA-09, PA-10 |
| 4 | RF-06 | PA-11, PA-12, PA-13 |
| 5 | RF-07 | PA-15, PA-16, PA-17; parte de PA-20 |
| 6 | RF-08 | PA-18, PA-19, PA-20 |
| 7 | RF-01, RF-02 | PA-01 a PA-05 |
| 8 | RF-03 | PA-06, PA-07, PA-14 |
| 9 | RF-09 | PA-21, PA-22 |

PA-26 se comprueba en todas las fases, y PA-24 y PA-25 se revisan en cada fase y se cierran al final.
Orden de ejecución tras la v1.2: 1, 2, 3, 4, 7, 8, 9 y, si queda tiempo, 5 y 6 (RF-07 y RF-08, opcionales). Los números de fase no cambian.

## 3. Construcción

### Pruebas con el modelo local

- **Prueba 1, lectura del proyecto (Plan):** 8 min 17 s. Prompt: «¿De qué trata este proyecto? Responde en pocas líneas».
- **Prueba 2, creación de fichero (Build):** 1 min 58 s. Prompt: «Crea un fichero prueba.txt con el texto hola».
- **Prueba 3, cambio pequeño (Build):** 10 min 29 s. Prompt: «Añade en strings.xml un texto de bienvenida con el texto hola».

### Construcción por fases

| Fase | Prompt | Modelo | Commit | Notas |
|---|---|---|---|---|
| 1 | [pega aquí tu prompt literal] | Big Pickle | [hash] Fase 1: Room, DataStore y AppContainer | Revisado con /diff. Solo las dependencias aprobadas (Room 2.8.5, KSP 2.3.6, DataStore 1.3.0) en libs.versions.toml. Entidad, DAO y claves de DataStore coinciden con la especificación. Acepté el cambio de MainActivity porque sustituye un texto escrito en el código por uno de strings.xml, aunque iba más allá de lo pedido.
| 2 | [PENDIENTE] | [PENDIENTE] | [PENDIENTE] | [PENDIENTE] |
| 3 | [PENDIENTE] | [PENDIENTE] | [PENDIENTE] | [PENDIENTE] |
| 4 | [PENDIENTE] | [PENDIENTE] | [PENDIENTE] | [PENDIENTE] |
| 5 | [PENDIENTE] | [PENDIENTE] | [PENDIENTE] | [PENDIENTE] |
| 6 | [PENDIENTE] | [PENDIENTE] | [PENDIENTE] | [PENDIENTE] |
| 7 | [PENDIENTE] | [PENDIENTE] | [PENDIENTE] | [PENDIENTE] |
| 8 | [PENDIENTE] | [PENDIENTE] | [PENDIENTE] | [PENDIENTE] |
| 9 | A mano, sin IA | — | [PENDIENTE] | Ver sección 4 |

### Errores y soluciones

- **Ficheros del IDE en el repositorio:** `.idea/gradle.xml` aparecía como modificado en cada sesión. Lo quité del repositorio con `git rm --cached` y añadí `.idea/` a `.gitignore`.
- **Contradicción en el CSV:** en la sesión de Plan elegí coma como separador, pero la v1.1 dice `;`. El agente lo detectó al releer la especificación y me preguntó; me quedé con `;`.
- [PENDIENTE: errores de cada fase de construcción y cómo se resolvieron]

## 4. Funcionalidad hecha a mano

Estadísticas por género (RF-09, P-04), programadas sin IA y con OpenCode cerrado (clip 4).

- **Ficheros:** [PENDIENTE]
- **`data class`:** [PENDIENTE: nombre y campos]
- **Función pura en el ViewModel:** [PENDIENTE: qué recibe, qué devuelve, cómo cuenta y ordena (de más a menos juegos, en empate por nombre del género)]
- **Hoja inferior con barras `Box`:** [PENDIENTE: cómo se calcula el ancho proporcional al género con más juegos y el mensaje «No hay datos para mostrar»]

## 5. Arquitectura

[PENDIENTE: confirmar con el código final. Lo previsto en la especificación es:]

- **Datos:** `Videojuego` (entidad, tabla `videojuegos`), `VideojuegoDao` (insertar, leer como `Flow`, borrar por `id`), `GameShelfDatabase`, `JuegosRepositorio` (Room y lectura del CSV) y `PreferenciasRepositorio` (DataStore).
- **Contenedor:** `AppContainer` y `GameShelfApplication`, declarada con `android:name` en el manifest.
- **ViewModel:** `BibliotecaViewModel` + `BibliotecaUiState`, `AnadirJuegoViewModel` + `AnadirJuegoUiState`, `PerfilViewModel` + `PerfilUiState`. El estado de los formularios vive en el `UiState`, no en `remember`.
- **Interfaz:** `PantallaBiblioteca`, `PantallaPerfil`, `PantallaAnadirJuego`, `DialogoBorrar`, `HojaEstadisticas` y la navegación con `NavHost` (rutas `biblioteca`, `perfil` y `anadir`).

## 6. Pruebas

| ID | RF | Prueba | Resultado |
|---|---|---|---|
| PA-01 | RF-02 | Primer arranque con perfil vacío abre Perfil | [PENDIENTE] |
| PA-02 | RF-01 | Nombre vacío o solo espacios no se guarda | [PENDIENTE] |
| PA-03 | RF-01 | Edad 0 y 150 dan error | [PENDIENTE] |
| PA-04 | RF-01 | Perfil válido sin plataforma ni géneros se guarda; Atrás no vuelve a Perfil | [PENDIENTE] |
| PA-05 | RF-01 | Al reabrir, Perfil muestra los valores guardados | [PENDIENTE] |
| PA-06 | RF-03, RF-04 | Aparecen los 5 juegos del CSV y el resumen coincide | [PENDIENTE] |
| PA-07 | RF-03 | Al reabrir, los juegos no se duplican | [PENDIENTE] |
| PA-08 | RF-05 | Alta válida aparece y persiste | [PENDIENTE] |
| PA-09 | RF-05 | Guardar vacío muestra errores en nombre, plataforma, género y valoración | [PENDIENTE] |
| PA-10 | RF-05 | Girar el móvil no borra el formulario | [PENDIENTE] |
| PA-11 | RF-06 | La papelera abre D-01 con el nombre | [PENDIENTE] |
| PA-12 | RF-06 | Cancelar conserva el juego | [PENDIENTE] |
| PA-13 | RF-06 | Borrar elimina el juego y actualiza el resumen | [PENDIENTE] |
| PA-14 | RF-03, RF-06 | Borrar todo y reabrir: no vuelve el CSV | [PENDIENTE] |
| PA-15 | RF-07 | Filtrar por un estado | [PENDIENTE] |
| PA-16 | RF-07 | «Todos» muestra todo | [PENDIENTE] |
| PA-17 | RF-07 | Estado sin juegos muestra «No hay juegos con este estado» | [PENDIENTE] |
| PA-18 | RF-08 | Orden por valoración se conserva al reabrir | [PENDIENTE] |
| PA-19 | RF-08 | Orden por estado con desempate por nombre | [PENDIENTE] |
| PA-20 | RF-07, RF-08 | Girar conserva filtro y orden | [PENDIENTE] |
| PA-21 | RF-09 | Una barra por género, proporcional | [PENDIENTE] |
| PA-22 | RF-09 | Sin juegos: «No hay datos para mostrar» | [PENDIENTE] |
| PA-23 | RF-04 | Biblioteca vacía: mensaje y «0 juegos · 0 terminados» | [PENDIENTE] |
| PA-24 | RF-04 | Modo oscuro legible en todas las pantallas | [PENDIENTE] |
| PA-25 | RF-01 a RF-09 | Todos los textos vienen de `strings.xml` | [PENDIENTE] |
| PA-26 | RF-01 a RF-09 | `assembleDebug` termina sin errores | [PENDIENTE] |

## 7. Conclusiones

**En la planificación:**

- **Bien:** el agente respetó `AGENTS.md` y pidió permiso antes de proponer dependencias; preguntó antes de planificar, como le pedí; detectó la contradicción del separador del CSV entre mi respuesta y la v1.1, y relacionó cada fase con sus RF y PA.
- **A vigilar:** varias recomendaciones iban más allá de la especificación (15 juegos en el CSV, tests unitarios con dependencias nuevas, campos del perfil obligatorios), así que no las acepté sin leerlas.

[PENDIENTE: qué hizo bien y mal en la construcción, qué corregiste tú y qué te pareció el modelo local en tu equipo]

## 8. Enlaces a los vídeos

- Clip 1, entorno: https://drive.google.com/file/d/1wVquG3dyi14ZMzdI7fLn0-o_qILaBdKD/view?usp=drive_link
- Clip 2, plan: https://drive.google.com/file/d/1Y4z-T9Q7ebzDUgRP7h2pUI0noN0_GGo-/view?usp=sharing
- Clip 3, revisar un cambio: [PENDIENTE]
- Clip 4, funcionalidad a mano: [PENDIENTE]
- Clip 5, pruebas en emulador: [PENDIENTE]