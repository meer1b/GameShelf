# Especificación: GameShelf

Autor: María Buceta · Versión: 1.1 · Fecha: 10/12/2026

| Versión | Fecha        | Cambios                                                                                                                                  |
|---------|--------------|------------------------------------------------------------------------------------------------------------------------------------------|
| 1.0     | 07/12/2026 | Primera versión                                                                                                                          |
| 1.1     | 10/12/2026   | Adaptada a la guía: IDs de requisitos, pantallas y pruebas; alcance; validaciones; arquitectura; alta en pantalla propia; perfil con nombre y edad obligatorios; decisiones abiertas cerradas |

| 1.2     | 10/12/2026   | Tras los comentarios del profesor: listas cerradas como `string-array`; RF-07 y RF-08 pasan a opcionales; estadísticas con la biblioteca vacía |

## 1. Descripción

GameShelf es una app Android para llevar la biblioteca personal de videojuegos: qué juegos tienes, en qué estado están, qué valoración les das y qué géneros pesan más en tu colección. Está pensada para una persona que quiere verlo todo en un solo sitio, desde el móvil y sin conexión a Internet.

## 2. Alcance

- Imprescindible: RF-01 a RF-06 y RF-09.
- Opcional: RF-07 y RF-08 (filtro y orden). Si no se implementan, se quitan de P-01 los chips del filtro y el menú de ordenar, y la lista se muestra ordenada por nombre (A-Z).

## 3. Requisitos funcionales

| ID    | Requisito                                                                                                                                         | Prioridad     |
|-------|---------------------------------------------------------------------------------------------------------------------------------------------------|---------------|
| RF-01 | Guardar el perfil (nombre, edad, plataforma y géneros favoritos) en DataStore, validado según el apartado 7. Al abrir Perfil se muestran los valores guardados. | Imprescindible |
| RF-02 | Al arrancar la app con el perfil vacío (nombre ausente o en blanco), abrir primero Perfil (P-02) en lugar de Biblioteca.                          | Imprescindible |
| RF-03 | Cargar los juegos de `res/raw/catalogo.csv` en Room una sola vez; la marca `juegos_cargados` de DataStore evita repetir la carga.                 | Imprescindible |
| RF-04 | Mostrar la Biblioteca (P-01): un resumen con el total de juegos y los terminados, y la lista de juegos con nombre, plataforma, género, estado y valoración. | Imprescindible |
| RF-05 | Añadir un juego en una pantalla propia (P-03) con validación (apartado 7).                                                                        | Imprescindible |
| RF-06 | Borrar un juego con el icono de papelera de su fila, previa confirmación (D-01).                                                                  | Imprescindible |
| RF-07 | Filtrar la lista por estado (Todos, Pendiente, Jugando, Terminado, Abandonado). El filtro no se guarda entre sesiones.                            | Opcional |
| RF-08 | Ordenar la lista por nombre (A-Z), valoración (5→1) o estado (Pendiente → Jugando → Terminado → Abandonado). El criterio elegido se guarda en DataStore y se restaura al abrir la app. | Opcional |
| RF-09 [A MANO] | Mostrar las estadísticas por género en una hoja inferior (P-04): una fila por cada género que tenga juegos, con una barra `Box` proporcional a su número de juegos. | Imprescindible |

RF-09 la programa la autora a mano, sin IA. El agente solo deja en Biblioteca el botón «Estadísticas» y la hoja inferior con un texto provisional.

## 4. Modelo de datos

### Entidad Videojuego (tabla `videojuegos`)

| Campo        | Tipo     | Restricciones                                                                      |
|--------------|----------|------------------------------------------------------------------------------------|
| `id`         | `Long`   | Clave primaria, autogenerada                                                       |
| `nombre`     | `String` | Obligatorio, de 1 a 60 caracteres, no solo espacios. Se permiten nombres repetidos |
| `plataforma` | `String` | Obligatorio. Una de: PC, PlayStation, Xbox, Nintendo Switch, Móvil                 |
| `genero`     | `String` | Obligatorio. Uno de: Acción, Aventura, RPG, Estrategia, Deportes, Otro             |
| `estado`     | `String` | Obligatorio. Uno de: Pendiente, Jugando, Terminado, Abandonado                     |
| `valoracion` | `Int`    | Obligatorio. Entero de 1 a 5                                                       |

### Listas cerradas

Plataforma, género y estado se definen una sola vez en `res/values/strings.xml` como `string-array` (`plataformas`, `generos`, `estados`). Los desplegables de P-02 y P-03 y la selección múltiple de géneros leen esas listas, y lo que se guarda en Room y en DataStore es el mismo texto de la lista, nunca un texto escrito a mano. «Selecciona…» es un texto aparte y no forma parte de las listas. El orden por estado usa la posición de `estados`. Los valores de `catalogo.csv` deben coincidir exactamente con estas listas.

