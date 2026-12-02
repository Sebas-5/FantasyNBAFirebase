package com.example.fantasynba.ui.theme

import androidx.compose.ui.graphics.Color

val AzulNBA = Color(0xFF1D428A)
val RojoNBA = Color(0xFFC8102E)
val Naranja = Color(0xFFF58426)

val AzulClaro = Color(0xFF9DB4E8)
val RojoClaro = Color(0xFFFFB3B8)

// cada equipo tiene su color en las tarjetas
fun colorEquipo(equipo: String): Color {
    return when (equipo) {
        "Los Angeles Lakers" -> Color(0xFF552583)
        "Philadelphia 76ers" -> Color(0xFFED174C)
        "Golden State Warriors" -> Color(0xFF1D428A)
        "Denver Nuggets" -> Color(0xFF0E2240)
        "San Antonio Spurs" -> Color(0xFF2B2B2B)
        "Dallas Mavericks" -> Color(0xFF00538C)
        "Miami Heat" -> Color(0xFF98002E)
        "Boston Celtics" -> Color(0xFF007A33)
        "Chicago Bulls" -> Color(0xFFCE1141)
        "Houston Rockets" -> Color(0xFFBA0C2F)
        "Milwaukee Bucks" -> Color(0xFF00471B)
        else -> Color(0xFF616161)
    }
}
