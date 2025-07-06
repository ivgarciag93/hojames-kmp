package org.ivione93.kotlinfirebase

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import cafe.adriel.voyager.navigator.Navigator
import org.ivione93.kotlinfirebase.presentation.login.LoginScreen
import org.jetbrains.compose.ui.tooling.preview.Preview

@Composable
@Preview
fun App() {
    MaterialTheme {
        Surface (
            modifier = Modifier
                .safeContentPadding()
                .fillMaxSize()
        ) {
            Navigator(LoginScreen())
        }
    }
}