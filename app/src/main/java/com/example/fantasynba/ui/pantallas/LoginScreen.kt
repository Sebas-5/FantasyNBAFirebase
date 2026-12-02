package com.example.fantasynba.ui.pantallas

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.SportsBasketball
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedSecureTextField
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.fantasynba.R
import com.example.fantasynba.shared.LoginViewModel

@Composable
fun LoginScreen(
    onLoginCorrecto: () -> Unit,
    loginViewModel: LoginViewModel = viewModel()
) {
    val estado by loginViewModel.estado.collectAsStateWithLifecycle()

    // cuando inicia sesion (o ya estaba logueado) paso a la app
    LaunchedEffect(estado.logueado) {
        if (estado.logueado) onLoginCorrecto()
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(12.dp, Alignment.CenterVertically)
    ) {
        Icon(
            Icons.Default.SportsBasketball,
            contentDescription = null,
            tint = MaterialTheme.colorScheme.tertiary,
            modifier = Modifier.size(90.dp)
        )
        Text(stringResource(R.string.app_name), fontSize = 28.sp, fontWeight = FontWeight.Bold)
        Text(stringResource(R.string.login_subtitulo), textAlign = TextAlign.Center)

        OutlinedTextField(
            state = loginViewModel.email,
            label = { Text(stringResource(R.string.email)) },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedSecureTextField(
            state = loginViewModel.contrasena,
            label = { Text(stringResource(R.string.contrasena)) },
            modifier = Modifier.fillMaxWidth()
        )

        if (estado.cargando) {
            CircularProgressIndicator()
        }

        if (estado.mensaje != "") {
            Text(estado.mensaje, color = MaterialTheme.colorScheme.secondary, textAlign = TextAlign.Center)
        }

        Button(
            onClick = { loginViewModel.iniciarSesion() },
            enabled = !estado.cargando,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(stringResource(R.string.iniciar_sesion))
        }

        OutlinedButton(
            onClick = { loginViewModel.registrarse() },
            enabled = !estado.cargando,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(stringResource(R.string.registrarse))
        }

        TextButton(onClick = { loginViewModel.recuperarContrasena() }, enabled = !estado.cargando) {
            Text(stringResource(R.string.olvide_contrasena))
        }
    }
}
