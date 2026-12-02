package com.example.fantasynba.shared

import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.foundation.text.input.setTextAndPlaceCursorAtEnd
import androidx.lifecycle.ViewModel
import com.example.fantasynba.model.Jugador
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

data class FormularioState(
    val nombre: String = "",
    val equipo: String = "",
    val rival: String = "",
    val posiciones: List<String> = emptyList(),
    val puntos: Float = 0f,
    val fecha: String = "",
    val mostrarCalendario: Boolean = false
)

// sirve para crear y para editar un jugador
class CrearViewModel : ViewModel() {

    private val _formulario = MutableStateFlow(FormularioState())
    val formulario = _formulario.asStateFlow()

    val urlImagen = TextFieldState("")

    // si estoy editando me guardo el jugador original (para el id y el creador)
    private var jugadorEditando: Jugador? = null

    // se llama al entrar en la pantalla, si viene un jugador relleno el formulario
    fun empezar(jugador: Jugador?) {
        jugadorEditando = jugador
        if (jugador == null) {
            _formulario.value = FormularioState()
            urlImagen.setTextAndPlaceCursorAtEnd("")
        } else {
            _formulario.value = FormularioState(
                nombre = jugador.nombre,
                equipo = jugador.equipo,
                rival = jugador.rival,
                posiciones = jugador.posiciones,
                puntos = jugador.puntos.toFloat(),
                fecha = jugador.fecha
            )
            urlImagen.setTextAndPlaceCursorAtEnd(jugador.urlImagen)
        }
    }

    fun cambiarNombre(nombre: String) {
        _formulario.update { it.copy(nombre = nombre) }
    }

    fun cambiarEquipo(equipo: String) {
        _formulario.update { it.copy(equipo = equipo) }
    }

    fun cambiarRival(rival: String) {
        _formulario.update { it.copy(rival = rival) }
    }

    fun cambiarPosicion(posicion: String) {
        _formulario.update {
            if (posicion in it.posiciones) it.copy(posiciones = it.posiciones - posicion)
            else it.copy(posiciones = it.posiciones + posicion)
        }
    }

    fun cambiarPuntos(puntos: Float) {
        _formulario.update { it.copy(puntos = puntos) }
    }

    fun cambiarFecha(fecha: String) {
        _formulario.update { it.copy(fecha = fecha, mostrarCalendario = false) }
    }

    fun mostrarCalendario(mostrar: Boolean) {
        _formulario.update { it.copy(mostrarCalendario = mostrar) }
    }

    // devuelve null si falta algun dato
    fun construirJugador(): Jugador? {
        val f = _formulario.value
        if (f.nombre == "" || f.equipo == "" || f.rival == "" || f.fecha == "" || f.posiciones.isEmpty()) {
            return null
        }
        val original = jugadorEditando
        return Jugador(
            id = original?.id ?: "",
            nombre = f.nombre,
            equipo = f.equipo,
            posiciones = f.posiciones,
            puntos = f.puntos.toInt(),
            rival = f.rival,
            fecha = f.fecha,
            urlImagen = urlImagen.text.toString().trim(),
            creador = original?.creador ?: "",
            emailCreador = original?.emailCreador ?: ""
        )
    }
}
