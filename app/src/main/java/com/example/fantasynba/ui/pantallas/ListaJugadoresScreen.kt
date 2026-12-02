package com.example.fantasynba.ui.pantallas

import android.Manifest
import android.content.pm.PackageManager
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.text.input.clearText
import androidx.compose.foundation.text.input.setTextAndPlaceCursorAtEnd
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Logout
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Sms
import androidx.compose.material.icons.filled.SportsBasketball
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.ExpandedFullScreenSearchBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.ListItem
import androidx.compose.material3.SearchBar
import androidx.compose.material3.SearchBarDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.rememberSearchBarState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.content.ContextCompat
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.fantasynba.R
import com.example.fantasynba.data.JugadoresData
import com.example.fantasynba.model.Jugador
import com.example.fantasynba.shared.ListaViewModel
import com.example.fantasynba.ui.componentes.BotonFlotante
import com.example.fantasynba.ui.componentes.DialogoBorrar
import com.example.fantasynba.ui.componentes.DialogoSms
import com.example.fantasynba.ui.componentes.TarjetaJugador
import com.example.fantasynba.utils.FuncionesUtiles
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ListaJugadoresScreen(
    jugadores: List<Jugador>,
    onAnadir: () -> Unit,
    onBorrar: (List<String>) -> Unit,
    onJugadorPulsado: (String) -> Unit,
    onCerrarSesion: () -> Unit,
    listaViewModel: ListaViewModel = viewModel()
) {
    val estado by listaViewModel.estado.collectAsStateWithLifecycle()
    val context = LocalContext.current

    val estadoBarra = rememberSearchBarState()
    val estadoTexto = listaViewModel.textoBusqueda
    val scope = rememberCoroutineScope()

    // si no hay nada buscado salen todos
    val jugadoresFiltrados = jugadores.filter { it.equipo.startsWith(estado.equipoBuscado, ignoreCase = true) }
    val mensajeSms = FuncionesUtiles.mensajeMejorJugador(jugadores)

    val enviarSms = {
        val numero = listaViewModel.telefono.text.toString()
        if (numero.isBlank()) {
            Toast.makeText(context, context.getString(R.string.sms_sin_numero), Toast.LENGTH_SHORT).show()
        } else {
            FuncionesUtiles.enviarSms(context, numero, mensajeSms)
            Toast.makeText(context, context.getString(R.string.sms_enviado), Toast.LENGTH_SHORT).show()
            listaViewModel.mostrarSms(false)
        }
    }

    // pide el permiso de SMS si no lo tiene
    val pedirPermiso = rememberLauncherForActivityResult(ActivityResultContracts.RequestPermission()) { concedido ->
        if (concedido) {
            enviarSms()
        } else {
            Toast.makeText(context, context.getString(R.string.sms_sin_permiso), Toast.LENGTH_SHORT).show()
        }
    }

    Box(modifier = Modifier.fillMaxSize()) {
        Column(modifier = Modifier.fillMaxSize()) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    stringResource(R.string.titulo_lista),
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier
                        .weight(1f)
                        .padding(8.dp)
                )
                IconButton(onClick = { listaViewModel.mostrarSms(true) }) {
                    Icon(Icons.Default.Sms, contentDescription = stringResource(R.string.sms_titulo))
                }
                IconButton(onClick = onCerrarSesion) {
                    Icon(Icons.AutoMirrored.Filled.Logout, contentDescription = stringResource(R.string.cerrar_sesion))
                }
            }

            SearchBar(
                state = estadoBarra,
                inputField = {
                    SearchBarDefaults.InputField(
                        textFieldState = estadoTexto,
                        searchBarState = estadoBarra,
                        onSearch = {
                            listaViewModel.buscarEquipo(estadoTexto.text.toString())
                            scope.launch { estadoBarra.animateToCollapsed() }
                        },
                        placeholder = { Text(stringResource(R.string.buscar_equipo)) },
                        leadingIcon = { Icon(Icons.Default.SportsBasketball, contentDescription = null) },
                        trailingIcon = {
                            if (estadoTexto.text.isNotEmpty()) {
                                IconButton(onClick = {
                                    estadoTexto.clearText()
                                    listaViewModel.buscarEquipo("")
                                }) {
                                    Icon(Icons.Default.Close, contentDescription = null)
                                }
                            }
                        }
                    )
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 8.dp)
            )

            ExpandedFullScreenSearchBar(
                state = estadoBarra,
                inputField = {
                    SearchBarDefaults.InputField(
                        textFieldState = estadoTexto,
                        searchBarState = estadoBarra,
                        onSearch = {
                            listaViewModel.buscarEquipo(estadoTexto.text.toString())
                            scope.launch { estadoBarra.animateToCollapsed() }
                        },
                        placeholder = { Text(stringResource(R.string.buscar_equipo)) },
                        leadingIcon = { Icon(Icons.Default.SportsBasketball, contentDescription = null) }
                    )
                }
            ) {
                val equiposFiltrados = JugadoresData.equipos.filter {
                    it.startsWith(estadoTexto.text.toString(), ignoreCase = true)
                }
                LazyColumn(modifier = Modifier.fillMaxSize()) {
                    items(equiposFiltrados) { equipo ->
                        ListItem(
                            headlineContent = { Text(equipo) },
                            leadingContent = { Icon(Icons.Default.Star, contentDescription = null) },
                            modifier = Modifier.clickable {
                                estadoTexto.setTextAndPlaceCursorAtEnd(equipo)
                                listaViewModel.buscarEquipo(equipo)
                                scope.launch { estadoBarra.animateToCollapsed() }
                            }
                        )
                    }
                }
            }

            if (jugadores.isEmpty()) {
                Text(stringResource(R.string.lista_vacia), modifier = Modifier.padding(16.dp))
            }

            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(top = 8.dp, bottom = 90.dp)
            ) {
                items(jugadoresFiltrados, key = { it.id }) { jugador ->
                    TarjetaJugador(
                        jugador = jugador,
                        modoBorrado = estado.modoBorrado,
                        marcado = jugador.id in estado.marcados,
                        onMarcar = { marcado -> listaViewModel.marcar(jugador.id, marcado) },
                        onPulsar = {
                            if (!estado.modoBorrado) onJugadorPulsado(jugador.id)
                        }
                    )
                }
            }
        }

        BotonFlotante(
            texto = stringResource(R.string.boton_add),
            icono = Icons.Default.Add,
            activo = !estado.modoBorrado,
            onClick = onAnadir,
            modifier = Modifier
                .align(Alignment.BottomStart)
                .padding(16.dp)
        )

        BotonFlotante(
            texto = stringResource(R.string.boton_delete),
            icono = Icons.Default.Delete,
            activo = true,
            onClick = { listaViewModel.pulsarBorrar() },
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(16.dp)
        )
    }

    if (estado.mostrarDialogoBorrar) {
        DialogoBorrar(
            onConfirmar = {
                onBorrar(estado.marcados)
                listaViewModel.terminarBorrado()
            },
            onCancelar = { listaViewModel.terminarBorrado() }
        )
    }

    if (estado.mostrarDialogoSms) {
        DialogoSms(
            telefono = listaViewModel.telefono,
            mensaje = mensajeSms,
            onEnviar = {
                if (ContextCompat.checkSelfPermission(context, Manifest.permission.SEND_SMS) == PackageManager.PERMISSION_GRANTED) {
                    enviarSms()
                } else {
                    pedirPermiso.launch(Manifest.permission.SEND_SMS)
                }
            },
            onCancelar = { listaViewModel.mostrarSms(false) }
        )
    }
}
