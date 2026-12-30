package com.example.gameshelf.ui.anadir

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringArrayResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.unit.dp
import com.example.gameshelf.R
import com.example.gameshelf.ui.componentes.SelectorCerrado
import com.example.gameshelf.ui.componentes.TextoError

/**
 * P-03: formulario de alta de videojuegos (RF-05).
 *
 * La pantalla solo lee el estado que recibe y envía acciones al ViewModel;
 * el contenido del formulario no se guarda en remember, sino en el UiState.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PantallaAnadirJuego(
    uiState: AnadirJuegoUiState,
    onNombreCambiar: (String) -> Unit,
    onPlataformaElegir: (String?) -> Unit,
    onGeneroElegir: (String?) -> Unit,
    onEstadoElegir: (String) -> Unit,
    onValoracionElegir: (Int) -> Unit,
    onGuardar: () -> Unit,
    onVolver: () -> Unit,
    modifier: Modifier = Modifier
) {
    val plataformas = stringArrayResource(R.array.plataformas).toList()
    val generos = stringArrayResource(R.array.generos).toList()
    val estados = stringArrayResource(R.array.estados).toList()
    val selecciona = stringResource(R.string.selecciona)

    // Vuelve a Biblioteca solo cuando la inserción en Room ha terminado.
    LaunchedEffect(uiState.guardado) {
        if (uiState.guardado) onVolver()
    }

    Scaffold(
        modifier = modifier.fillMaxSize(),
        topBar = {
            TopAppBar(
                title = { Text(text = stringResource(R.string.anadir_juego)) },
                navigationIcon = {
                    IconButton(onClick = onVolver) {
                        Icon(
                            imageVector = ImageVector.vectorResource(R.drawable.ic_atras),
                            contentDescription = stringResource(R.string.volver)
                        )
                    }
                }
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Column(modifier = Modifier.fillMaxWidth()) {
                OutlinedTextField(
                    value = uiState.nombre,
                    onValueChange = onNombreCambiar,
                    label = { Text(text = stringResource(R.string.campo_nombre_juego)) },
                    singleLine = true,
                    isError = uiState.errorNombre,
                    keyboardOptions = KeyboardOptions(imeAction = ImeAction.Next),
                    modifier = Modifier.fillMaxWidth()
                )
                if (uiState.errorNombre) {
                    TextoError(texto = stringResource(R.string.error_nombre_juego))
                }
            }

            SelectorCerrado(
                etiqueta = stringResource(R.string.campo_plataforma),
                valor = uiState.plataforma,
                opciones = plataformas,
                textoSelecciona = selecciona,
                error = stringResource(R.string.error_plataforma).takeIf { uiState.errorPlataforma },
                onElegir = onPlataformaElegir
            )

            SelectorCerrado(
                etiqueta = stringResource(R.string.campo_genero),
                valor = uiState.genero,
                opciones = generos,
                textoSelecciona = selecciona,
                error = stringResource(R.string.error_genero).takeIf { uiState.errorGenero },
                onElegir = onGeneroElegir
            )

            SelectorCerrado(
                etiqueta = stringResource(R.string.campo_estado),
                valor = uiState.estado,
                opciones = estados,
                textoSelecciona = selecciona,
                permitirVacio = false,
                error = null,
                onElegir = { opcion -> opcion?.let(onEstadoElegir) }
            )

            Column(modifier = Modifier.fillMaxWidth()) {
                Text(
                    text = stringResource(R.string.campo_valoracion),
                    style = MaterialTheme.typography.bodyLarge
                )
                Spacer(modifier = Modifier.height(8.dp))
                FilaEstrellas(
                    valoracion = uiState.valoracion,
                    onElegir = onValoracionElegir
                )
                if (uiState.errorValoracion) {
                    TextoError(texto = stringResource(R.string.error_valoracion))
                }
            }

            if (uiState.errorInsercion) {
                TextoError(texto = stringResource(R.string.error_guardar_juego))
            }

            Button(
                onClick = onGuardar,
                enabled = !uiState.guardando,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(text = stringResource(R.string.guardar))
            }
        }
    }
}

/** Selector de 1 a 5 estrellas sin valor por defecto. */
@Composable
private fun FilaEstrellas(
    valoracion: Int?,
    onElegir: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    val estrella = stringResource(R.string.estrella)
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        (1..5).forEach { numero ->
            val descripcion = stringResource(R.string.valoracion_estrellas, numero)
            val seleccionada = numero <= (valoracion ?: 0)
            IconButton(
                onClick = { onElegir(numero) },
                modifier = Modifier
                    .weight(1f)
                    .semantics(mergeDescendants = true) {
                        contentDescription = descripcion
                    }
            ) {
                Text(
                    text = estrella,
                    style = MaterialTheme.typography.headlineMedium,
                    color = if (seleccionada) {
                        MaterialTheme.colorScheme.primary
                    } else {
                        MaterialTheme.colorScheme.onSurface.copy(alpha = 0.3f)
                    }
                )
            }
        }
    }
}
