package com.example.fantasynba

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import com.example.fantasynba.navigation.AppNavigation
import com.example.fantasynba.ui.theme.FantasyNBATheme
import com.google.firebase.auth.FirebaseAuth

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // si nadie ha iniciado sesion lo mando al login
        if (FirebaseAuth.getInstance().currentUser == null) {
            irAlLogin()
            return
        }

        enableEdgeToEdge()
        setContent {
            FantasyNBATheme {
                Surface(
                    modifier = Modifier
                        .fillMaxSize()
                        .systemBarsPadding(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    AppNavigation(onCerrarSesion = { irAlLogin() })
                }
            }
        }
    }

    private fun irAlLogin() {
        startActivity(Intent(this, LoginActivity::class.java))
        finish()
    }
}
