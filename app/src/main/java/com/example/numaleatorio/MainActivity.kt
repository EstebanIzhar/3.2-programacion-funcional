package com.example.numaleatorio

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            PhoneValidator()
        }
    }
}

@Composable
fun PhoneValidator() {

    var phoneInput by remember {
        mutableStateOf("")
    }

    var validationResult by remember {
        mutableStateOf("")
    }

    val focusManager = LocalFocusManager.current

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background
    ) {
        Column(
            modifier = Modifier
                .padding(24.dp)
                .fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Text(
                text = "Validador de Teléfonos Mexicanos",
                style = MaterialTheme.typography.headlineSmall
            )

            Spacer(modifier = Modifier.height(24.dp))

            OutlinedTextField(
                value = phoneInput,
                onValueChange = { phoneInput = it },
                label = { Text("Número telefónico") },
                keyboardOptions = KeyboardOptions.Default.copy(
                    keyboardType = KeyboardType.Text,
                    imeAction = ImeAction.Done
                ),
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(16.dp))

            Button(
                onClick = {
                    focusManager.clearFocus()

                    validationResult =
                        when {
                            phoneInput.isBlank() ->
                                "Número vacío"

                            validarTelefonoMexicano(phoneInput) ->
                                if (esMovil(phoneInput))
                                    "Número válido (Móvil)"
                                else
                                    "Número válido (Fijo)"

                            else ->
                                "Número inválido"
                        }
                }
            ) {
                Text("Validar")
            }

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = validationResult,
                style = MaterialTheme.typography.bodyLarge
            )
        }
    }
}

fun validarTelefonoMexicano(numero: String): Boolean {

    if (numero.isBlank()) return false

    val regex = Regex(
        "^((\\(\\d{2,3}\\)\\s?\\d{4}[- ]?\\d{4})|(\\d{2,3}\\s\\d{4}\\s\\d{4})|(\\d{10}))$"
    )

    if (!regex.matches(numero)) return false

    val digitos = numero.filter { it.isDigit() }

    if (digitos.length != 10) return false

    val ladasValidas = listOf(
        "664", // Tijuana
        "55",  // CDMX
        "33",  // Guadalajara
        "81",  // Monterrey
        "222", // Puebla
        "999", // Mérida
        "477"  // León
    )

    return ladasValidas.any { digitos.startsWith(it) }
}

fun esMovil(numero: String): Boolean {

    val digitos = numero.filter { it.isDigit() }

    val ladasMoviles = listOf(
        "664",
        "55",
        "33",
        "81",
        "222",
        "999",
        "477"
    )

    return ladasMoviles.any { digitos.startsWith(it) }
}