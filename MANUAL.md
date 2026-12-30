# Manual: GameShelf

Proyecto propio con IA local · PMDM, Unidad 2 · Autora: María Buceta

> Marcas que hay que borrar antes de entregar: `[PENDIENTE]` falta un dato tuyo · `[REVISA]` comprueba que es cierto · `[CONFIRMA]` decisión pendiente.

## 1. Entorno

**Equipo:** Windows 11, 16 GB de RAM y tarjeta gráfica de 4 GB.

**Ollama:** lo instalé con el instalador oficial para Windows, descargué el modelo con `ollama pull qwen3:8b` y comprobé la instalación con `ollama list`. Amplié el contexto con la variable `OLLAMA_CONTEXT_LENGTH` [PENDIENTE: dónde la configuraste y cómo reiniciaste Ollama]. Con `ollama ps` se ve: qwen3:8b, 6,6 GB, 64 % CPU / 36 % GPU y contexto 8192. [CONFIRMA: el enunciado pide un contexto mínimo de 32.768; súbelo, repite `ollama ps` y actualiza este dato.]

**Pruebas del modelo local** en OpenCode, con `ollama/qwen3:8b` elegido en `/models`:

| Prueba | Modo | Tiempo |
|---|---|---|
| Leer el proyecto | Plan | 8 min 17 s |
| Crear un fichero | Build | 1 min 58 s |
| Modificar `strings.xml` | Build | 10 min 29 s |

Funcionó, pero era demasiado lento para usarlo durante todo el desarrollo.

**Modelos para desarrollar:** OpenCode con Big Pickle (modelo gratuito de OpenCode) y DeepSeek cuando se agotaba el uso de Big Pickle.

**Git y AGENTS.md:** creé el repositorio en GitHub e hice el primer commit antes de pedir nada al agente. Hago un commit por fase y guardo las sesiones exportadas con `/export` en `sesiones/`. Generé `AGENTS.md` con `/init` y añadí mis normas: responder en español, no añadir dependencias sin permiso, hacer cambios pequeños y dejarme a mí la compilación y los commits.

## 2. Especificación

### 2.1 Versiones

- **v1.0 (07/12/2026):** la redactó OpenCode a partir de mis ideas: perfil, biblioteca con filtro y orden, estadísticas a mano, Room, DataStore y carga desde CSV.
- **v1.1 (10/12/2026):** la reescribí siguiendo la guía del profesor (ver 2.2).
- **v1.2 (10/12/2026):** incorporé los comentarios del profesor (ver 2.3).
- **v1.3 (11/12/2026):** descarté RF-07 (filtro) y RF-08 (orden), que ya eran opcionales, para reducir el alcance. La lista queda ordenada siempre por nombre (A-Z).

### 2.2 Qué cambié de la propuesta de la IA

| La IA propuso | Lo cambié por | Motivo |
|---|---|---|
| Seis apartados generales, sin IDs | Los 10 apartados de la guía, con IDs RF, P, D y PA | Seguir la guía y relacionar fases con pruebas |
| Sin alta ni borrado de juegos | RF-05 (alta con validación) y RF-06 (borrado con confirmación) | Lo exige el enunciado |
| Listas de plataforma, género y estado abiertas | `string-array` en `strings.xml` | Evitar valores escritos a mano distintos |
| CSV sin formato concreto | Cabecera, separador `;`, UTF-8, 5 juegos; se omiten filas inválidas | Carga predecible y comprobable |
| Estadísticas sin concretar | Una barra por género, proporcional al mayor, de más a menos juegos | Poder programarla y probarla |
| Perfil sin validaciones | Nombre (1-40) y edad (1-120) obligatorios; plataforma y géneros opcionales | Definir validaciones y primer arranque |
| Navegación sin definir | Rutas `biblioteca`, `perfil` y `anadir` con Navigation Compose | Dejarla decidida |
| Sin pruebas identificadas | Pruebas de aceptación ligadas a cada RF (20 tras la v1.3) | Comprobar la app en el emulador |

### 2.3 Comentarios del profesor

