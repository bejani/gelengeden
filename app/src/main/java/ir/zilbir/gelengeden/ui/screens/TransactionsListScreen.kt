// TransactionsListScreen.kt
package ir.zilbir.gelengeden.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import ir.zilbir.gelengeden.data.sampleTransactions

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TransactionsListScreen(
    onBack: () -> Unit,
    onNavigateToTransactionDetail: (Int) -> Unit
) {
    val transactions = remember { sampleTransactions }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "📋 همه تراکنش‌ها",
                        fontSize = 18.sp
                    )
                },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "بازگشت")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer
                )
            )
        }
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .background(MaterialTheme.colorScheme.background),
            contentPadding = PaddingValues(8.dp)
        ) {
            items(transactions) { transaction ->
                TransactionItem(
                    transaction = transaction,
                    onClick = { onNavigateToTransactionDetail(transaction.id) }
                )
            }
        }
    }
}