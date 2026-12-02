package com.example.fantasynba.model

import com.google.firebase.firestore.DocumentId

// todos los campos con valor por defecto para que Firestore pueda hacer el toObject
data class Jugador(
    @DocumentId
    var id: String = "",
    var nombre: String = "",
    var equipo: String = "",
    var posiciones: List<String> = emptyList(),
    var puntos: Int = 0,
    var rival: String = "",
    var fecha: String = "",
    var urlImagen: String = "",
    // uid y email del usuario que lo creo
    var creador: String = "",
    var emailCreador: String = ""
)