Añadí la marca `juegos_cargados` en DataStore para que el CSV no vuelva tras borrar todos los juegos (PA-14); definí `plataformas`, `generos` y `estados` en `strings.xml`; los géneros favoritos se guardan como `Set<String>`; la valoración es un entero de 1 a 5 con estrellas; las estadísticas salen del `Flow` y con la biblioteca vacía no se calcula ninguna barra (PA-22); y RF-07 y RF-08 pasaron a opcionales.

### 2.4 Plan en modo Plan

Pedí a OpenCode, con `@ESPECIFICACION.md`, nueve fases compilables y comprobables, cada una con su commit, y que me preguntase lo que no estuviera claro. Comprobó que el proyecto era solo el esqueleto de Compose. En tres rondas de preguntas acordamos:

- **Dependencias:** Room 2.8.5, KSP 2.3.6, DataStore Preferences 1.3.0, lifecycle-compose 2.11.1 y Navigation Compose.
- **CSV:** lo creo yo con 5 juegos; el agente solo hace el parser y la carga. Primero elegí coma, el agente vio que la v1.1 decía `;` y me preguntó; me quedé con `;`.
- **Estadísticas:** el agente solo deja el botón y una hoja provisional.
- **Perfil:** vacío si falta el nombre. **Alta:** pantalla propia con selectores y estrellas. **Borrado:** icono de papelera.
- **Pruebas:** `assembleDebug` y pruebas manuales en el emulador, sin tests unitarios.

| Fase | Contenido | RF | PA |
|---|---|---|---|
| 1 | Room, DataStore y `AppContainer` | Base de RF-01 a RF-06 y RF-09 | PA-26 |
| 2 | Navegación y Biblioteca (lectura) | RF-04; botón y hoja provisional de RF-09 | PA-23 (PA-24 y PA-25 parciales) |
| 3 | Alta de juegos | RF-05 | PA-08 a PA-10 |
| 4 | Borrado con confirmación | RF-06 | PA-11 a PA-13 |
| 5 | Filtro por estado | Descartada en v1.3 | — |
| 6 | Orden persistente | Descartada en v1.3 | — |
| 7 | Perfil y primer arranque | RF-01, RF-02 | PA-01 a PA-05 |
| 8 | Carga del CSV | RF-03 | PA-06, PA-07, PA-14 |
| 9 | Estadísticas, a mano | RF-09 | PA-21, PA-22 |

PA-26 se comprueba en todas las fases; PA-24 y PA-25 se cierran al final. Mantengo la numeración original del plan.

## 3. Construcción

### 3.1 Cómo trabajo cada fase

1. Pido una sola fase en OpenCode, indicando los RF y PA que cubre.
2. Reviso cada cambio con `/diff` y deshago con `/undo` lo que no me convence.
3. Compilo yo con `assembleDebug`; si hay errores, se los paso al agente.
4. Exporto la sesión con `/export` a `sesiones/` y quito las rutas con mi usuario.
5. Hago el commit de la fase y `git push`.

### 3.2 Fases

| Fase | Modelo | Commit | Sesión |
|---|---|---|---|
| 1 | Big Pickle | `efc9e04` Fase 1: Room, DataStore y AppContainer | `sesiones/session1.md` |
| 2 | Big Pickle | `ceabfc0` Fase 2: navegación, Biblioteca en lectura y hoja de estadísticas provisional | `sesiones/session2.md` |
| 3 | Big Pickle | `6053d21` Fase 3: implementar alta de videojuegos | `sesiones/session3.md` |
| 4 | [PENDIENTE] | [PENDIENTE] | [PENDIENTE] |
| 7 | [PENDIENTE] | [PENDIENTE] | [PENDIENTE] |
| 8 | [PENDIENTE] | [PENDIENTE] | [PENDIENTE] |
| 9 | A mano, sin IA | [PENDIENTE] | — |

### Fase 1: Base de datos y repositorios

