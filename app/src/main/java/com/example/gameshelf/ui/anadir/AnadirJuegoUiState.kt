package com.example.gameshelf.ui.anadir

/**
 * Estado del formulario de P-03 (Añadir juego).
 *
 * Vive en el ViewModel para conservarse al girar el dispositivo. Los errores
 * son indicadores: sus textos se resuelven en la pantalla desde strings.xml.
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
    val errorInsercion: Boolean = false,
    val guardando: Boolean = false,
    val guardado: Boolean = false
)
