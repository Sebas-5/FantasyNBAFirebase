package com.example.fantasynba.navigation

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable

@Serializable
data object ListaKey : NavKey

@Serializable
data object CrearKey : NavKey

// ahora los id son String (los genera Firestore)
@Serializable
data class DetalleKey(val id: String) : NavKey

@Serializable
data class EditarKey(val id: String) : NavKey