- **Qué pedí:** implementar la fase 1, indicando los RF y PA cubiertos. Aclaré que no debía compilar ni hacer commit y que `catalogo.csv` ya existía. Después pasé a Build y escribí «Arranca fase 1».
- **Qué hizo:** añadió KSP, Room y DataStore; creó la entidad `Videojuego`, el DAO, la base de datos, los repositorios, `AppContainer` y `GameShelfApplication`. También actualizó el manifest y añadió un texto provisional en `MainActivity`.
- **Qué revisé en `/diff`:** los campos de la entidad, las operaciones del DAO, las claves de DataStore y los repositorios. Dejé Navigation y Lifecycle para la fase 2.
- **Qué falló:** detectó que `catalogo.csv` estaba en Windows-1252 y contenía valores no válidos (`Metroidvania`, `Nintendo 64`). Lo convertí a UTF-8 y corregí esos valores.
- **Resultado:** se completó la configuración de Room y DataStore, junto con los repositorios y el contenedor de dependencias. La fase quedó guardada en el commit `efc9e04` y la sesión se exportó como `sesiones/session1.md`.
- **Capturas:** ![DAO de Room con las operaciones de insertar, leer y borrar](capturas/fase1-room.png)

### Fase 2: Navegación y Biblioteca

- **Qué pedí:** crear la navegación entre Biblioteca, Perfil y Añadir juego, dejando estas dos últimas provisionales. Biblioteca debía ser la pantalla inicial y mostrar los juegos en modo lectura, con una hoja de estadísticas provisional.
- **Qué hizo:** añadió Navigation Compose y Lifecycle; creó `GameShelfNavHost`, `BibliotecaUiState`, `BibliotecaViewModel`, `PantallaBiblioteca`, `HojaEstadisticas` y `PantallaProvisional`.
- **Qué revisé en `/diff`:** las rutas, la pantalla inicial, la conexión con el repositorio y la lista de juegos. Comprobé que no se adelantasen el borrado ni la carga del CSV. También eliminó las referencias al orden de DataStore, descartadas en la versión 1.3.
- **Qué quedó pendiente:** Perfil, alta de juegos, borrado, importación del CSV y estadísticas definitivas, para sus fases correspondientes.
- **Resultado:** se completaron la navegación y la Biblioteca en modo lectura. La fase quedó guardada en el commit `ceabfc0` y la sesión se exportó como `sesiones/session2.md`.
- **Capturas:** ![Navegación entre las pantallas de GameShelf](capturas/fase2-navegacion.png)


### Fase 3: Alta de juegos

- **Qué pedí:** implementar el alta de videojuegos (RF-05), con validación del nombre, plataforma, género y valoración. También pedí que el formulario conservara los datos al girar el dispositivo.
- **Qué hizo:** creó `AnadirJuegoUiState` para representar el estado del formulario y `AnadirJuegoViewModel` para gestionar los campos, validar los datos y guardar los juegos en Room. También creó el selector desplegable reutilizable `SelectorCerrado` y la pantalla `PantallaAnadirJuego`, y conectó esta última con la navegación.
- **Qué revisé en `/diff`:** las validaciones de los campos, el guardado en Room, los selectores, las estrellas de valoración, los mensajes de error y la conservación del estado al girar el dispositivo.
- **Resultado:** la aplicación compila y el alta funciona correctamente. El juego se guarda en Room y permanece al cerrar y volver a abrir la aplicación. También se comprobó que los errores de validación aparecen correctamente y que el formulario conserva los datos al girar el dispositivo.
- **Capturas:** ![Formulario para añadir un juego](capturas/fase3-alta.png)


#### Fases 4, 7 y 8


### 3.3 Problemas y soluciones

- **`.idea/` en Git:** `.idea/gradle.xml` cambiaba en cada sesión. Lo saqué con `git rm --cached` y añadí `.idea/` a `.gitignore`.
- **Separador del CSV:** contradicción entre mi respuesta en el Plan (coma) y la v1.1 (`;`); la detectó el agente y me quedé con `;`.
- **Rutas personales:** `sesiones/session2.md` tenía rutas con mi usuario de Windows; las cambié por `<usuario>` en un commit aparte.
- [PENDIENTE: problemas de las siguientes fases.]

