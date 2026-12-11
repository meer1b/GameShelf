package com.example.gameshelf.data

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * Juego guardado en la biblioteca personal.
 *
 * Los campos de plataforma, género y estado usan los valores cerrados de la especificación.
 */
@Entity(tableName = "videojuegos")
data class Videojuego(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0L,
    val nombre: String,
    val plataforma: String,
    val genero: String,
    val estado: String,
    val valoracion: Int
)
