package com.sena.proyecto2.ui.sections

import androidx.compose.foundation.border
import androidx.compose.ui.graphics.Color

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun BotonesSection(){
    Row() {
        Button(
            onClick = {},
            modifier = Modifier
                .border(
                    width = 2.dp,
                    color = Color.Magenta,
                    shape = RoundedCornerShape(8.dp)
                ),
            colors = ButtonDefaults.buttonColors(
                contentColor = Color.Magenta
            )

        ) {
            Text("Ver detalles")
        }

        Spacer(modifier = Modifier.width(30.dp))

        Button(
            onClick = {},
            modifier = Modifier
                .border(
                    width = 2.dp,
                    color = Color.Magenta,
                    shape = RoundedCornerShape(8.dp)
                ),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color.Magenta,
                contentColor = Color.White
            )

        ) {
            Text("Continuar")
        }
    }
}