## 4. Funcionalidad hecha a mano

Estadísticas por género (RF-09, P-04), programadas sin IA y con OpenCode cerrado (clip 4). Toca el ViewModel y la pantalla.

- **Ficheros:** [PENDIENTE]
- **Cómo funciona:** [PENDIENTE: la `data class`, la función pura del ViewModel (qué recibe y devuelve, cómo cuenta y ordena) y la hoja con barras `Box` (cálculo del ancho y mensaje «No hay datos para mostrar»). Se actualiza sola porque la lista llega del `Flow` de Room.]
- **Dificultades:** [PENDIENTE]
- **Captura:** [PENDIENTE]

## 5. Arquitectura

| Capa | Clases | Qué hace |
|---|---|---|
| Datos | `Videojuego`, `VideojuegoDao`, `GameShelfDatabase`, `JuegosRepositorio`, `PreferenciasRepositorio` | Entidad y consultas de Room (lecturas como `Flow`); los repositorios gestionan Room, el CSV y DataStore |
| Contenedor | `AppContainer`, `GameShelfApplication` | Crea los repositorios una sola vez y los comparte |
| ViewModel | `BibliotecaViewModel`, `AnadirJuegoViewModel`, `PerfilViewModel` y sus `UiState` | Guardan el estado de cada pantalla y ejecutan las acciones |
| Interfaz | Pantallas Biblioteca, Perfil y Añadir juego, `DialogoBorrar`, `HojaEstadisticas`, `NavHost` | Muestran el estado y envían las acciones al ViewModel |

[REVISA: nombres y conexiones con el código final.]

```mermaid
flowchart TD
    A[GameShelfApplication] --> B[AppContainer]
    B --> C[JuegosRepositorio]
    B --> D[PreferenciasRepositorio]
    C --> E[(Room: VideojuegoDao)]
    C --> F[catalogo.csv]
    D --> G[(DataStore)]
    H[ViewModel + UiState] --> C
    H --> D
    I[Pantallas Compose] --> H
```

**Preguntas del clip 6:**

- **¿Por qué una factoría para los ViewModel?** Porque reciben repositorios en el constructor y Android no sabe dárselos; la `ViewModelProvider.Factory` los saca del contenedor.
- **¿Dónde se crea el contenedor?** En `GameShelfApplication` (declarada con `android:name` en el manifest), para compartir una sola base de datos y un solo DataStore. [PENDIENTE: confirma fichero y método.]
- **¿Qué hilo se usa al leer y escribir?** Uno distinto del principal, para no bloquear la interfaz. [PENDIENTE: confirma con el código si es `Dispatchers.IO` y desde dónde se lanza.]

## 6. Pruebas

Recorridas en el emulador en el clip 5. Dispositivo y versión de Android: [PENDIENTE]. Detalle completo de cada prueba en el apartado 10 de `ESPECIFICACION.md`.

