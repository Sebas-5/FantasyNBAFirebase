package com.example.fantasynba.ui.componentes

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.fantasynba.model.Jugador
import com.example.fantasynba.ui.theme.colorEquipo

@Composable
fun TarjetaJugador(
    jugador: Jugador,
    modoBorrado: Boolean,
    marcado: Boolean,
    onMarcar: (Boolean) -> Unit,
    onPulsar: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 8.dp, vertical = 4.dp)
            .clip(RoundedCornerShape(12.dp))
            .background(colorEquipo(jugador.equipo))
            .border(1.dp, Color.Black, RoundedCornerShape(12.dp))
            .clickable { onPulsar() },
        verticalAlignment = Alignment.CenterVertically
    ) {
        FotoJugador(jugador, Modifier.size(90.dp))

        Column(
            modifier = Modifier
                .weight(1f)
                .padding(8.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(jugador.nombre, color = Color.White, fontWeight = FontWeight.Bold, fontSize = 17.sp)
            Text(
                "VS ${jugador.rival}, ${jugador.fecha}",
                color = Color.White,
                fontSize = 13.sp,
                textAlign = TextAlign.Center
            )
            Text("${jugador.puntos} PP", color = Color.White)
        }

        // el checkbox solo sale en modo borrado
        if (modoBorrado) {
            Checkbox(
                checked = marcado,
                onCheckedChange = onMarcar,
                colors = CheckboxDefaults.colors(
                    checkedColor = Color.White,
                    uncheckedColor = Color.White,
                    checkmarkColor = Color.Black
                )
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewTarjeta() {
    val jugador = Jugador("1", "LeBron James", "Philadelphia 76ers", listOf("SF"), 27, "Boston Celtics", "28/10/2026")
    TarjetaJugador(jugador, true, true, {}, {})
}
