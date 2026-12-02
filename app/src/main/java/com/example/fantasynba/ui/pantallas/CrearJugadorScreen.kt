package com.example.fantasynba.ui.pantallas

import android.widget.Toast
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Slider
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.fantasynba.R
import com.example.fantasynba.data.JugadoresData
import com.example.fantasynba.model.Jugador
import com.example.fantasynba.shared.CrearViewModel
import com.example.fantasynba.ui.componentes.Desplegable
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.TimeZone

// si jugadorAEditar es null es crear, si no es editar
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CrearJugadorScreen(
    jugadorAEditar: Jugador?,
    onVolver: (Jugador?) -> Unit,
    crearViewModel: CrearViewModel = viewModel()
) {
    val context = LocalContext.current
    val formulario by crearViewModel.formulario.collectAsStateWithLifecycle()
    val estadoFecha = rememberDatePickerState()

    // al entrar relleno (o limpio) el formulario
    LaunchedEffect(jugadorAEditar?.id) {
        crearViewModel.empezar(jugadorAEditar)
    }

    // al volver atras se guarda el jugador (si esta todo relleno)
    val volver = {
        val jugador = crearViewModel.construirJugador()
        if (jugador == null) {
            Toast.makeText(context, context.getString(R.string.faltan_datos), Toast.LENGTH_SHORT).show()
        } else {
            Toast.makeText(context, context.getString(R.string.jugador_guardado), Toast.LENGTH_SHORT).show()
        }
        onVolver(jugador)
    }

    BackHandler {
        volver()
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            IconButton(onClick = { volver() }) {
                Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = null)
            }
            Text(
                if (jugadorAEditar == null) stringResource(R.string.nuevo_jugador) else stringResource(R.string.editar_jugador),
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold
            )
        }

        Desplegable(stringResource(R.string.elige_nombre), JugadoresData.nombres, formulario.nombre) {
            crearViewModel.cambiarNombre(it)
        }

        Desplegable(stringResource(R.string.elige_equipo), JugadoresData.equipos, formulario.equipo) {
            crearViewModel.cambiarEquipo(it)
        }

        // se pueden marcar varias posiciones
        Text(stringResource(R.string.elige_posiciones))
        Column {
            JugadoresData.posiciones.forEach { posicion ->
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { crearViewModel.cambiarPosicion(posicion) }
                ) {
                    RadioButton(
                        selected = posicion in formulario.posiciones,
                        onClick = { crearViewModel.cambiarPosicion(posicion) }
                    )
                    Text(posicion)
                }
            }
        }

        Text(stringResource(R.string.puntos_partido))
        Row(verticalAlignment = Alignment.CenterVertically) {
            Slider(
                value = formulario.puntos,
                onValueChange = { crearViewModel.cambiarPuntos(it) },
                valueRange = 0f..100f,
                steps = 99,
                modifier = Modifier.weight(1f)
            )
            Text("${formulario.puntos.toInt()}", modifier = Modifier.padding(start = 8.dp), fontSize = 18.sp)
        }

        Desplegable(stringResource(R.string.elige_rival), JugadoresData.equipos, formulario.rival) {
            crearViewModel.cambiarRival(it)
        }

        Text(stringResource(R.string.fecha_partido))
        Row(verticalAlignment = Alignment.CenterVertically) {
            OutlinedButton(onClick = { crearViewModel.mostrarCalendario(true) }) {
                Icon(Icons.Default.DateRange, contentDescription = null)
                Spacer(modifier = Modifier.width(8.dp))
                Text(stringResource(R.string.elegir_fecha))
            }
            Spacer(modifier = Modifier.width(16.dp))
            Text(if (formulario.fecha == "") stringResource(R.string.sin_fecha) else formulario.fecha, fontSize = 18.sp)
        }

        // la foto es opcional, si se deja vacio usa la que tengo en el movil
        OutlinedTextField(
            state = crearViewModel.urlImagen,
            label = { Text(stringResource(R.string.url_imagen)) },
            modifier = Modifier.fillMaxWidth()
        )
    }

    if (formulario.mostrarCalendario) {
        DatePickerDialog(
            onDismissRequest = { crearViewModel.mostrarCalendario(false) },
            confirmButton = {
                TextButton(onClick = {
                    val millis = estadoFecha.selectedDateMillis
                    if (millis != null) {
                        crearViewModel.cambiarFecha(convertirFecha(millis))
                    } else {
                        crearViewModel.mostrarCalendario(false)
                    }
                }) {
                    Text(stringResource(R.string.ok))
                }
            },
            dismissButton = {
                TextButton(onClick = { crearViewModel.mostrarCalendario(false) }) {
                    Text(stringResource(R.string.cancelar))
                }
            }
        ) {
            DatePicker(state = estadoFecha)
        }
    }
}

// el DatePicker devuelve milisegundos, lo paso a texto dd/MM/yyyy
fun convertirFecha(millis: Long): String {
    val formato = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())
    formato.timeZone = TimeZone.getTimeZone("UTC")
    return formato.format(Date(millis))
}
