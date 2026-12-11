package com.example.gameshelf.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.core.stringSetPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

/** Único DataStore de la app. */
val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "preferencias")

/**
 * Preferencias del perfil y la marca de carga del CSV.
 */
class PreferenciasRepositorio(private val dataStore: DataStore<Preferences>) {

    val nombre: Flow<String?> = dataStore.data.map { it[CLAVE_NOMBRE] }

    val edad: Flow<Int?> = dataStore.data.map { it[CLAVE_EDAD] }

    val plataforma: Flow<String?> = dataStore.data.map { it[CLAVE_PLATAFORMA] }

    val generosFavoritos: Flow<Set<String>> =
        dataStore.data.map { it[CLAVE_GENEROS_FAVORITOS] ?: emptySet() }

    val juegosCargados: Flow<Boolean> = dataStore.data.map { it[CLAVE_JUEGOS_CARGADOS] ?: false }

    /** Guarda el perfil completo; si un campo opcional no se elige, se elimina. */
    suspend fun guardarPerfil(
        nombre: String,
        edad: Int,
        plataforma: String?,
        generosFavoritos: Set<String>
    ) {
        dataStore.edit { preferencias ->
            preferencias[CLAVE_NOMBRE] = nombre
            preferencias[CLAVE_EDAD] = edad
            if (plataforma == null) {
                preferencias.remove(CLAVE_PLATAFORMA)
            } else {
                preferencias[CLAVE_PLATAFORMA] = plataforma
            }
            if (generosFavoritos.isEmpty()) {
                preferencias.remove(CLAVE_GENEROS_FAVORITOS)
            } else {
                preferencias[CLAVE_GENEROS_FAVORITOS] = generosFavoritos
            }
        }
    }

    /** Marca que el catálogo del CSV ya está insertado en Room. */
    suspend fun marcarJuegosCargados() {
        dataStore.edit { preferencias -> preferencias[CLAVE_JUEGOS_CARGADOS] = true }
    }

    companion object {
        private val CLAVE_NOMBRE = stringPreferencesKey("nombre")
        private val CLAVE_EDAD = intPreferencesKey("edad")
        private val CLAVE_PLATAFORMA = stringPreferencesKey("plataforma")
        private val CLAVE_GENEROS_FAVORITOS = stringSetPreferencesKey("generos_favoritos")
        private val CLAVE_JUEGOS_CARGADOS = booleanPreferencesKey("juegos_cargados")
    }
}