### Acceso a datos (DAO)

- Insertar uno o varios juegos (carga del CSV y alta de juego).
- Leer todos los juegos como `Flow`.
- Borrar un juego por `id`.

El filtro y el orden se aplican en el ViewModel sobre la lista que llega del `Flow`.

### Claves de DataStore

| Clave               | Tipo          | Uso                                                                     |
|---------------------|---------------|-------------------------------------------------------------------------|
| `nombre`            | `String`      | Nombre del perfil                                                       |
| `edad`              | `Int`         | Edad del perfil                                                         |
| `plataforma`        | `String`      | Plataforma habitual del perfil (opcional: si no se elige, no se guarda) |
| `generos_favoritos` | `Set<String>` | Géneros favoritos del perfil (opcional: puede estar vacío)              |
| `orden`             | `String`      | Criterio de orden: `nombre`, `valoracion` o `estado`. Si no existe, `nombre` |
| `juegos_cargados`   | `Boolean`     | `true` cuando el CSV ya se ha insertado en Room                         |

### Datos calculados (no se guardan)

- Total de juegos y número de juegos terminados (resumen de P-01). Cuentan todos los juegos, aunque haya un filtro activo.
- Número de juegos por género (RF-09).

## 5. Persistencia

| Dato                                   | Dónde                  | Por qué                                                            |
|----------------------------------------|------------------------|--------------------------------------------------------------------|
| Videojuegos                            | Room                   | Muchos registros con la misma estructura que hay que consultar y borrar |
| Perfil (nombre, edad, plataforma, géneros) | DataStore          | Valores sueltos pequeños que deben sobrevivir al cierre de la app  |
| Orden de la biblioteca                 | DataStore              | Preferencia de una sola elección                                   |
| `juegos_cargados`                      | DataStore              | Indicador para cargar el CSV una sola vez                          |
| Catálogo inicial                       | `res/raw/catalogo.csv` | Datos de arranque que vienen con la app, de solo lectura           |
| Filtro de estado                       | Ningún sitio (estado de la UI) | Se elige de nuevo en cada sesión                           |
| Estadísticas, resumen                  | Ningún sitio (cálculo) | Se derivan de Room; guardarlos duplicaría datos                    |

### Ficheros

`app/src/main/res/raw/catalogo.csv` (solo lectura):

- Codificación UTF-8 (hay tildes), separador `;`.
- La primera línea es una cabecera y se ignora: `nombre;plataforma;genero;estado;valoracion`.
- Una línea por juego, con esas cinco columnas, por ejemplo: `Hollow Knight;PC;Aventura;Terminado;5`.
- Los nombres no pueden contener `;`.
- El catálogo contiene 5 juegos, con al menos 3 estados y 3 géneros distintos.
- Las líneas vacías se ignoran. Una línea con un número de columnas distinto de 5, con valores fuera de las listas cerradas del apartado 4 o con una valoración fuera de 1 a 5 se omite y la carga continúa con las demás.
- La lectura se hace fuera del hilo principal.

Cómo sabe la app que es la primera vez: lee `juegos_cargados` de DataStore. Si no existe o es `false`, carga el CSV, inserta los juegos en Room y, solo después de insertar, pone `juegos_cargados` en `true`. Como el indicador es independiente de la tabla, si el usuario borra todos los juegos no vuelven los del CSV.

## 6. Pantallas y navegación

Rutas: `biblioteca`, `perfil` y `anadir`. La pantalla inicial es Biblioteca, salvo que el perfil esté vacío (RF-02), en cuyo caso es Perfil.

### P-01 Biblioteca

- Barra superior con el título, un icono de persona que abre Perfil (P-02) y un icono de ordenar que despliega un menú con tres opciones: Nombre (A-Z), Valoración (5→1) y Estado (RF-08).
- Resumen: «N juegos · M terminados» (RF-04).
- Filtro por estado con chips: Todos, Pendiente, Jugando, Terminado, Abandonado (RF-07). Por defecto, Todos.
- Lista de juegos (RF-04). Cada fila muestra nombre, plataforma, género, estado y valoración, y un icono de papelera que abre D-01 (RF-06).
- Si no hay ningún juego: el texto «Todavía no hay juegos». Si hay juegos pero el filtro no deja ninguno: «No hay juegos con este estado».
- Botón flotante «+» que abre P-03 (RF-05).
- Botón «Estadísticas» que abre P-04 (RF-09).
- Orden de desempate: si dos juegos empatan en el criterio elegido (valoración o estado), van por nombre A-Z sin distinguir mayúsculas.

### P-02 Perfil

