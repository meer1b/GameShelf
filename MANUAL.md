# Manual: GameShelf

Proyecto propio con IA local. Unidad 2, PMDM. Autora: María.

## 1. Entorno

- **Equipo:** Windows 11. 16GB RAM y 4GB GPU
- **Instalación de Ollama:** instalador oficial para Windows. Se ejecuta desde la bandeja del sistema.
- **Modelo local:** `qwen3:8b`, descargado con `ollama pull qwen3:8b`.
- **Contexto:** valor de OLLAMA_CONTEXT_LENGTH A 8K, para que use lo máximo de GPU posible.
- **Comprobación con `ollama ps`:** [PENDIENTE: columnas CONTEXT y PROCESSOR tal como salieron]
- **Rendimiento del modelo local:** las tres pruebas de la sección 3 tardaron entre 1 min 58 s y 10 min 29 s. La lectura del proyecto fue la más lenta (8 min 17 s) y la creación de un fichero la más rápida (1 min 58 s). Detalle en la sección 3.
- **Modelos usados para desarrollar la app:** Big Pickle y DeepSeek
- **Clip 1 (entorno):** grabado.

## 2. Especificación

[PENDIENTE: qué propuso la IA en ESPECIFICACION.md y qué cambiaste tú, y por qué]

## 3. Construcción

### Pruebas con el modelo local

- **Prueba 1, lectura del proyecto (Plan):** tiempo 8 min 17 s. Prompt: ¿De qué trata este proyecto? Responde en pocas líneas
- **Prueba 2, creación de fichero (Build):** tiempo 1 min 58 s. Prompt: Crea un fichero prueba.txt con el texto hola
- **Prueba 3, cambio pequeño (Build):** tiempo 10 min 29 s. Prompt: Añade en strings.xml un texto de bienvenida con el texto hola

### Errores y soluciones

[PENDIENTE: qué falló durante el proceso y cómo lo resolviste]

## 4. Funcionalidad hecha a mano

[PENDIENTE: función de estadísticas por género y barras con `Box`: nombre del fichero, qué hace cada parte]

## 5. Arquitectura

[PENDIENTE: clases por capa: entidades y DAO, repositorios, AppContainer, ViewModel con UiState y pantallas]

## 6. Pruebas

[PENDIENTE: tabla de pruebas de ESPECIFICACION.md con el resultado de cada una]

## 7. Conclusiones

[PENDIENTE: qué hizo bien y qué hizo mal la IA, qué corregiste tú y qué te pareció el modelo local en tu equipo]

## 8. Enlaces a los vídeos

- Clip 1, entorno: https://drive.google.com/file/d/1wVquG3dyi14ZMzdI7fLn0-o_qILaBdKD/view?usp=drive_link 
- Clip 2, plan: [PENDIENTE]
- Clip 3, revisar un cambio: [PENDIENTE]
- Clip 4, funcionalidad a mano: [PENDIENTE]
- Clip 5, pruebas en emulador: [PENDIENTE]