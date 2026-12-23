// CategoryManagementScreen.kt
package ir.zilbir.gelengeden.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import ir.zilbir.gelengeden.data.CategoryManager
import ir.zilbir.gelengeden.data.TransactionType

@OptIn(ExperimentalLayoutApi::class, ExperimentalMaterial3Api::class)
@Composable
fun CategoryManagementScreen(
    onBack: () -> Unit
) {
    var selectedType by remember { mutableStateOf(TransactionType.INCOME) }
    var showAddDialog by remember { mutableStateOf(false) }
    var showEditDialog by remember { mutableStateOf(false) }
    var selectedCategory by remember { mutableStateOf<Pair<String, String>?>(null) }

    // دریافت دسته‌بندی‌ها
    val categories = CategoryManager.getCategories(selectedType)

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "📂 مدیریت دسته‌بندی‌ها",
                        fontSize = 18.sp
                    )
                },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "بازگشت")
                    }
                },
                actions = {
                    TextButton(
                        onClick = {
                            CategoryManager.resetToDefault()
                        }
                    ) {
                        Icon(
                            Icons.Default.Refresh,
                            contentDescription = "ریست",
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text("ریست")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer
                )
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = { showAddDialog = true },
                containerColor = MaterialTheme.colorScheme.primary,
                contentColor = MaterialTheme.colorScheme.onPrimary
            ) {
                Icon(Icons.Default.Add, contentDescription = "افزودن دسته‌بندی")
            }
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            // انتخاب نوع دسته‌بندی
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                FilterChip(
                    selected = selectedType == TransactionType.INCOME,
                    onClick = { selectedType = TransactionType.INCOME },
                    label = { Text("💰 درآمد") },
                    modifier = Modifier.weight(1f),
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = Color(0xFF4CAF50).copy(alpha = 0.2f),
                        selectedLabelColor = Color(0xFF2E7D32)
                    )
                )

                FilterChip(
                    selected = selectedType == TransactionType.EXPENSE,
                    onClick = { selectedType = TransactionType.EXPENSE },
                    label = { Text("💸 هزینه") },
                    modifier = Modifier.weight(1f),
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = Color(0xFFE74C3C).copy(alpha = 0.2f),
                        selectedLabelColor = Color(0xFFC62828)
                    )
                )
            }

            // نمایش لیست یا پیام خالی
            if (categories.isEmpty()) {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(
                            text = "📭",
                            fontSize = 48.sp
                        )
                        Text(
                            text = "هیچ دسته‌بندی وجود ندارد!",
                            fontSize = 16.sp,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Text(
                            text = "برای افزودن، دکمه + را بزنید",
                            fontSize = 14.sp,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            } else {
                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(categories) { category ->
                        CategoryItem(
                            name = category.first,
                            icon = category.second,
                            onEdit = {
                                selectedCategory = category
                                showEditDialog = true
                            },
                            onDelete = {
                                CategoryManager.removeCategory(selectedType, category.first)
                            },
                            isDeletable = category.first != "سایر"
                        )
                    }
                }
            }
        }
    }

    // 📝 دیالوگ افزودن دسته‌بندی جدید
    if (showAddDialog) {
        AddCategoryDialog(
            type = selectedType,
            onDismiss = { showAddDialog = false },
            onAdd = { name, icon ->
                CategoryManager.addCategory(selectedType, name, icon)
                showAddDialog = false
            }
        )
    }

    // ✏️ دیالوگ ویرایش دسته‌بندی
    if (showEditDialog && selectedCategory != null) {
        EditCategoryDialog(
            type = selectedType,
            category = selectedCategory!!,
            onDismiss = {
                showEditDialog = false
                selectedCategory = null
            },
            onEdit = { oldName, newName, newIcon ->
                CategoryManager.editCategory(selectedType, oldName, newName, newIcon)
                showEditDialog = false
                selectedCategory = null
            }
        )
    }
}

// 🎨 آیتم دسته‌بندی
@Composable
fun CategoryItem(
    name: String,
    icon: String,
    onEdit: () -> Unit,
    onDelete: () -> Unit,
    isDeletable: Boolean = true
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.medium,
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        elevation = CardDefaults.cardElevation(2.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Text(
                    text = icon,
                    fontSize = 28.sp
                )
                Text(
                    text = name,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Medium
                )
            }

            Row(
                horizontalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                IconButton(
                    onClick = onEdit,
                    modifier = Modifier.size(36.dp)
                ) {
                    Icon(
                        Icons.Default.Edit,
                        contentDescription = "ویرایش",
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(20.dp)
                    )
                }

                if (isDeletable) {
                    IconButton(
                        onClick = onDelete,
                        modifier = Modifier.size(36.dp)
                    ) {
                        Icon(
                            Icons.Default.Delete,
                            contentDescription = "حذف",
                            tint = MaterialTheme.colorScheme.error,
                            modifier = Modifier.size(20.dp)
                        )
                    }
                }
            }
        }
    }
}

