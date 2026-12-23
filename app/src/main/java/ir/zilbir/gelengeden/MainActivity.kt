// MainActivity.kt
package ir.zilbir.gelengeden

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import ir.zilbir.gelengeden.ui.screens.*
import ir.zilbir.gelengeden.ui.theme.GelenGedenTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            GelenGedenTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    AppNavigation()
                }
            }
        }
    }
}

// 🧭 مدیریت مسیریابی ساده - نسخه اصلاح‌شده
@Composable
fun AppNavigation() {
    // ✅ روش درست: استفاده از mutableStateOf با remember
    var currentScreen by remember { mutableStateOf<Screen>(Screen.Home) }

    when (currentScreen) {
        Screen.Home -> HomeScreen(
            onNavigateToAddTransaction = {
                currentScreen = Screen.AddTransaction
            },
            onNavigateToTransactionsList = {
                currentScreen = Screen.TransactionsList
            },
            onNavigateToSettings = {
                currentScreen = Screen.Settings
            },
            onNavigateToAbout = {
                currentScreen = Screen.About
            }
        )

        Screen.AddTransaction -> AddTransactionScreen(
            onBack = { currentScreen = Screen.Home },
            onTransactionSaved = { newTransaction ->
                // ✅ تراکنش جدید ذخیره شد
                // اینجا می‌توانید آن را به لیست اضافه کنید یا در Room ذخیره کنید
                currentScreen = Screen.Home
            }
        )
        Screen.TransactionsList -> TransactionsListScreen(
            onBack = { currentScreen = Screen.Home },
            onNavigateToTransactionDetail = { transactionId ->
                currentScreen = Screen.TransactionDetail(transactionId)
            }
        )

        is Screen.TransactionDetail -> {
            val transactionId = (currentScreen as Screen.TransactionDetail).transactionId
            TransactionDetailScreen(
                transactionId = transactionId,
                onBack = { currentScreen = Screen.Home }
            )
        }

        Screen.Settings -> SettingsScreen(
            onBack = { currentScreen = Screen.Home },
            onNavigateToCategoryManagement = { currentScreen = Screen.CategoryManagement }
        )

        Screen.About -> AboutScreen(
            onBack = { currentScreen = Screen.Home }
        )

        else -> {}
    }
}

// 📍 تعریف صفحات با استفاده از Sealed Class
sealed class Screen {
    object Home : Screen()
    object AddTransaction : Screen()
    object TransactionsList : Screen()
    data class TransactionDetail(val transactionId: Int) : Screen()
    object Settings : Screen()
    object CategoryManagement : Screen()
    object About : Screen()

}