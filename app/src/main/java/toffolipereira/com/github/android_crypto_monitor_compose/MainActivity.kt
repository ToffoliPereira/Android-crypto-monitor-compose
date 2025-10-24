package toffolipereira.com.github.android_crypto_monitor_compose

import android.os.Bundle
import android.widget.TextView
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import toffolipereira.com.github.android_crypto_monitor_compose.screens.BitcoinScreen
import toffolipereira.com.github.android_crypto_monitor_compose.screens.LoginScreen
import toffolipereira.com.github.android_crypto_monitor_compose.service.MercadoBitcoinServiceFactory
import toffolipereira.com.github.android_crypto_monitor_compose.ui.theme.Android_crypto_monitor_composeTheme
import java.text.NumberFormat
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Android_crypto_monitor_composeTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    val navController = rememberNavController()

                    NavHost(
                        navController = navController,
                        startDestination = "login",
                    ) {
                        composable(route = "login") {
                            LoginScreen(modifier = Modifier.padding(innerPadding), navController)
                        }
                        composable(route = "bitcoin/{nome}",
                            arguments = listOf(
                                navArgument("nome") { type = NavType.StringType }
                            )
                        ) {
                            val nome: String? = it.arguments?.getString("nome", "Usuário")
                            BitcoinScreen(modifier = Modifier.padding(innerPadding), navController, nome!!)
                        }
                    }
                }
            }
        }
    }

}
