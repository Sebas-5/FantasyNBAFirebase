package com.example.fantasynba.shared

import androidx.lifecycle.ViewModel
import com.example.fantasynba.data.FirebaseRepository
import com.example.fantasynba.model.Jugador
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

// este es el del componente padre (la navegacion), es el que tiene la lista
class JugadoresViewModel : ViewModel() {

    private val repository = FirebaseRepository()

    private val _jugadores = MutableStateFlow<List<Jugador>>(emptyList())
    val jugadores = _jugadores.asStateFlow()

    // uid del usuario logueado, para saber que jugadores puede editar
    val uidActual: String = repository.usuarioActual()?.uid ?: ""

    init {
        repository.escucharJugadores { nuevaLista ->
            _jugadores.value = nuevaLista
        }
    }

    fun anadirJugador(jugador: Jugador) {
        val usuario = repository.usuarioActual()
        // guardo quien lo ha creado
        jugador.creador = usuario?.uid ?: ""
        jugador.emailCreador = usuario?.email ?: ""
        repository.anadirJugador(jugador)
    }

    fun borrarJugadores(ids: List<String>) {
        ids.forEach { repository.borrarJugador(it) }
    }

    fun modificarJugador(jugador: Jugador) {
        // solo deja modificar si es suyo
        if (jugador.creador == uidActual) {
            repository.modificarJugador(jugador)
        }
    }

    fun cerrarSesion() {
        repository.cerrarSesion()
    }

    override fun onCleared() {
        repository.detenerEscucha()
    }
}
