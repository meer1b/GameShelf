package com.example.gameshelf.data

import kotlinx.coroutines.flow.Flow

/** Repositorio de los juegos guardados en Room. */
class JuegosRepositorio(private val dao: VideojuegoDao) {

    /** Lista observable de todos los juegos. */
    val juegos: Flow<List<Videojuego>> = dao.observarTodos()

    /** Inserta uno o varios juegos. */
    suspend fun insertar(juegos: List<Videojuego>) {
        dao.insertar(juegos)
    }

    /** Borra el juego indicado. */
    suspend fun borrar(id: Long) {
        dao.borrarPorId(id)
    }
}
