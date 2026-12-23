// AboutScreen.kt
package ir.zilbir.gelengeden.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AboutScreen(
    onBack: () -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "ℹ️ درباره",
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
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text(
                text = "🌸 گلن/گدن",
                fontSize = 32.sp,
                fontWeight = FontWeight.Bold
            )

            Text(
                text = "نسخه ۱.۰.۰",
                fontSize = 16.sp,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            Divider(modifier = Modifier.padding(vertical = 8.dp))

            Text(
                text = "گلن/گدن یک اپلیکیشن ساده و کاربرپسند برای مدیریت مخارج و درآمدهای روزانه شماست.",
                fontSize = 14.sp,
                modifier = Modifier.fillMaxWidth()
            )

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = MaterialTheme.shapes.medium
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = "✨ ویژگی‌ها",
                        fontWeight = FontWeight.Bold,
                        fontSize = 16.sp
                    )
                    Text("• ثبت درآمد و هزینه", fontSize = 14.sp)
                    Text("• دسته‌بندی تراکنش‌ها", fontSize = 14.sp)
                    Text("• نمایش موجودی لحظه‌ای", fontSize = 14.sp)
                    Text("• رابط کاربری ساده و مدرن", fontSize = 14.sp)
                }
            }

            Text(
                text = "💡 ساخته شده با ❤️ در ایران",
                fontSize = 14.sp,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}