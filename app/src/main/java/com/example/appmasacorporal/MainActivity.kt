package com.example.appmasacorporal

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlin.math.pow

@Composable
fun AppMasaCorporalTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = lightColorScheme(
            primary = Color(0xFF673AB7),
            onPrimary = Color.White,
            surface = Color(0xFFF5F5F5)
        ),
        content = content
    )
}

@Composable
fun CardParaPeso(
    peso: Int,
    onIncrement: () -> Unit,
    onDecrement: () -> Unit
) {
    OutlinedCard(
        modifier = Modifier
            .fillMaxWidth()
            .height(150.dp),
        colors = CardDefaults.outlinedCardColors(containerColor = Color.White)
    ) {
        Column(
            modifier = Modifier.fillMaxSize().padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(text = "PESO", style = MaterialTheme.typography.titleLarge)
            Spacer(modifier = Modifier.height(8.dp))

            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                BotonCircular(icon = Icons.Default.Remove, onClick = onDecrement)

                Spacer(modifier = Modifier.width(24.dp))

                Row(verticalAlignment = Alignment.Bottom) {
                    Text(text = "$peso", fontSize = 48.sp, fontWeight = FontWeight.ExtraBold)
                    Text(text = "Kg", fontSize = 20.sp, modifier = Modifier.padding(bottom = 6.dp))
                }

                Spacer(modifier = Modifier.width(24.dp))

                BotonCircular(icon = Icons.Default.Add, onClick = onIncrement)
            }
        }
    }
}

@Composable
fun CardParaAltura(
    altura: Int,
    onIncrement: () -> Unit,
    onDecrement: () -> Unit
) {
    OutlinedCard(
        modifier = Modifier
            .fillMaxWidth()
            .height(150.dp),
        colors = CardDefaults.outlinedCardColors(containerColor = Color.White)
    ) {
        Column(
            modifier = Modifier.fillMaxSize().padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(text = "ALTURA", style = MaterialTheme.typography.titleLarge)
            Spacer(modifier = Modifier.height(8.dp))

            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                BotonCircular(icon = Icons.Default.Remove, onClick = onDecrement)

                Spacer(modifier = Modifier.width(24.dp))

                Row(verticalAlignment = Alignment.Bottom) {
                    Text(text = "$altura", fontSize = 48.sp, fontWeight = FontWeight.ExtraBold)
                    Text(text = "cm", fontSize = 20.sp, modifier = Modifier.padding(bottom = 6.dp))
                }

                Spacer(modifier = Modifier.width(24.dp))

                BotonCircular(icon = Icons.Default.Add, onClick = onIncrement)
            }
        }
    }
}

@Composable
fun BotonCircular(icon: androidx.compose.ui.graphics.vector.ImageVector, onClick: () -> Unit) {
    Box(
        modifier = Modifier
            .size(56.dp)
            .background(MaterialTheme.colorScheme.primary, CircleShape)
            .clickable { onClick() }
            .fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = Color.White,
            modifier = Modifier.size(32.dp)
        )
    }
}
@Composable
fun interpretarIMC(imc: Double): Pair<String, Color> {
    return when {
        imc == 0.0 -> "Ingresa tus datos" to MaterialTheme.colorScheme.onSurface
        imc < 18.5 -> "Bajo Peso" to Color(0xFF4FC3F7)
        imc < 25.0 -> "Peso Normal" to Color(0xFF66BB6A)
        imc < 30.0 -> "Sobrepeso" to Color(0xFFFFA726)
        else -> "Obesidad" to Color(0xFFEF5350)
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun IMCScreen() {
    var peso by remember { mutableStateOf(70) }
    var altura by remember { mutableStateOf(170) }
    var imcCalculado by remember { mutableDoubleStateOf(0.0) }
    var mostrarResultado by remember { mutableStateOf(false) }

    val calcularIMC = {
        val alturaEnMetros = altura / 100.0
        imcCalculado = peso / alturaEnMetros.pow(2)
        mostrarResultado = true
    }

    val (clasificacion, color) = interpretarIMC(imcCalculado)

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Calculadora de Masa Corporal (IMC)") },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    titleContentColor = MaterialTheme.colorScheme.onPrimary
                )
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .padding(paddingValues)
                .fillMaxSize()
                .padding(horizontal = 16.dp, vertical = 24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Top
        ) {

            CardParaPeso(
                peso = peso,
                onIncrement = { if (peso < 150) peso++ },
                onDecrement = { if (peso > 30) peso-- }
            )
            Spacer(modifier = Modifier.height(24.dp))

            CardParaAltura(
                altura = altura,
                onIncrement = { if (altura < 220) altura++ },
                onDecrement = { if (altura > 50) altura-- }
            )
            Spacer(modifier = Modifier.height(32.dp))

            Button(
                onClick = calcularIMC,
                modifier = Modifier.fillMaxWidth().height(56.dp),
                colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary)
            ) {
                Text("CALCULAR IMC", fontSize = 18.sp, fontWeight = FontWeight.Bold)
            }
            Spacer(modifier = Modifier.height(32.dp))

            if (mostrarResultado) {
                Divider(modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp))
                Text(
                    text = "TU MASA CORPORAL (IMC)",
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.primary
                )
                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = String.format("%.2f", imcCalculado),
                    fontSize = 60.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = color
                )
                Spacer(modifier = Modifier.height(4.dp))

                Text(
                    text = clasificacion,
                    fontSize = 24.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = color
                )
                Divider(modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp))
            } else {
                Text(
                    text = "Ajusta los valores y presiona CALCULAR",
                    color = Color.Gray
                )
            }
        }
    }
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            AppMasaCorporalTheme {
                IMCScreen()
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun IMCScreenPreview() {
    AppMasaCorporalTheme {
        IMCScreen()
    }
}