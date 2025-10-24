package toffolipereira.com.github.android_crypto_monitor_compose.screens

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ExitToApp
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.launch
import toffolipereira.com.github.android_crypto_monitor_compose.service.MercadoBitcoinServiceFactory
import java.text.NumberFormat
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavController

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BitcoinScreen(modifier: Modifier = Modifier, navController: NavController, nome: String) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()

    var valueText by remember { mutableStateOf("R$ 0,00") }
    var dateText by remember { mutableStateOf("--/--/---- --:--:--") }
    var loading by remember { mutableStateOf(false) }

    // Função para buscar a cotação
    fun fetchTicker() {
        scope.launch {
            loading = true
            try {
                val service = MercadoBitcoinServiceFactory().create()
                val response = service.getTicker()

                if (response.isSuccessful) {
                    val body = response.body()
                    val lastStr = body?.ticker?.last
                    val dateSec = body?.ticker?.date

                    // formata valor em moeda BR
                    val lastValue = lastStr?.toDoubleOrNull()
                    if (lastValue != null) {
                        val nf = NumberFormat.getCurrencyInstance(Locale("pt", "BR"))
                        valueText = nf.format(lastValue)
                    } else {
                        valueText = "R$ 0,00"
                    }

                    // formata data
                    if (dateSec != null) {
                        val date = Date(dateSec * 1000L)
                        val sdf = SimpleDateFormat("dd/MM/yyyy HH:mm:ss", Locale.getDefault())
                        dateText = sdf.format(date)
                    } else {
                        dateText = "--/--/---- --:--:--"
                    }

                } else {
                    val errorMessage = when (response.code()) {
                        400 -> "Bad Request"
                        401 -> "Unauthorized"
                        403 -> "Forbidden"
                        404 -> "Not Found"
                        else -> "Unknown error: ${response.code()}"
                    }
                    Toast.makeText(context, errorMessage, Toast.LENGTH_LONG).show()
                }
            } catch (e: Exception) {
                Toast.makeText(context, "Falha na chamada: ${e.message}", Toast.LENGTH_LONG).show()
            } finally {
                loading = false
            }
        }
    }

    // busca inicial na composição
    LaunchedEffect(Unit) {
        fetchTicker()
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(Color.White)
    ) {
        // Toolbar azul (Material3)
        CenterAlignedTopAppBar(
            modifier = Modifier.height(58.dp),
            navigationIcon = {
                IconButton(onClick = {
                    // navega para a tela de login e limpa a pilha (ajuste a rota conforme seu nav graph)
                    navController.navigate("login") {
                        // tenta limpar a pilha pra evitar voltar para a tela atual
                        popUpTo(navController.graph.startDestinationId) { inclusive = true }
                    }
                }) {
                    Icon(
                        imageVector = Icons.Default.ExitToApp,
                        contentDescription = "Sair",
                        tint = Color.White
                    )
                }
            },
            title = {
                Text(
                    text = "Bem vindo, $nome!",
                    color = Color.White,
                    fontSize = 16.sp,
                    maxLines = 1
                )
            },
            colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                containerColor = Color(0xFF1976D2) // azul
            )
        )

        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(32.dp)
        ) {
            // Conteúdo centralizado
            Column(
                modifier = Modifier
                    .fillMaxSize(),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "Cotação - BITCOIN",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.Black,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(12.dp))

                if (loading) {
                    CircularProgressIndicator(modifier = Modifier.size(48.dp))
                } else {
                    Text(
                        text = valueText,
                        fontSize = 32.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.Black
                    )
                }

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = dateText,
                    fontSize = 12.sp,
                    color = Color.Black,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(20.dp))

                Button(
                    onClick = { fetchTicker() },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFF2E7D32),
                        contentColor = Color.White
                    ),
                    modifier = Modifier
                        .wrapContentWidth()
                        .height(44.dp)
                ) {
                    Text(text = "ATUALIZAR", fontSize = 14.sp)
                }
            }
        }
    }
}
