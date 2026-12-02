package com.example.fantasynba.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import com.example.fantasynba.shared.JugadoresViewModel
import com.example.fantasynba.ui.pantallas.CrearJugadorScreen
import com.example.fantasynba.ui.pantallas.DetalleJugadorScreen
import com.example.fantasynba.ui.pantallas.ListaJugadoresScreen

@Composable
fun AppNavigation(
    onCerrarSesion: () -> Unit,
    jugadoresViewModel: JugadoresViewModel = viewModel()
) {
    // la lista viene del ViewModel (que escucha Firestore) y se baja a las pantallas
    // a las pantallas les paso el estado y lambdas, nunca el ViewModel
    val jugadores by jugadoresViewModel.jugadores.collectAsStateWithLifecycle()

    val pila = rememberNavBackStack(ListaKey)

    NavDisplay(
        backStack = pila,
        onBack = { pila.removeLastOrNull() },
        entryProvider = entryProvider {

            entry<ListaKey> {
                ListaJugadoresScreen(
                    jugadores = jugadores,
                    onAnadir = { pila.add(CrearKey) },
                    onBorrar = { ids -> jugadoresViewModel.borrarJugadores(ids) },
                    onJugadorPulsado = { id -> pila.add(DetalleKey(id)) },
                    onCerrarSesion = {
                        jugadoresViewModel.cerrarSesion()
                        onCerrarSesion()
                    }
                )
            }

            entry<CrearKey> {
                CrearJugadorScreen(
                    jugadorAEditar = null,
                    onVolver = { nuevo ->
                        if (nuevo != null) {
                            jugadoresViewModel.anadirJugador(nuevo)
                        }
                        pila.removeLastOrNull()
                    }
                )
            }

            entry<DetalleKey> { key ->
                val jugador = jugadores.find { it.id == key.id }
                if (jugador != null) {
                    DetalleJugadorScreen(
                        jugador = jugador,
                        jugadores = jugadores,
                        puedeEditar = jugador.creador == jugadoresViewModel.uidActual,
                        onEditar = { pila.add(EditarKey(jugador.id)) }
                    )
                }
            }

            entry<EditarKey> { key ->
                val jugador = jugadores.find { it.id == key.id }
                CrearJugadorScreen(
                    jugadorAEditar = jugador,
                    onVolver = { modificado ->
                        if (modificado != null) {
                            jugadoresViewModel.modificarJugador(modificado)
                        }
                        pila.removeLastOrNull()
                    }
                )
            }
        }
    )
}
