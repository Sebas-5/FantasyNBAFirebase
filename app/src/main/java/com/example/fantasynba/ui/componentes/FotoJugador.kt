package com.example.fantasynba.ui.componentes

import androidx.compose.foundation.Image
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import com.bumptech.glide.integration.compose.ExperimentalGlideComposeApi
import com.bumptech.glide.integration.compose.GlideImage
import com.example.fantasynba.data.JugadoresData
import com.example.fantasynba.model.Jugador

// si el jugador tiene url uso Glide, si no la foto que tengo en drawable
@OptIn(ExperimentalGlideComposeApi::class)
@Composable
fun FotoJugador(jugador: Jugador, modifier: Modifier = Modifier) {
    if (jugador.urlImagen.isNotBlank()) {
        GlideImage(
            model = jugador.urlImagen,
            contentDescription = jugador.nombre,
            contentScale = ContentScale.Crop,
            alignment = Alignment.TopCenter,
            modifier = modifier
        )
    } else {
        Image(
            painter = painterResource(JugadoresData.imagenJugador(jugador.nombre)),
            contentDescription = jugador.nombre,
            contentScale = ContentScale.Crop,
            alignment = Alignment.TopCenter,
            modifier = modifier
        )
    }
}
