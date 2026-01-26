package org.ivione93.kotlinfirebase.presentation.ia

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.FabPosition
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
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

class IAScreen : Screen {

    @Composable
    override fun Content() {
        val navigator = LocalNavigator.current
        val scrollState = rememberScrollState()

        val scope = rememberCoroutineScope()
        var gemini by remember { mutableStateOf("") }
        var response by remember { mutableStateOf("") }
        var loading by remember { mutableStateOf(false) }

        Scaffold(
            floatingActionButton = {
                FloatingActionButton(
                    onClick = {
                        scope.launch {
                            navigator?.pop()
                        }
                    }) {
                    Text("Atrás")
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