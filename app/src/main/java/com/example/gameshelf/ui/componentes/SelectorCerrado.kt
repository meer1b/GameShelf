package com.example.gameshelf.ui.componentes

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuAnchorType
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

/**
 * Selector de un valor de una lista cerrada, con «Selecciona…» como opción vacía.
 *
 * Las opciones y el texto de «Selecciona…» llegan desde strings.xml; este
 * componente no escribe a mano ningún valor de las listas cerradas.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SelectorCerrado(
    etiqueta: String,
    valor: String?,
    opciones: List<String>,
    textoSelecciona: String,
    error: String?,
    onElegir: (String?) -> Unit,
    permitirVacio: Boolean = true,
    modifier: Modifier = Modifier
) {
    // El desplegable es estado de UI efímero; el valor elegido vive en el ViewModel.
    var expandido by remember { mutableStateOf(false) }
    val entradas = remember(permitirVacio, textoSelecciona, opciones) {
        if (permitirVacio) listOf(textoSelecciona) + opciones else opciones
    }

    Column(modifier = modifier.fillMaxWidth()) {
        ExposedDropdownMenuBox(
            expanded = expandido,
            onExpandedChange = { expandido = it }
        ) {
            OutlinedTextField(
                value = valor ?: textoSelecciona,
                onValueChange = {},
                label = { Text(text = etiqueta) },
                readOnly = true,
                singleLine = true,
                isError = error != null,
                trailingIcon = {
                    ExposedDropdownMenuDefaults.TrailingIcon(expanded = expandido)
                },
                colors = ExposedDropdownMenuDefaults.outlinedTextFieldColors(),
                modifier = Modifier
                    .menuAnchor(ExposedDropdownMenuAnchorType.PrimaryNotEditable)
                    .fillMaxWidth()
            )
            ExposedDropdownMenu(
                expanded = expandido,
                onDismissRequest = { expandido = false }
            ) {
                entradas.forEach { entrada ->
                    DropdownMenuItem(
                        text = { Text(text = entrada) },
                        onClick = {
                            onElegir(entrada.takeIf { permitirVacio && it != textoSelecciona })
                            expandido = false
                        }
                    )
                }
            }
        }
        if (error != null) {
            TextoError(texto = error)
        }
    }
}

/** Texto de error bajo un campo, con el color de error del tema. */
@Composable
fun TextoError(texto: String, modifier: Modifier = Modifier) {
    Text(
        text = texto,
        color = MaterialTheme.colorScheme.error,
        style = MaterialTheme.typography.bodySmall,
        modifier = modifier.padding(start = 16.dp, top = 4.dp)
    )
}
