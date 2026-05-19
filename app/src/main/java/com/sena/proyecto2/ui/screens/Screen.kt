package com.sena.proyecto2.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.runtime.Composable
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Surface
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.sena.proyecto2.ui.sections.HeaderSection
import com.sena.proyecto2.ui.sections.SaludoSection
import com.sena.proyecto2.ui.sections.ProgresoUnoSection
import com.sena.proyecto2.ui.sections.ProgresoDosSection
import com.sena.proyecto2.ui.sections.BotonesSection
import com.sena.proyecto2.ui.sections.BoxSection

@Composable
fun Screen(){
    Surface(
        modifier = Modifier.fillMaxSize()
    ) {
        Column(
            modifier = Modifier.fillMaxWidth().padding(30.dp),
            horizontalAlignment = Alignment.CenterHorizontally) {
            HeaderSection()
            Spacer(modifier = Modifier.height(20.dp))
            SaludoSection()
            Spacer(modifier = Modifier.height(20.dp))
            ProgresoUnoSection()
            Spacer(modifier = Modifier.height(20.dp))
            ProgresoDosSection()
            Spacer(modifier = Modifier.height(20.dp))
            BotonesSection()
            Spacer(modifier = Modifier.height(20.dp))
            BoxSection()

        }

    }
}