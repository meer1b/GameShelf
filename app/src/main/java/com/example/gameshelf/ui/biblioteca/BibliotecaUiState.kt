package com.example.gameshelf.ui.biblioteca

import com.example.gameshelf.data.Videojuego

/**
 * Estado de la pantalla de Biblioteca.
 *
 * Mientras Room no ha emitido la primera lista, [cargando] es true.
 */
data class BibliotecaUiState(
    val cargando: Boolean = true,
    val juegos: List<Videojuego> = emptyList(),
    val total: Int = 0,
    val terminados: Int = 0
)