| ID | RF | Prueba | Resultado esperado | Resultado |
|---|---|---|---|---|
| PA-01 | RF-02 | Primer arranque con perfil vacío | Se abre Perfil | [PENDIENTE] |
| PA-02 | RF-01 | Guardar con nombre vacío o solo espacios | Error bajo el campo; no guarda | [PENDIENTE] |
| PA-03 | RF-01 | Guardar con edad 0 y con 150 | Error en ambos casos; no guarda | [PENDIENTE] |
| PA-04 | RF-01 | Guardar nombre y edad válidos, sin opcionales | Guarda, abre Biblioteca y Atrás no vuelve | [PENDIENTE] |
| PA-05 | RF-01 | Cerrar, abrir y entrar en Perfil | Muestra los valores guardados | [PENDIENTE] |
| PA-06 | RF-03, RF-04 | Ver Biblioteca tras el primer perfil | 5 juegos del CSV y resumen correcto | [PENDIENTE] |
| PA-07 | RF-03 | Cerrar y reabrir | Los juegos siguen y no se duplican | [PENDIENTE] |
| PA-08 | RF-05 | Añadir un juego válido | Aparece y sigue al reabrir | Correcta |
| PA-09 | RF-05 | Guardar el alta sin rellenar nada | Errores en nombre, plataforma, género y valoración | Correcta |
| PA-10 | RF-05 | Girar con el alta a medias | No se pierde nada | Correcta |
| PA-11 | RF-06 | Pulsar la papelera | D-01 con el nombre del juego | [PENDIENTE] |
| PA-12 | RF-06 | Cancelar en D-01 | El juego sigue | [PENDIENTE] |
| PA-13 | RF-06 | Borrar en D-01 | Desaparece y el resumen se actualiza | [PENDIENTE] |
| PA-14 | RF-03, RF-06 | Borrar todo, cerrar y reabrir | Sigue vacía, «Todavía no hay juegos» | [PENDIENTE] |
| PA-21 | RF-09 | Estadísticas con juegos | Una barra proporcional por género | [PENDIENTE] |
| PA-22 | RF-09 | Estadísticas sin juegos | «No hay datos para mostrar», sin fallos | [PENDIENTE] |
| PA-23 | RF-04 | Biblioteca vacía | «Todavía no hay juegos» y «0 juegos · 0 terminados» | Correcta |
| PA-24 | RF-04 | Modo oscuro en todas las pantallas | Todo legible | Correcta |
| PA-25 | Todos | Revisar los textos | Todos en `strings.xml` | Correcta |
| PA-26 | Todos | `assembleDebug` | Compila sin errores | Correcta |

PA-15 a PA-20 (filtro y orden) no se hacen: RF-07 y RF-08 se descartaron en la v1.3.

## 7. Conclusiones

- **Planificación:** el agente respetó `AGENTS.md`, preguntó antes de planificar, detectó la contradicción del separador y relacionó cada fase con sus RF y PA. Algunas propuestas iban más allá de la especificación (15 juegos en el CSV, tests con dependencias nuevas, todos los campos del perfil obligatorios) y no las acepté sin leerlas. [REVISA]
- **Construcción:** [PENDIENTE: qué hizo bien y mal la IA, qué corregí yo, y Big Pickle frente a DeepSeek.]
- **Modelo local:** [PENDIENTE: qué te pareció `qwen3:8b` en tu equipo (tiempos de la sección 1, calidad) y para qué lo usarías.]
- **Lo que me llevo:** [PENDIENTE]

## 8. Enlaces a los vídeos

- Carpeta `U2a1_buceta_clips` (compartida como lector): [PENDIENTE]
- Clip 1, entorno: https://drive.google.com/file/d/1wVquG3dyi14ZMzdI7fLn0-o_qILaBdKD/view?usp=drive_link
- Clip 2, plan: https://drive.google.com/file/d/1Y4z-T9Q7ebzDUgRP7h2pUI0noN0_GGo-/view?usp=sharing
- Clip 3, revisión de un cambio: https://drive.google.com/file/d/1Zr0lajm-QhyaLYWmqksS4vzzowrrvImh/view?usp=sharing 
- Clip 4, funcionalidad a mano: [PENDIENTE]
- Clip 5, pruebas: [PENDIENTE]
- Clip 6, arquitectura: [PENDIENTE]

## Anexo: requisitos del enunciado

| Requisito | Dónde se cumple |
|---|---|
| Room: insertar, leer (`Flow`) y borrar | `Videojuego`, `VideojuegoDao` (RF-04 a RF-06) |
| DataStore | Perfil y `juegos_cargados` (RF-01, RF-03) |
| Ficheros | Lectura de `res/raw/catalogo.csv` (RF-03) |
| Dos pantallas o más con navegación | Biblioteca, Perfil y Añadir juego con `NavHost` |
| Menú desplegable | Plataforma, género y estado (P-02, P-03) |
| Diálogo de confirmación | Borrar juego (D-01) |
| Controles con validación | Apartado 7 de la especificación |
| Arquitectura de los apuntes | Sección 5 |
| `strings.xml`, modo claro y oscuro | PA-24 y PA-25 |
| Funcionalidad a mano | Estadísticas por género (sección 4, clip 4) |
