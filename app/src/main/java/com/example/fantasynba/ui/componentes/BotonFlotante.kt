package com.example.fantasynba.ui.componentes

import androidx.compose.material3.ExtendedFloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector

@Composable
fun BotonFlotante(
    texto: String,
    icono: ImageVector,
    activo: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    // el FAB no tiene enabled, asi que si no esta activo lo pongo gris y no hace nada
    ExtendedFloatingActionButton(
        text = { Text(texto) },
        icon = { Icon(icono, contentDescription = null) },
        onClick = {
            if (activo) onClick()
        },
        containerColor = if (activo) MaterialTheme.colorScheme.primaryContainer else Color.LightGray,
        modifier = modifier
    )
}
