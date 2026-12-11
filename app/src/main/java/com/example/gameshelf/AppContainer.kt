package com.example.gameshelf

import android.content.Context
import com.example.gameshelf.data.GameShelfDatabase
import com.example.gameshelf.data.JuegosRepositorio
import com.example.gameshelf.data.PreferenciasRepositorio
import com.example.gameshelf.data.dataStore

/**
 * Contenedor manual de dependencias: crea una sola vez la base de datos y los repositorios.
 */
class AppContainer(context: Context) {

    private val baseDatos = GameShelfDatabase.obtener(context)

    val juegosRepositorio = JuegosRepositorio(baseDatos.videojuegoDao())

    val preferenciasRepositorio = PreferenciasRepositorio(context.dataStore)
}