- Campos: nombre (texto), edad (número), plataforma (selector con «Selecciona…») y géneros favoritos (selección múltiple).
- Al abrir, muestra los valores guardados.
- Botón «Guardar»: si hay errores, los muestra bajo cada campo y no guarda (apartado 7). Si todo es válido, guarda y vuelve a Biblioteca.
- Si Perfil se abrió por ser el primer arranque (RF-02), tras guardar se va a Biblioteca sin poder volver a Perfil con Atrás, y Atrás en Perfil cierra la app. Si se abrió desde Biblioteca, Atrás vuelve a Biblioteca sin guardar.

### P-03 Añadir juego

- Campos: nombre (texto), plataforma (selector con «Selecciona…»), género (selector con «Selecciona…»), estado (selector, por defecto Pendiente) y valoración (selector de 1 a 5 estrellas, sin valor por defecto).
- Botón «Guardar»: si hay errores, los muestra bajo cada campo y no guarda (apartado 7). Si todo es válido, inserta el juego y vuelve a Biblioteca.
- Atrás vuelve a Biblioteca sin guardar.
- El contenido del formulario se conserva al girar el móvil.

### P-04 Hoja de estadísticas (hoja inferior sobre Biblioteca) [A MANO]

- Una fila por cada género que tenga al menos un juego, con el nombre del género, su número de juegos y una barra `Box` cuyo ancho es proporcional a ese número respecto al género con más juegos.
- Las filas van de más a menos juegos; en empate, por nombre del género.
- Si no hay juegos, muestra el texto «No hay datos para mostrar».
- Los datos salen de una función pura del ViewModel que recibe la lista de juegos que llega del `Flow` de Room, así que las estadísticas se actualizan solas al añadir o borrar juegos. Con la lista vacía no se calcula ninguna barra, para evitar la división por cero.
- Versión que deja el agente: botón y hoja con el texto provisional «Estadísticas pendientes».

### Diálogos

- D-01 Borrar juego: «¿Borrar <nombre>?» · Cancelar / Borrar. Cancelar cierra el diálogo y deja el juego en la lista.

### Mensajes (Snackbar)

- No hay. Los errores de validación se muestran bajo cada campo.

## 7. Validaciones

| Campo                | Regla                                                           | Si no se cumple                          |
|----------------------|-----------------------------------------------------------------|------------------------------------------|
| Perfil: nombre       | No vacío ni solo espacios; de 1 a 40 caracteres                 | «Escribe tu nombre» bajo el campo; no guarda |
| Perfil: edad         | Número entero de 1 a 120                                        | «La edad debe estar entre 1 y 120» bajo el campo; no guarda |
| Perfil: plataforma   | Opcional. Si se elige, una de la lista cerrada                  | No hay error posible                     |
| Perfil: géneros      | Opcional. Cualquier combinación de la lista cerrada             | No hay error posible                     |
| Juego: nombre        | No vacío ni solo espacios; de 1 a 60 caracteres                 | «Escribe el nombre del juego» bajo el campo; no guarda |
| Juego: plataforma    | Obligatoria; distinta de «Selecciona…»                          | «Elige una plataforma» bajo el campo; no guarda |
| Juego: género        | Obligatorio; distinto de «Selecciona…»                          | «Elige un género» bajo el campo; no guarda |
| Juego: estado        | Siempre tiene valor (por defecto Pendiente)                     | No hay error posible                     |
| Juego: valoración    | Obligatoria; entero de 1 a 5                                    | «Elige una valoración» bajo el campo; no guarda |

Las reglas coinciden con las restricciones del apartado 4. Todos los mensajes están en `strings.xml`.

## 8. Arquitectura

Nombres orientativos; no hace falta acertar todos.

- Datos: `Videojuego`, `VideojuegoDao`, `GameShelfDatabase`, `JuegosRepositorio` (Room y lectura del CSV), `PreferenciasRepositorio` (DataStore).
- Contenedor: `AppContainer` y `GameShelfApplication` (declarada con `android:name` en el manifest).
- ViewModel: `BibliotecaViewModel` + `BibliotecaUiState`, `AnadirJuegoViewModel` + `AnadirJuegoUiState`, `PerfilViewModel` + `PerfilUiState`. El estado de los formularios vive en el `UiState`, no en `remember`.
- Interfaz: `PantallaBiblioteca`, `PantallaPerfil`, `PantallaAnadirJuego`, `DialogoBorrar`, `HojaEstadisticas` y la navegación con `NavHost`. Las pantallas solo leen el estado y envían acciones al ViewModel.

## 9. Requisitos no funcionales

