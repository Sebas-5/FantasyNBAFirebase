package com.example.fantasynba.shared

import androidx.compose.foundation.text.input.TextFieldState
import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

data class ListaUiState(
    val equipoBuscado: String = "",
    val modoBorrado: Boolean = false,
    val marcados: List<String> = emptyList(),
    val mostrarDialogoBorrar: Boolean = false,
    val mostrarDialogoSms: Boolean = false
)

// todo el estado que antes tenia en remember en la pantalla de la lista
class ListaViewModel : ViewModel() {

    private val _estado = MutableStateFlow(ListaUiState())
    val estado = _estado.asStateFlow()

    val textoBusqueda = TextFieldState("")
    val telefono = TextFieldState("")

    fun buscarEquipo(equipo: String) {
        _estado.update { it.copy(equipoBuscado = equipo) }
    }

    fun marcar(id: String, marcado: Boolean) {
        _estado.update {
            if (marcado) it.copy(marcados = it.marcados + id)
            else it.copy(marcados = it.marcados - id)
        }
    }

    // primera vez activa el modo borrado, la segunda pregunta con el dialogo
    fun pulsarBorrar() {
        val actual = _estado.value
        if (!actual.modoBorrado) {
            _estado.update { it.copy(modoBorrado = true) }
        } else if (actual.marcados.isEmpty()) {
            _estado.update { it.copy(modoBorrado = false) }
        } else {
            _estado.update { it.copy(mostrarDialogoBorrar = true) }
        }
    }

    fun terminarBorrado() {
        _estado.update {
            it.copy(modoBorrado = false, marcados = emptyList(), mostrarDialogoBorrar = false)
        }
    }

    fun mostrarSms(mostrar: Boolean) {
        _estado.update { it.copy(mostrarDialogoSms = mostrar) }
    }
}
