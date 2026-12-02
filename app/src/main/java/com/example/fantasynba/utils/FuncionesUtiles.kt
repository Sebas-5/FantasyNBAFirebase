package com.example.fantasynba.utils

import android.content.Context
import android.os.Build
import android.telephony.SmsManager
import com.example.fantasynba.model.Jugador
import java.util.Locale

object FuncionesUtiles {

    // el mejor jugador es el que tiene mas media de puntos
    fun mensajeMejorJugador(jugadores: List<Jugador>): String {
        if (jugadores.isEmpty()) return "Todavía no hay jugadores en la liga"

        val porNombre = jugadores.groupBy { it.nombre }
        val mejor = porNombre.maxBy { (_, partidos) -> partidos.map { it.puntos }.average() }
        val media = mejor.value.map { it.puntos }.average()

        return "El mejor jugador de mi liga fantasy es ${mejor.key} con una media de " +
                String.format(Locale.getDefault(), "%.2f", media) +
                " puntos en ${mejor.value.size} partido(s)"
    }

    // con SmsManager (no con el Intent, que es lo antiguo)
    fun enviarSms(context: Context, numero: String, texto: String) {
        val smsManager = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
            context.getSystemService(SmsManager::class.java)
        } else {
            @Suppress("DEPRECATION")
            SmsManager.getDefault()
        }
        // si el mensaje es largo lo divide en varios
        val partes = smsManager.divideMessage(texto)
        smsManager.sendMultipartTextMessage(numero, null, partes, null, null)
    }
}
