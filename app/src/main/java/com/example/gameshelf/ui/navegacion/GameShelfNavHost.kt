package com.example.gameshelf.ui.navegacion

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringArrayResource
import androidx.compose.ui.res.stringResource
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.gameshelf.GameShelfApplication
import com.example.gameshelf.R
import com.example.gameshelf.ui.PantallaProvisional
import com.example.gameshelf.ui.anadir.AnadirJuegoViewModel
import com.example.gameshelf.ui.anadir.AnadirJuegoViewModelFactory
import com.example.gameshelf.ui.anadir.PantallaAnadirJuego
import com.example.gameshelf.ui.biblioteca.BibliotecaViewModel
import com.example.gameshelf.ui.biblioteca.BibliotecaViewModelFactory
import com.example.gameshelf.ui.biblioteca.PantallaBiblioteca

/** Rutas de navegación de la app. */
object Rutas {
    const val BIBLIOTECA = "biblioteca"
    const val PERFIL = "perfil"
    const val ANADIR = "anadir"
}

/**
 * Grafo de navegación de GameShelf.
 *
 * Arranca siempre en Biblioteca; RF-02 cambiará el destino inicial en la fase 7.
 */
@Composable
fun GameShelfNavHost(
    navController: NavHostController = rememberNavController(),
    modifier: Modifier = Modifier
) {
    NavHost(
        navController = navController,
        startDestination = Rutas.BIBLIOTECA,
        modifier = modifier
    ) {
        composable(Rutas.BIBLIOTECA) {
            val contenedor =
                (LocalContext.current.applicationContext as GameShelfApplication).contenedor
            val estadoTerminado = stringResource(R.string.estado_terminado)
            val factoria = remember(contenedor, estadoTerminado) {
                BibliotecaViewModelFactory(contenedor.juegosRepositorio, estadoTerminado)
            }
            val bibliotecaViewModel: BibliotecaViewModel = viewModel(factory = factoria)
            val uiState by bibliotecaViewModel.uiState.collectAsStateWithLifecycle()

            PantallaBiblioteca(
                uiState = uiState,
                onAbrirPerfil = { navController.navigate(Rutas.PERFIL) },
                onAbrirAnadir = { navController.navigate(Rutas.ANADIR) }
            )
        }

        composable(Rutas.PERFIL) {
            PantallaProvisional(
                titulo = stringResource(R.string.perfil_titulo),
                onVolver = { navController.popBackStack() }
            )
        }

        composable(Rutas.ANADIR) {
            val contenedor =
                (LocalContext.current.applicationContext as GameShelfApplication).contenedor
            val plataformas = stringArrayResource(R.array.plataformas).toList()
            val generos = stringArrayResource(R.array.generos).toList()
            val estados = stringArrayResource(R.array.estados).toList()
            val factoria = remember(contenedor, plataformas, generos, estados) {
                AnadirJuegoViewModelFactory(
                    contenedor.juegosRepositorio,
                    plataformas,
                    generos,
                    estados.first()
                )
            }
            val anadirJuegoViewModel: AnadirJuegoViewModel = viewModel(factory = factoria)
            val uiState by anadirJuegoViewModel.uiState.collectAsStateWithLifecycle()

            PantallaAnadirJuego(
                uiState = uiState,
                onNombreCambiar = anadirJuegoViewModel::onNombreCambiar,
                onPlataformaElegir = anadirJuegoViewModel::onPlataformaElegir,
                onGeneroElegir = anadirJuegoViewModel::onGeneroElegir,
                onEstadoElegir = anadirJuegoViewModel::onEstadoElegir,
                onValoracionElegir = anadirJuegoViewModel::onValoracionElegir,
                onGuardar = anadirJuegoViewModel::guardar,
                onVolver = { navController.popBackStack() }
            )
        }
    }
}
