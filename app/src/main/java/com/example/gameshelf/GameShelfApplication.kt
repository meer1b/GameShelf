package com.example.gameshelf

import android.app.Application

/** Punto de entrada de la app; conserva el contenedor de dependencias. */
class GameShelfApplication : Application() {

    lateinit var contenedor: AppContainer
        private set

    override fun onCreate() {
        super.onCreate()
        contenedor = AppContainer(this)
    }
}
