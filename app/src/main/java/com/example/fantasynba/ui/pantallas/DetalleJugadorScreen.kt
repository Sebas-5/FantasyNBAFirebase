package com.example.fantasynba.ui.pantallas

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.Button
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.fantasynba.R
import com.example.fantasynba.data.JugadoresData
import com.example.fantasynba.model.Jugador
import com.example.fantasynba.ui.componentes.FotoJugador
import com.example.fantasynba.ui.theme.colorEquipo
import java.util.Locale

@Composable
fun DetalleJugadorScreen(
    jugador: Jugador,
    jugadores: List<Jugador>,
    puedeEditar: Boolean,
    onEditar: () -> Unit
) {
    // todos los partidos que hay apuntados de este jugador
    val partidos = jugadores.filter { it.nombre == jugador.nombre }
    val media = partidos.map { it.puntos }.average()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
    ) {
        Text(
            "${jugador.nombre} - ${jugador.equipo}",
            color = Color.White,
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier
                .fillMaxWidth()
                .background(colorEquipo(jugador.equipo))
                .padding(12.dp)
        )

        FotoJugador(
            jugador = jugador,
            modifier = Modifier
                .fillMaxWidth()
                .height(350.dp)
        )

        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(stringResource(R.string.partidos_jugados, partidos.size), fontSize = 18.sp)
            Text(
                stringResource(R.string.media_puntos, String.format(Locale.getDefault(), "%.2f", media)),
                fontSize = 18.sp
            )
            Text(
                stringResource(R.string.puntos_este_partido, jugador.rival, jugador.fecha, jugador.puntos),
                fontSize = 18.sp
            )
            Text("Posiciones: " + jugador.posiciones.joinToString(" - "), fontSize = 18.sp)

            val creador = if (jugador.emailCreador == "") stringResource(R.string.creador_desconocido) else jugador.emailCreador
            Text(stringResource(R.string.creado_por, creador), fontStyle = FontStyle.Italic)

            // solo puede editar el que lo ha creado
            if (puedeEditar) {
                Button(onClick = onEditar) {
                    Icon(Icons.Default.Edit, contentDescription = null)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(stringResource(R.string.editar_jugador))
                }
            } else {
                Text(stringResource(R.string.no_puedes_editar), color = Color.Gray)
            }

            HorizontalDivider()

            Text(
                stringResource(JugadoresData.descripcionJugador(jugador.nombre)),
                textAlign = TextAlign.Justify
            )
        }
    }
}
