package com.example.fantasynba.data

import com.example.fantasynba.R

// listas fijas que usa la app (los jugadores ahora estan en Firestore)
object JugadoresData {

    // los jugadores que tengo en mi equipo de la fantasy
    val nombres = listOf(
        "LeBron James",
        "Luka Doncic",
        "Stephen Curry",
        "Nikola Jokic",
        "Victor Wembanyama",
        "Giannis Antetokounmpo",
        "Santi Aldama"
    )

    val posiciones = listOf("PG", "SG", "SF", "PF", "C")

    val equipos = listOf(
        "Atlanta Hawks",
        "Boston Celtics",
        "Brooklyn Nets",
        "Charlotte Hornets",
        "Chicago Bulls",
        "Cleveland Cavaliers",
        "Dallas Mavericks",
        "Denver Nuggets",
        "Detroit Pistons",
        "Golden State Warriors",
        "Houston Rockets",
        "Indiana Pacers",
        "Los Angeles Clippers",
        "Los Angeles Lakers",
        "Memphis Grizzlies",
        "Miami Heat",
        "Milwaukee Bucks",
        "Minnesota Timberwolves",
        "New Orleans Pelicans",
        "New York Knicks",
        "Oklahoma City Thunder",
        "Orlando Magic",
        "Philadelphia 76ers",
        "Phoenix Suns",
        "Portland Trail Blazers",
        "Sacramento Kings",
        "San Antonio Spurs",
        "Toronto Raptors",
        "Utah Jazz",
        "Washington Wizards"
    )


    fun imagenJugador(nombre: String): Int {
        return when (nombre) {
            "LeBron James" -> R.drawable.lebron
            "Luka Doncic" -> R.drawable.luka
            "Stephen Curry" -> R.drawable.curry
            "Nikola Jokic" -> R.drawable.jokic
            "Victor Wembanyama" -> R.drawable.wembanyama
            "Giannis Antetokounmpo" -> R.drawable.giannis
            else -> R.drawable.aldama
        }
    }

    // el texto largo de la wiki de cada uno, esta en strings.xml
    fun descripcionJugador(nombre: String): Int {
        return when (nombre) {
            "LeBron James" -> R.string.desc_lebron
            "Luka Doncic" -> R.string.desc_luka
            "Stephen Curry" -> R.string.desc_curry
            "Nikola Jokic" -> R.string.desc_jokic
            "Victor Wembanyama" -> R.string.desc_wembanyama
            "Giannis Antetokounmpo" -> R.string.desc_giannis
            else -> R.string.desc_aldama
        }
    }
}
