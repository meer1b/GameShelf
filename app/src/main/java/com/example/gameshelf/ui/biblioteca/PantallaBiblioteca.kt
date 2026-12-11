package com.example.gameshelf.ui.biblioteca

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.ListItem
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.unit.dp
import com.example.gameshelf.R
import com.example.gameshelf.data.Videojuego

/**
 * P-01: Biblioteca en modo lectura.
 *
 * La pantalla solo lee el estado que recibe y avisa de las acciones; no
 * modifica datos ni conoce Room.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PantallaBiblioteca(
    uiState: BibliotecaUiState,
    onAbrirPerfil: () -> Unit,
    onAbrirAnadir: () -> Unit,
    modifier: Modifier = Modifier
) {
    var mostrarEstadisticas by rememberSaveable { mutableStateOf(false) }

    Scaffold(
        modifier = modifier.fillMaxSize(),
        topBar = {
            TopAppBar(
                title = { Text(text = stringResource(R.string.biblioteca_titulo)) },
                actions = {
                    TextButton(onClick = { mostrarEstadisticas = true }) {
                        Text(text = stringResource(R.string.estadisticas))
                    }
                    IconButton(onClick = onAbrirPerfil) {
                        Icon(
                            imageVector = ImageVector.vectorResource(R.drawable.ic_perfil),
                            contentDescription = stringResource(R.string.abrir_perfil)
                        )
                    }
                }
            )
        },
        floatingActionButton = {
            FloatingActionButton(onClick = onAbrirAnadir) {
                Icon(
                    imageVector = ImageVector.vectorResource(R.drawable.ic_anadir),
                    contentDescription = stringResource(R.string.anadir_juego)
                )
            }
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize()
        ) {
            Text(
                text = stringResource(
                    R.string.resumen_biblioteca,
                    uiState.total,
                    uiState.terminados
                ),
                style = MaterialTheme.typography.titleMedium,
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
            )

            when {
                uiState.cargando -> {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        CircularProgressIndicator()
                    }
                }

                uiState.juegos.isEmpty() -> {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(text = stringResource(R.string.biblioteca_vacia))
                    }
                }

                else -> {
                    LazyColumn(
                        modifier = Modifier.fillMaxSize(),
                        // Deja hueco para que el FAB no tape la última fila.
                        contentPadding = PaddingValues(bottom = 88.dp)
                    ) {
                        items(items = uiState.juegos, key = { juego -> juego.id }) { juego ->
                            FilaJuego(juego = juego)
                            HorizontalDivider()
                        }
                    }
                }
            }
        }
    }

    if (mostrarEstadisticas) {
        HojaEstadisticas(onCerrar = { mostrarEstadisticas = false })
    }
}

/** Una fila de la biblioteca: nombre, plataforma, género, estado y estrellas. */
@Composable
private fun FilaJuego(juego: Videojuego) {
    ListItem(
        headlineContent = { Text(text = juego.nombre) },
        supportingContent = {
            Text(
                text = stringResource(
                    R.string.detalle_juego,
                    juego.plataforma,
                    juego.genero,
                    juego.estado
                )
            )
        },
        trailingContent = {
            Text(text = stringResource(R.string.estrella).repeat(juego.valoracion))
        }
    )
}
