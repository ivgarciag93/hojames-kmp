package org.ivione93.kotlinfirebase.presentation.initial

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FabPosition
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import cafe.adriel.voyager.core.screen.Screen
import cafe.adriel.voyager.navigator.LocalNavigator
import kotlinx.coroutines.launch
import org.ivione93.kotlinfirebase.services.ai.getAILogicService
import org.ivione93.kotlinfirebase.services.firebase.getAuthService

data class HomeScreen(val email: String) : Screen {

    @OptIn(ExperimentalMaterial3Api::class)
    @Composable
    override fun Content() {
        val navigator = LocalNavigator.current
        val scope = rememberCoroutineScope()
        val scrollState = rememberScrollState()

        var gemini by remember { mutableStateOf("") }
        var response by remember { mutableStateOf("") }
        var loading by remember { mutableStateOf(false) }

        Scaffold(
            topBar = {
                TopAppBar(
                    title = { Text("Hoja del mes - IA") }
                )
            },
            floatingActionButton = {
                FloatingActionButton(
                    onClick = {
                        scope.launch {
                            getAuthService().logout()
                            navigator?.pop()
                        }
                    }) {
                    Text("Salir")
                }
            },
            floatingActionButtonPosition = FabPosition.End
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(24.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Spacer(Modifier.height(32.dp))
                Text("Bienvenido, $email", style = MaterialTheme.typography.headlineSmall)
                Text("Ver entrenamiento del 3/7/2025", modifier = Modifier.clickable {
                    //navigator?.push(TrainingDetailScreen("Entrenamiento 1", "11.62 km en 55 minutos"))
                })
                Spacer(Modifier.height(16.dp))
                Text("Pregunta a Gemini", style = MaterialTheme.typography.headlineSmall)
                OutlinedTextField(
                    modifier = Modifier.fillMaxWidth(),
                    value = gemini,
                    onValueChange = { gemini = it },
                    label = { Text("Prompt") }
                )
                Button(onClick = {
                    scope.launch {
                        loading = true
                        response = getAILogicService().generateText(gemini)
                        loading = false
                    }
                }) {
                    Text(if (loading) "Calculando..." else "Preguntar a Gemini")
                }
                Box(
                    modifier = Modifier.fillMaxSize()
                        .verticalScroll(scrollState)
                ) {
                    Text(text = response)
                }
            }
        }
    }
}