// 📝 دیالوگ افزودن دسته‌بندی - نسخه اصلاح‌شده
@OptIn(ExperimentalLayoutApi::class)
@Composable
fun AddCategoryDialog(
    type: TransactionType,
    onDismiss: () -> Unit,
    onAdd: (String, String) -> Unit
) {
    var name by remember { mutableStateOf("") }
    var icon by remember { mutableStateOf("📌") }
    var nameError by remember { mutableStateOf(false) }

    val suggestedIcons = listOf(
        "💰", "💸", "📈", "📊", "🏠", "🚗", "🛒", "📚",
        "🎬", "💻", "🎁", "👕", "🏥", "✈️", "🎮", "📌"
    )

    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Text(
                text = "✨ افزودن دسته‌بندی جدید",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold
            )
        },
        text = {
            Column(
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                OutlinedTextField(
                    value = name,
                    onValueChange = {
                        name = it
                        nameError = false
                    },
                    label = { Text("نام دسته‌بندی") },
                    placeholder = { Text("مثلاً: خرید") },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true,
                    isError = nameError,
                    supportingText = {
                        if (nameError) {
                            Text("لطفاً نام را وارد کنید")
                        }
                    }
                )

                Text(
                    text = "آیکون مورد نظر را انتخاب کنید:",
                    fontSize = 14.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )

                // ✅ فقط یک FlowRow داخل AlertDialog
                FlowRow(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    suggestedIcons.forEach { emoji ->
                        FilterChip(
                            selected = icon == emoji,
                            onClick = { icon = emoji },
                            label = {
                                Text(
                                    emoji,
                                    fontSize = 24.sp
                                )
                            },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = MaterialTheme.colorScheme.primaryContainer,
                                selectedLabelColor = MaterialTheme.colorScheme.onPrimaryContainer
                            )
                        )
                    }
                }
            }
        },
        confirmButton = {
            TextButton(
                onClick = {
                    if (name.isBlank()) {
                        nameError = true
                    } else {
                        onAdd(name, icon)
                    }
                }
            ) {
                Text("افزودن")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("انصراف")
            }
        },
        shape = RoundedCornerShape(16.dp)
    )
}

// ✏️ دیالوگ ویرایش دسته‌بندی - نسخه اصلاح‌شده
@OptIn(ExperimentalLayoutApi::class)
@Composable
fun EditCategoryDialog(
    type: TransactionType,
    category: Pair<String, String>,
    onDismiss: () -> Unit,
    onEdit: (String, String, String) -> Unit
) {
    var name by remember { mutableStateOf(category.first) }
    var icon by remember { mutableStateOf(category.second) }
    var nameError by remember { mutableStateOf(false) }

    val suggestedIcons = listOf(
        "💰", "💸", "📈", "📊", "🏠", "🚗", "🛒", "📚",
        "🎬", "💻", "🎁", "👕", "🏥", "✈️", "🎮", "📌"
    )

    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Text(
                text = "✏️ ویرایش دسته‌بندی",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold
            )
        },
        text = {
            Column(
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                OutlinedTextField(
                    value = name,
                    onValueChange = {
                        name = it
                        nameError = false
                    },
                    label = { Text("نام دسته‌بندی") },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true,
                    isError = nameError,
                    supportingText = {
                        if (nameError) {
                            Text("لطفاً نام را وارد کنید")
                        }
                    }
                )

                Text(
                    text = "آیکون جدید را انتخاب کنید:",
                    fontSize = 14.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )

                // ✅ فقط یک FlowRow داخل AlertDialog
                FlowRow(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    suggestedIcons.forEach { emoji ->
                        FilterChip(
                            selected = icon == emoji,
                            onClick = { icon = emoji },
                            label = {
                                Text(
                                    emoji,
                                    fontSize = 24.sp
                                )
                            },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = MaterialTheme.colorScheme.primaryContainer,
                                selectedLabelColor = MaterialTheme.colorScheme.onPrimaryContainer
                            )
                        )
                    }
                }
            }
        },
        confirmButton = {
            TextButton(
                onClick = {
                    if (name.isBlank()) {
                        nameError = true
                    } else {
                        onEdit(category.first, name, icon)
                    }
                }
            ) {
                Text("ذخیره")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("انصراف")
            }
        },
        shape = RoundedCornerShape(16.dp)
    )
}