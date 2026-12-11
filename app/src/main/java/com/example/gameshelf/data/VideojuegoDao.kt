package com.example.gameshelf.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

/** Acceso a la tabla de juegos. */
@Dao
interface VideojuegoDao {

    /** Inserta uno o varios juegos de una vez (carga del CSV y alta de juego). */
    @Insert
    suspend fun insertar(juegos: List<Videojuego>)

    /** Observa todos los juegos; la biblioteca los ordena por nombre en el ViewModel. */
    @Query("SELECT * FROM videojuegos")
    fun observarTodos(): Flow<List<Videojuego>>

    /** Borra un juego por su identificador. */
    @Query("DELETE FROM videojuegos WHERE id = :id")
    suspend fun borrarPorId(id: Long)
}
