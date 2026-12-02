package com.example.fantasynba.data

import com.example.fantasynba.model.Jugador
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseUser
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.ListenerRegistration
import com.google.firebase.firestore.SetOptions
import kotlinx.coroutines.tasks.await

class FirebaseRepository {
    private val db = FirebaseFirestore.getInstance()
    private val auth = FirebaseAuth.getInstance()
    private val RUTA_COLECCION = "jugadores"

    // guardo el listener para poder quitarlo luego
    private var listenerRegistration: ListenerRegistration? = null

    // ---------- FIRESTORE ----------

    // se queda escuchando la coleccion, cualquier cambio (añadir, borrar, modificar) llega aqui
    fun escucharJugadores(onRecibir: (List<Jugador>) -> Unit) {
        listenerRegistration = db.collection(RUTA_COLECCION)
            .addSnapshotListener { snapshot, error ->
                if (error != null) {
                    error.printStackTrace()
                    return@addSnapshotListener
                }
                if (snapshot != null) {
                    onRecibir(snapshot.toObjects(Jugador::class.java))
                }
            }
    }

    fun detenerEscucha() {
        listenerRegistration?.remove()
        listenerRegistration = null
    }

    // con add() Firestore genera el id solo
    fun anadirJugador(jugador: Jugador) {
        db.collection(RUTA_COLECCION).add(jugador)
    }

    fun borrarJugador(id: String) {
        db.collection(RUTA_COLECCION).document(id).delete()
    }

    // set con merge para no machacar campos
    fun modificarJugador(jugador: Jugador) {
        db.collection(RUTA_COLECCION).document(jugador.id).set(jugador, SetOptions.merge())
    }

    // ---------- AUTENTICACION ----------

    fun usuarioActual(): FirebaseUser? {
        return auth.currentUser
    }

    suspend fun iniciarSesion(email: String, contrasena: String) {
        auth.signInWithEmailAndPassword(email, contrasena).await()
    }

    suspend fun registrarse(email: String, contrasena: String) {
        auth.createUserWithEmailAndPassword(email, contrasena).await()
    }

    suspend fun recuperarContrasena(email: String) {
        auth.sendPasswordResetEmail(email).await()
    }

    fun cerrarSesion() {
        auth.signOut()
    }
}
