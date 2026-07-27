package com.example.mytask.ui.screens.register

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.mytask.ui.components.ClickableText
import com.example.mytask.ui.components.EmailField
import com.example.mytask.ui.components.NormalField
import com.example.mytask.ui.components.PasswordField
import com.example.mytask.ui.components.PrimaryButton

@Composable
fun RegisterScreen(
    onLoginClick: () -> Unit = {},
    onRegisterClick: () -> Unit = {},
) {
    var uiState by remember { mutableStateOf(RegisterUiState()) }
    Scaffold { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(horizontal = 32.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text (
                text = "Bienvenido",
                style = MaterialTheme.typography.headlineLarge,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(32.dp))

            Text(
                text = "Registrese para continuar",
                style = MaterialTheme.typography.bodyLarge
            )

            NormalField(
                label = "Nombre de usuario",
                value = uiState.nombre,
                onValueChange = { uiState = uiState.copy(nombre = it) },
                error = uiState.error
            )

            EmailField(
                label = "Correo Electronico",
                value = uiState.email,
                onValueChange = { uiState = uiState.copy(email = it) },
                error = uiState.error
            )

            PasswordField(
                value = uiState.password,
                onValueChange = { uiState = uiState.copy(password = it) },
                error = uiState.error
            )

            PasswordField(
                label = "Confirmar Contraseña",
                value = uiState.password,
                onValueChange = { uiState = uiState.copy(password = it) },
                error = uiState.error
            )

            PrimaryButton(
                text = if (uiState.isLoading) "Cargando..." else "Registrese",
                onClick = onRegisterClick,
                enabled = !uiState.isLoading
            )

            Spacer(modifier = Modifier.height(16.dp))

            ClickableText(
                text = "Ya tienes cuenta? Inicia sesión",
                onClick = onLoginClick
            )
        }

    }
}

@Preview(showBackground = true)
@Composable
fun PreviewRegisterScreen() {
    RegisterScreen {  }
}