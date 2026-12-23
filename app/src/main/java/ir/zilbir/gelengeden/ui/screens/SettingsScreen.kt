// SettingsScreen.kt
package ir.zilbir.gelengeden.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsScreen(
    onBack: () -> Unit,
    onNavigateToCategoryManagement: () -> Unit  // ✅ اضافه شد
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "⚙️ تنظیمات",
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
                .padding(paddingValues),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            item {
                SettingsItem(
                    icon = Icons.Default.Info,  // یا Icons.Default.Folder
                    title = "مدیریت دسته‌بندی‌ها",
                    subtitle = "افزودن، ویرایش و حذف دسته‌بندی‌ها",
                    onClick = onNavigateToCategoryManagement
                )
            }

            item {
                SettingsItem(
                    icon = Icons.Default.ShoppingCart,
                    title = "واحد پول",
                    subtitle = "تومان",
                    onClick = { /* تغییر واحد */ }
                )
            }

            item {
                SettingsItem(
                    icon = Icons.Default.Build,
                    title = "تم برنامه",
                    subtitle = "روشن",
                    onClick = { /* تغییر تم */ }
                )
            }

            item {
                SettingsItem(
                    icon = Icons.Default.Notifications,
                    title = "یادآوری‌ها",
                    subtitle = "فعال",
                    onClick = { /* تنظیم یادآوری */ }
                )
            }

            item {
                SettingsItem(
                    icon = Icons.Default.Star,
                    title = "پشتیبان‌گیری",
                    subtitle = "آخرین: دیروز",
                    onClick = { /* پشتیبان‌گیری */ }
                )
            }

            item {
                Divider(modifier = Modifier.padding(vertical = 8.dp))
            }

            item {
                SettingsItem(
                    icon = Icons.Default.Delete,
                    title = "حذف همه داده‌ها",
                    subtitle = "این عمل غیرقابل بازگشت است",
                    onClick = { /* حذف داده‌ها */ },
                    titleColor = MaterialTheme.colorScheme.error
                )
            }
        }
    }
}

@Composable
fun SettingsItem(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    title: String,
    subtitle: String,
    onClick: () -> Unit,
    titleColor: androidx.compose.ui.graphics.Color = MaterialTheme.colorScheme.onSurface
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(IntrinsicSize.Min),
        onClick = onClick,
        shape = MaterialTheme.shapes.medium,
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        )
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(24.dp)
            )

            Column(
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = title,
                    color = titleColor,
                    fontSize = 15.sp
                )
                Text(
                    text = subtitle,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    fontSize = 12.sp
                )
            }

            Icon(
                Icons.Default.KeyboardArrowRight,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}