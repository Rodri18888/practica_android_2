package com.sena.proyecto2.ui.sections

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.sena.proyecto2.R
import com.sena.proyecto2.ui.components.InfoComponent

@Composable
fun ProgresoDosSection() {
    Column() {
        InfoComponent(
            icono = R.drawable.gorro,
            texto1 = "Curso actual",
            texto2 = "Desarrollo Android con Compose",

            )

        Spacer(modifier = Modifier.height(4.dp))

        InfoComponent(
            icono = R.drawable.calendario,
            texto1 = "Proxima clase",
            texto2 = "Martes, 21 de Mayo - 10:00 AM",

            )

        Spacer(modifier = Modifier.height(4.dp))

        InfoComponent(
            icono = R.drawable.flecha,
            texto1 = "Calificacion actual",
            texto2 = "9.2/10",

            )
    }
}