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

/**
 * Lógica del alta de videojuegos (P-03, RF-05).
 *
 * Las listas cerradas y el estado por defecto llegan de strings.xml a través
 * de la factoría; así el código no repite ninguno de sus valores.
 */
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
     * Aplica las validaciones del apartado 7 y, si pasan, inserta el juego.
     * La longitud del nombre se comprueba sobre el texto sin recortar (1..60)
     * junto con la regla de que no esté en blanco; el recorte se aplica solo
     * al guardar, para no almacenar espacios sobrantes.
     */
    fun guardar() {
        val actual = _uiState.value
        if (actual.guardando || actual.guardado) return
        _uiState.update { it.copy(errorInsercion = false) }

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
        _uiState.update { it.copy(guardando = true) }
        viewModelScope.launch {
            try {
                // La operación suspendida de Room se ejecuta fuera del hilo principal.
                juegosRepositorio.insertar(listOf(juego))
                _uiState.update { it.copy(guardando = false, guardado = true) }
            } catch (error: Exception) {
                // Si falla la inserción, se permite reintentar y se avisa en la pantalla.
                _uiState.update { it.copy(guardando = false, errorInsercion = true) }
            }
        }
    }
}

/**
 * Factoría del [AnadirJuegoViewModel]: entrega el repositorio y las listas
 * cerradas leídas de los recursos, que Android no puede inyectar por su cuenta.
 */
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
