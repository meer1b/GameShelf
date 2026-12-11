package com.example.gameshelf.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

/** Base de datos local con los juegos de la biblioteca. */
@Database(entities = [Videojuego::class], version = 1, exportSchema = false)
abstract class GameShelfDatabase : RoomDatabase() {

    abstract fun videojuegoDao(): VideojuegoDao

    companion object {
        @Volatile
        private var instancia: GameShelfDatabase? = null

        /** Devuelve la única instancia de la base de datos. */
        fun obtener(context: Context): GameShelfDatabase =
            instancia ?: synchronized(this) {
                instancia ?: Room.databaseBuilder(
                    context.applicationContext,
                    GameShelfDatabase::class.java,
                    "gameshelf.db"
                ).build().also { instancia = it }
            }
    }
}