- Kotlin, Jetpack Compose y Material 3. Room con KSP, DataStore Preferences, ViewModel con Lifecycle para Compose y Navigation Compose.
- No se añade ninguna otra dependencia sin permiso expreso; no se deja ninguna sin usar.
- Todos los textos de la interfaz en `strings.xml`.
- Se ve bien y es legible en modo claro y en modo oscuro.
- Los botones de solo icono (papelera, perfil, ordenar, añadir) tienen descripción para accesibilidad.
- Las operaciones de Room, DataStore y lectura del CSV no bloquean el hilo principal.
- Código comentado en español.
- No se crean tests nuevos. La verificación es que `assembleDebug` termina sin errores y que se recorre la tabla del apartado 10 en el emulador.

## 10. Pruebas de aceptación

| ID    | RF            | Qué haces                                                             | Qué debe pasar                                                                  |
|-------|---------------|-----------------------------------------------------------------------|---------------------------------------------------------------------------------|
| PA-01 | RF-02         | Abres la app por primera vez (perfil vacío)                           | Se abre Perfil, no Biblioteca                                                   |
| PA-02 | RF-01         | Dejas el nombre vacío (o con solo espacios) y pulsas Guardar          | Error bajo el campo; no se guarda                                               |
| PA-03 | RF-01         | Escribes una edad de 0 y pulsas Guardar; repites con 150              | Error bajo el campo en ambos casos; no se guarda                                |
| PA-04 | RF-01         | Guardas el perfil con nombre y edad válidos, sin plataforma ni géneros | Se guarda y se abre Biblioteca; Atrás no vuelve a Perfil                        |
| PA-05 | RF-01         | Cierras la app, la abres y entras en Perfil desde Biblioteca          | El formulario muestra los valores guardados                                     |
| PA-06 | RF-03, RF-04  | Tras guardar el perfil por primera vez, miras la Biblioteca           | Aparecen los 5 juegos del CSV y el resumen coincide con ellos                   |
| PA-07 | RF-03         | Cierras la app y la reabres                                           | Los juegos siguen ahí y no se duplican                                          |
| PA-08 | RF-05         | Añades un juego con todos los campos válidos                          | Vuelves a Biblioteca, el juego aparece y sigue ahí al reabrir la app            |
| PA-09 | RF-05         | Pulsas Guardar en Añadir juego sin rellenar nada                      | Errores bajo nombre, plataforma, género y valoración; no se añade               |
| PA-10 | RF-05         | Rellenas medio formulario de Añadir juego y giras el móvil            | No se pierde nada de lo escrito o elegido                                       |
| PA-11 | RF-06         | Pulsas la papelera de un juego                                        | Aparece D-01 con el nombre del juego                                            |
| PA-12 | RF-06         | En D-01 pulsas Cancelar                                               | El juego sigue en la lista                                                      |
| PA-13 | RF-06         | En D-01 pulsas Borrar                                                 | El juego desaparece y el resumen se actualiza                                   |
| PA-14 | RF-03, RF-06  | Borras todos los juegos, cierras la app y la reabres                  | La lista sigue vacía (no vuelve el CSV) y se ve «Todavía no hay juegos»         |
| PA-15 | RF-07         | Eliges un estado en el filtro                                         | Solo se ven los juegos de ese estado                                            |
| PA-16 | RF-07         | Eliges «Todos»                                                        | Se ven todos los juegos                                                         |
| PA-17 | RF-07         | Eliges un estado que no tiene ningún juego                            | Se ve «No hay juegos con este estado»; la pantalla no falla                     |
| PA-18 | RF-08         | Cambias el orden a Valoración, cierras la app y la reabres            | El orden sigue siendo por valoración (5→1)                                      |
| PA-19 | RF-08         | Ordenas por Estado                                                    | Pendiente, Jugando, Terminado, Abandonado, y por nombre dentro de cada estado   |
| PA-20 | RF-07, RF-08  | Con un filtro y un orden elegidos, giras el móvil                     | No se pierde ni el filtro ni el orden                                           |
| PA-21 | RF-09         | Abres la hoja de estadísticas con juegos en la biblioteca             | Una barra por género presente, con tamaño proporcional a su número de juegos    |
| PA-22 | RF-09         | Abres la hoja de estadísticas sin juegos                              | Se ve «No hay datos para mostrar» y la app no falla                             |
| PA-23 | RF-04         | Dejas la biblioteca vacía                                             | La pantalla no falla y muestra el mensaje de lista vacía; el resumen es «0 juegos · 0 terminados» |
| PA-24 | RF-04         | Activas el modo oscuro del móvil y recorres todas las pantallas       | Todo se ve legible                                                              |
| PA-25 | RF-01 a RF-09 | Revisas los textos de la interfaz                                     | Todos vienen de `strings.xml`                                                   |
| PA-26 | RF-01 a RF-09 | Compilas con `assembleDebug`                                          | Termina sin errores                                                             |
