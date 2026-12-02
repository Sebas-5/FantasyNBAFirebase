package com.example.fantasynba.shared

import androidx.compose.foundation.text.input.TextFieldState
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.fantasynba.data.FirebaseRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class LoginUiState(
    val cargando: Boolean = false,
    val mensaje: String = "",
    val logueado: Boolean = false
)

class LoginViewModel : ViewModel() {

    private val repository = FirebaseRepository()

    val email = TextFieldState("")
    val contrasena = TextFieldState("")

    private val _estado = MutableStateFlow(LoginUiState(logueado = repository.usuarioActual() != null))
    val estado = _estado.asStateFlow()

    private fun datosRellenos(): Boolean {
        if (email.text.isBlank() || contrasena.text.isBlank()) {
            _estado.update { it.copy(mensaje = "Rellena el email y la contraseña") }
            return false
        }
        return true
    }

    fun iniciarSesion() {
        if (!datosRellenos()) return
        viewModelScope.launch {
            _estado.update { it.copy(cargando = true, mensaje = "") }
            try {
                repository.iniciarSesion(email.text.toString().trim(), contrasena.text.toString())
                _estado.update { it.copy(cargando = false, logueado = true) }
            } catch (e: Exception) {
                _estado.update { it.copy(cargando = false, mensaje = "Email o contraseña incorrectos") }
            }
        }
    }

    fun registrarse() {
        if (!datosRellenos()) return
        if (contrasena.text.length < 6) {
            _estado.update { it.copy(mensaje = "La contraseña tiene que tener al menos 6 caracteres") }
            return
        }
        viewModelScope.launch {
            _estado.update { it.copy(cargando = true, mensaje = "") }
            try {
                repository.registrarse(email.text.toString().trim(), contrasena.text.toString())
                _estado.update { it.copy(cargando = false, logueado = true) }
            } catch (e: Exception) {
                // por ejemplo si el email ya existe
                _estado.update { it.copy(cargando = false, mensaje = "No se pudo registrar: ${e.message}") }
            }
        }
    }

    fun recuperarContrasena() {
        if (email.text.isBlank()) {
            _estado.update { it.copy(mensaje = "Escribe tu email para enviarte el correo") }
            return
        }
        viewModelScope.launch {
            _estado.update { it.copy(cargando = true, mensaje = "") }
            try {
                repository.recuperarContrasena(email.text.toString().trim())
                _estado.update { it.copy(cargando = false, mensaje = "Te hemos enviado un correo para cambiar la contraseña") }
            } catch (e: Exception) {
                _estado.update { it.copy(cargando = false, mensaje = "No se pudo enviar el correo") }
            }
        }
    }
}
