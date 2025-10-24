package toffolipereira.com.github.android_crypto_monitor_compose.screens

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import java.net.URLEncoder

@Composable
fun LoginScreen(modifier: Modifier = Modifier, navController: NavController) {
    val context = LocalContext.current
    var nome by remember { mutableStateOf("") }
    var isError by remember { mutableStateOf(false) }

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(Color(0xFF1976D2))
            .padding(32.dp)
    ) {
        // Título (pode ajustar posição se quiser)
        Text(
            text = "LOGIN",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            color = Color.White,
            modifier = Modifier.align(Alignment.TopStart)
        )

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .align(Alignment.Center)
        ) {
            OutlinedTextField(
                value = nome,
                onValueChange = {
                    nome = it
                    if (isError && it.isNotBlank()) isError = false
                },
                label = { Text("Nome") },
                isError = isError,
                modifier = Modifier.fillMaxWidth()
            )

            if (isError) {
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = "Por favor preencha o nome",
                    color = Color.Yellow, // ajuste para MaterialTheme.colorScheme.error se preferir
                    fontSize = 12.sp
                )
            }

            Spacer(modifier = Modifier.height(18.dp))

            Button(
                onClick = {
                    if (nome.isBlank()) {
                        isError = true
                        Toast.makeText(context, "Preencha seu nome para continuar", Toast.LENGTH_SHORT).show()
                    } else {
                        // encode para evitar caracteres inválidos na rota
                        val encoded = URLEncoder.encode(nome, "UTF-8")
                        navController.navigate("bitcoin/$encoded")
                    }
                },
                colors = ButtonDefaults.buttonColors(containerColor = Color.White)
            ) {
                Text(text = "ENTRAR", color = Color(0xFF1976D2))
            }
        }
    }
}
