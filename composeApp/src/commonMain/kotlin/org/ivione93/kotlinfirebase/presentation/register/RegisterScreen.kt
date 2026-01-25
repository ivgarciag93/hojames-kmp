package org.ivione93.kotlinfirebase.presentation.register

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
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
import org.ivione93.kotlinfirebase.model.User
import org.ivione93.kotlinfirebase.presentation.initial.HomeScreen
import org.ivione93.kotlinfirebase.services.firebase.firestore.getFirestoreService
import org.ivione93.kotlinfirebase.services.firebase.getAuthService

class RegisterScreen : Screen {

    @Composable
    override fun Content() {
        val navigator = LocalNavigator.current
        val scope = rememberCoroutineScope()

        var name by remember { mutableStateOf("") }
        var surname by remember { mutableStateOf("") }
        var birth by remember { mutableStateOf("") }
        var email by remember { mutableStateOf("") }
        var password by remember { mutableStateOf("") }
        var error by remember { mutableStateOf<String?>(null) }


        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            verticalArrangement = Arrangement.Center
        ) {
            Text("Registrar usuario", style = MaterialTheme.typography.headlineMedium)
            Spacer(Modifier.height(16.dp))

            OutlinedTextField(
                modifier = Modifier.fillMaxWidth(),
                value = name,
                onValueChange = { name = it },
                label = { Text("Nombre") }
            )

            Spacer(Modifier.height(8.dp))

            OutlinedTextField(
                modifier = Modifier.fillMaxWidth(),
                value = surname,
                onValueChange = { surname = it },
                label = { Text("Apellidos") }
            )

            Spacer(Modifier.height(8.dp))

            OutlinedTextField(
                modifier = Modifier.fillMaxWidth(),
                value = birth,
                onValueChange = { birth = it },
                label = { Text("Fecha nacimiento") }
            )

            Spacer(Modifier.height(8.dp))

            OutlinedTextField(
                modifier = Modifier.fillMaxWidth(),
                value = email,
                onValueChange = { email = it },
                label = { Text("Email") }
            )

            Spacer(Modifier.height(8.dp))

            OutlinedTextField(
                modifier = Modifier.fillMaxWidth(),
                value = password,
                onValueChange = { password = it },
                label = { Text("Password") }
            )

            Spacer(Modifier.height(16.dp))

            error?.let {
                Text(it, color = MaterialTheme.colorScheme.error)
                Spacer(Modifier.height(8.dp))
            }

            Button(onClick = {
                scope.launch {
                    val resultAuth = true //getAuthService().register(email, password)
                    if (resultAuth) {
                        val user = User(
                            name,
                            surname,
                            birth,
                            email
                        )
                       val resultSave = getFirestoreService().saveUser(user)
                        if (resultSave.isSuccess) {
                            navigator?.push(HomeScreen(email))
                        }else {
                            error = resultSave.exceptionOrNull()?.message ?: "Error desconocido"
                        }
                    } else {
                        //error = resultAuth.exceptionOrNull()?.message ?: "Error desconocido"
                    }
                }
            }) {
                Text("Registrar")
            }
        }
    }
}