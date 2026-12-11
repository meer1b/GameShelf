package com.example.gameshelf.ui.biblioteca

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.gameshelf.data.JuegosRepositorio
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn

/**
 * Observa los juegos de Room y prepara el estado de la biblioteca.
 *
 * El texto de «Terminado» llega desde los recursos para no repetir a mano
 * los valores de las listas cerradas.
 */
class BibliotecaViewModel(
    juegosRepositorio: JuegosRepositorio,
    private val estadoTerminado: String
) : ViewModel() {

    val uiState: StateFlow<BibliotecaUiState> = juegosRepositorio.juegos
        .map { juegos ->
            val ordenados = juegos.sortedBy { it.nombre.lowercase() }
            BibliotecaUiState(
                cargando = false,
                juegos = ordenados,
                total = ordenados.size,
                terminados = ordenados.count { it.estado == estadoTerminado }
            )
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = BibliotecaUiState()
        )
}

/**
 * Factoría del [BibliotecaViewModel]: le entrega el repositorio y el texto
 * del estado terminado, que Android no puede inyectar por su cuenta.
 */
class BibliotecaViewModelFactory(
    private val juegosRepositorio: JuegosRepositorio,
    private val estadoTerminado: String
) : ViewModelProvider.Factory {

    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(BibliotecaViewModel::class.java)) {
            return BibliotecaViewModel(juegosRepositorio, estadoTerminado) as T
        }
        throw IllegalArgumentException("ViewModel desconocido: ${modelClass.name}")
    }
}
