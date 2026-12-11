package com.example.gameshelf.ui.biblioteca

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.gameshelf.R

/**
 * Hoja inferior provisional de estadísticas (RF-09).
 *
 * Las barras por género se implementan a mano en la fase 9.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HojaEstadisticas(onCerrar: () -> Unit) {
    ModalBottomSheet(onDismissRequest = onCerrar) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(24.dp)
        ) {
            Text(text = stringResource(R.string.estadisticas_pendientes))
        }
    }
}
