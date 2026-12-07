# GameShelf: especificación

## 1. Descripción

GameShelf es una app Android para llevar la biblioteca personal de videojuegos: qué juegos tienes, en qué estado están, qué valoración les das y qué géneros pesan más en tu colección. Está pensada para una persona que quiere verlo todo en un solo sitio.

Se construye con Kotlin y Jetpack Compose. Los juegos se guardan en Room, las preferencias en DataStore y un catálogo inicial viene en un CSV dentro de `res/raw/`, que se carga una sola vez.

La app tiene dos pantallas principales: **Perfil** y **Biblioteca**. Las estadísticas se muestran como hoja inferior sobre Biblioteca.

## 2. Funcionalidades

1. **Perfil.** Formulario con nombre, edad, plataforma y géneros favoritos. Se valida antes de guardar y se guarda en DataStore.
2. **Carga inicial.** Si el catálogo no se ha cargado, se leen los juegos del CSV y se insertan en Room. Una marca en DataStore evita repetir la carga.
3. **Biblioteca.** Muestra un resumen y la lista de juegos con nombre, plataforma, género, estado y valoración.
4. **Añadir juego.** Formulario con validación: nombre obligatorio, plataforma, género y estado de una lista cerrada, y valoración entera de 1 a 5.
5. **Borrar juego.** Pulsación larga o botón en la fila. Antes de borrar aparece un diálogo de confirmación.
6. **Filtro por estado.** Muestra todos los juegos o solo los de un estado concreto. No se guarda entre sesiones.
7. **Orden.** Menú desplegable con el criterio de orden. La elección se guarda en DataStore y se restaura al abrir la app.
8. **Estadísticas por género.** Hoja inferior con una barra por género, dibujada con `Box`. Los datos salen de una función pura del ViewModel. Esta funcionalidad la programa la autora a mano; aquí solo se describe su comportamiento.

## 3. Modelo de datos

### 3.1 Entidad `Videojuego`

| Campo        | Tipo    | Restricción                                          |
|--------------|---------|------------------------------------------------------|
| `id`         | `Long`  | Clave primaria autogenerada                          |
| `nombre`     | `String`| Obligatorio, no vacío                                |
| `plataforma` | `String`| Una de: PC, PlayStation, Xbox, Nintendo Switch, Móvil|
| `genero`     | `String`| Una de: Acción, Aventura, RPG, Estrategia, Deportes, Otro |
| `estado`     | `String`| Una de: Pendiente, Jugando, Terminado, Abandonado    |
| `valoracion` | `Int`   | Entero entre 1 y 5                                   |

Los valores de plataforma, género y estado son una propuesta. Si cambias alguno, cámbialo aquí y en la tabla de criterios.

### 3.2 DAO

- Insertar una lista de juegos (carga inicial y alta de juego).
- Leer todos los juegos como `Flow`.
- Borrar un juego por `id`.

El filtro y el orden se aplican en el ViewModel sobre la lista observada.

### 3.3 Claves de DataStore

| Clave               | Tipo          | Uso                                     |
|---------------------|---------------|-----------------------------------------|
| `nombre`            | `String`      | Nombre en el perfil                     |
| `edad`              | `Int`         | Edad en el perfil                       |
| `plataforma`        | `String`      | Plataforma habitual en el perfil        |
| `generos_favoritos` | `Set<String>` | Géneros favoritos en el perfil          |
| `orden`             | `String`      | Criterio de orden de la biblioteca      |
| `juegos_cargados`   | `Boolean`     | `true` cuando el CSV ya está en Room    |

## 4. Qué se guarda y dónde

| Dato                                  | Dónde                  | Por qué                                                       |
|---------------------------------------|------------------------|---------------------------------------------------------------|
| Videojuegos                           | Room                   | Son registros con estructura fija que hay que consultar y borrar. |
| Perfil (nombre, edad, plataforma, géneros) | DataStore         | Son valores sueltos pequeños que deben sobrevivir al cierre.  |
| Orden de la biblioteca                | DataStore              | Es una preferencia de una sola elección.                      |
| `juegos_cargados`                     | DataStore              | Es una marca que evita volver a cargar el CSV.                |
| Catálogo inicial                      | `res/raw/catalogo.csv` | Es la fuente de arranque, de solo lectura.                    |
| Filtro de estado                      | Nada (estado de UI)    | Se elige en cada sesión.                                      |
| Estadísticas                          | Nada (cálculo)         | Se derivan de Room; guardarlas duplicaría datos.              |

## 5. Pantallas

**Perfil**
- Campos: nombre (texto), edad (número, entre 1 y 120), plataforma (selector) y géneros favoritos (selección múltiple).
- Al abrir, muestra los valores guardados.
- Botón «Guardar». Si un campo no es válido, muestra el error debajo del campo y no guarda.

**Biblioteca**
- Arriba: resumen con el número total de juegos y cuántos están terminados.
- Filtro por estado (chips).
- Menú desplegable de orden: nombre, valoración o estado.
- Lista de juegos. Cada fila muestra nombre, plataforma, género, estado y valoración, y permite borrar.
- Botón flotante para añadir juego.
- Botón para abrir la hoja de estadísticas.

**Hoja de estadísticas**
- Una fila por género presente, con su barra `Box` proporcional al número de juegos de ese género.

**Navegación**
- Biblioteca es la pantalla inicial. Desde ella se va a Perfil y se vuelve con el botón atrás.
- Si el perfil está vacío, la app abre Perfil la primera vez.

**Estado de la UI**
- Un `UiState` por pantalla en el ViewModel. Las pantallas solo leen el estado y envían acciones.

## 6. Criterios de aceptación

| Qué haces | Qué debe pasar |
|-----------|----------------|
| Abres la app por primera vez | Aparecen los juegos del CSV y `juegos_cargados` queda en `true`. |
| Cierras y vuelves a abrir la app | Los juegos siguen ahí y no se duplican. |
| Guardas el perfil con todos los campos | Los datos quedan en DataStore. |
| Cierras la app y abres Perfil | El formulario muestra los valores guardados. |
| Dejas el nombre vacío y guardas | Aparece error y no se guarda. |
| Introduces una edad de 0 o 150 | Aparece error y no se guarda. |
| Añades un juego válido | Aparece en la lista y se mantiene al reabrir la app. |
| Añades un juego sin nombre | No se añade y aparece un aviso. |
| Eliges una valoración fuera de 1–5 | La app no permite guardarla. |
| Borras un juego | Aparece un diálogo de confirmación. Si confirmas, desaparece de la lista. |
| Cancelas el borrado | El juego sigue en la lista. |
| Eliges un estado en el filtro | Solo se muestran los juegos de ese estado. |
| Eliges «Todos» en el filtro | Se muestran todos los juegos. |
| Cambias el orden y cierras la app | Al volver a abrirla, el orden sigue aplicado. |
| Abres la hoja de estadísticas | Hay una barra por género, con el tamaño correspondiente al número de juegos. |
| La biblioteca está vacía | La pantalla no falla y muestra un mensaje de lista vacía. |
| Activas el modo oscuro del móvil | Todas las pantallas se ven legibles. |
| Giras el móvil en la biblioteca | No se pierde el filtro ni el orden. |
| Revisas los textos de la interfaz | Todos vienen de `strings.xml`. |
| Compilas el proyecto | Termina sin errores. |