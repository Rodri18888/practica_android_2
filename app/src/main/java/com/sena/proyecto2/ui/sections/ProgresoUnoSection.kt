package com.sena.proyecto2.ui.sections

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.sena.proyecto2.R
import com.sena.proyecto2.ui.components.DatosComponent

@Composable
fun ProgresoUnoSection() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        DatosComponent(
            icono = R.drawable.libro,
            texto1 = "12",
            texto2 = "Cursos",

        )

        DatosComponent(
            icono = R.drawable.check,
            texto1 = "85%",
            texto2 = "Progreso",

        )

        DatosComponent(
            icono = R.drawable.estrella,
            texto1 = "3",
            texto2 = "Logros",

        )
    }
}