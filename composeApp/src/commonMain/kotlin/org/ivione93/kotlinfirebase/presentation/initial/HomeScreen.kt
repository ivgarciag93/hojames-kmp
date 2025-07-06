package org.ivione93.kotlinfirebase.presentation.initial

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import cafe.adriel.voyager.core.screen.Screen
import cafe.adriel.voyager.navigator.LocalNavigator

data class HomeScreen(val email: String) : Screen {
    @Composable
    override fun Content() {
        val navigator = LocalNavigator.current

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text("Bienvenido, $email", style = MaterialTheme.typography.headlineSmall)
            Text("Ver entrenamiento del 3/7/2025", modifier = Modifier.clickable {
                //navigator?.push(TrainingDetailScreen("Entrenamiento 1", "11.62 km en 55 minutos"))
            })
        }
    }
}