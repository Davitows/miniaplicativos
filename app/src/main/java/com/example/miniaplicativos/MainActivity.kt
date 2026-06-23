package com.example.miniaplicativos

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

val AzulEscuro = Color(0xFF0F172A)
val Azul = Color(0xFF2563EB)
val Roxo = Color(0xFF7C3AED)
val Verde = Color(0xFF10B981)
val Fundo = Color(0xFFF1F5F9)

enum class Tela {
    MENU, CONTADOR, CONVERSOR, DADO
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            var telaAtual by remember { mutableStateOf(Tela.MENU) }

            when (telaAtual) {
                Tela.MENU -> TelaMenu(onNavegar = { telaAtual = it })
                Tela.CONTADOR -> TelaContador(onVoltar = { telaAtual = Tela.MENU })
                Tela.CONVERSOR -> TelaConversor(onVoltar = { telaAtual = Tela.MENU })
                Tela.DADO -> TelaDado(onVoltar = { telaAtual = Tela.MENU })
            }
        }
    }
}

@Composable
fun TelaMenu(onNavegar: (Tela) -> Unit) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Fundo)
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        Text(
            text = "Mini Apps Compose",
            fontSize = 30.sp,
            fontWeight = FontWeight.ExtraBold,
            color = AzulEscuro
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "Escolha uma ferramenta para começar",
            fontSize = 16.sp,
            color = Color.Gray
        )

        Spacer(modifier = Modifier.height(40.dp))

        Button(
            onClick = { onNavegar(Tela.CONTADOR) },
            modifier = Modifier
                .fillMaxWidth(0.9f)
                .height(60.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Azul
            )
        ) {
            Text(
                text = "📊 Contador de Cliques",
                fontSize = 18.sp
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = { onNavegar(Tela.CONVERSOR) },
            modifier = Modifier
                .fillMaxWidth(0.9f)
                .height(60.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Roxo
            )
        ) {
            Text(
                text = "🌡️ Conversor de Temperatura",
                fontSize = 18.sp
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = { onNavegar(Tela.DADO) },
            modifier = Modifier
                .fillMaxWidth(0.9f)
                .height(60.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Verde
            )
        ) {
            Text(
                text = "🎲 Dado Virtual",
                fontSize = 18.sp
            )
        }
    }
}

@Composable
fun TelaContador(onVoltar: () -> Unit) {

    var cliques by remember { mutableStateOf(0) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Fundo)
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        Text(
            text = "📊 Contador",
            fontSize = 28.sp,
            fontWeight = FontWeight.ExtraBold,
            color = AzulEscuro
        )

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = "$cliques",
            fontSize = 70.sp,
            fontWeight = FontWeight.Bold,
            color = Azul
        )

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = { cliques++ },
            modifier = Modifier
                .fillMaxWidth(0.7f)
                .height(60.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Azul
            )
        ) {
            Text(
                text = "Adicionar Clique",
                fontSize = 18.sp
            )
        }

        Spacer(modifier = Modifier.height(40.dp))

        OutlinedButton(onClick = onVoltar) {
            Text("Voltar ao Menu")
        }
    }
}

@Composable
fun TelaConversor(onVoltar: () -> Unit) {

    var texto by remember { mutableStateOf("") }
    var textoResultado by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Fundo)
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        Text(
            text = "🌡️ Conversor Celsius → Fahrenheit",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            color = Roxo,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(24.dp))

        OutlinedTextField(
            value = texto,
            onValueChange = { texto = it },
            label = { Text("Temperatura em °C") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(20.dp))

        Button(
            onClick = {
                try {
                    val resultado = (texto.toDouble() * 1.8) + 32
                    textoResultado = "${resultado.toInt()} °F"
                } catch (e: Exception) {
                    textoResultado = "Valor inválido"
                }
            },
            colors = ButtonDefaults.buttonColors(
                containerColor = Roxo
            )
        ) {
            Text("Converter")
        }

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            text = textoResultado,
            fontSize = 42.sp,
            fontWeight = FontWeight.ExtraBold,
            color = Roxo
        )

        Spacer(modifier = Modifier.height(40.dp))

        OutlinedButton(onClick = onVoltar) {
            Text("Voltar ao Menu")
        }
    }
}

@Composable
fun TelaDado(onVoltar: () -> Unit) {

    var numeroDado by remember { mutableStateOf("0") }
    var textoComemoracao by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Fundo)
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        Text(
            text = "🎲 Dado Virtual",
            fontSize = 30.sp,
            fontWeight = FontWeight.ExtraBold,
            color = Verde
        )

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = numeroDado,
            fontSize = 110.sp,
            fontWeight = FontWeight.Black,
            color = Verde
        )

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = {

                val numeroSorteado = (1..6).random()

                textoComemoracao =
                    if (numeroSorteado == 6)
                        "🎉 Sorte máxima! Você tirou 6!"
                    else
                        "Boa sorte na próxima!"

                numeroDado = numeroSorteado.toString()
            },
            modifier = Modifier.height(60.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Verde
            )
        ) {
            Text(
                text = "Rolar Dado",
                fontSize = 18.sp
            )
        }

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = textoComemoracao,
            fontSize = 22.sp,
            fontWeight = FontWeight.SemiBold,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(40.dp))

        OutlinedButton(onClick = onVoltar) {
            Text("Voltar ao Menu")
        }
    }
}