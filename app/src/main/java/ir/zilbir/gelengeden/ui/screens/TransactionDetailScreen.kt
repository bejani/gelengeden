// TransactionDetailScreen.kt
package ir.zilbir.gelengeden.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import ir.zilbir.gelengeden.data.Transaction
import ir.zilbir.gelengeden.data.TransactionType
import ir.zilbir.gelengeden.data.sampleTransactions
import ir.zilbir.gelengeden.utils.formatCurrency
import androidx.compose.runtime.*  // ✅ این import مهم است


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TransactionDetailScreen(
    transactionId: Int,
    onBack: () -> Unit,
    onEdit: ((Transaction) -> Unit)? = null,  // ✅ برای ویرایش
    onDelete: ((Transaction) -> Unit)? = null // ✅ برای حذف
) {
    // پیدا کردن تراکنش
    val transaction = remember { sampleTransactions.find { it.id == transactionId } }

    // حالت نمایش دیالوگ تأیید حذف
    var showDeleteDialog by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "📄 جزئیات تراکنش",
                        fontSize = 18.sp
                    )
                },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "بازگشت")
                    }
                },
                actions = {
                    // دکمه ویرایش
                    if (onEdit != null && transaction != null) {
                        IconButton(onClick = { onEdit(transaction) }) {
                            Icon(
                                Icons.Default.Edit,
                                contentDescription = "ویرایش",
                                tint = MaterialTheme.colorScheme.primary
                            )
                        }
                    }

                    // دکمه حذف
                    if (onDelete != null && transaction != null) {
                        IconButton(onClick = { showDeleteDialog = true }) {
                            Icon(
                                Icons.Default.Delete,
                                contentDescription = "حذف",
                                tint = MaterialTheme.colorScheme.error
                            )
                        }
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer
                )
            )
        }
    ) { paddingValues ->
        transaction?.let { tx ->
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues)
                    .padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // 🔵 دایره آیکون بزرگ
                Box(
                    modifier = Modifier
                        .size(120.dp)
                        .clip(CircleShape)
                        .background(
                            if (tx.type == TransactionType.INCOME)
                                Color(0xFF4CAF50).copy(alpha = 0.15f)
                            else
                                Color(0xFFE74C3C).copy(alpha = 0.15f)
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = tx.icon,
                        fontSize = 56.sp
                    )
                }

                Spacer(modifier = Modifier.height(16.dp))

                // 📌 نوع تراکنش (برچسب)
                Surface(
                    shape = RoundedCornerShape(20.dp),
                    color = if (tx.type == TransactionType.INCOME)
                        Color(0xFF4CAF50).copy(alpha = 0.15f)
                    else
                        Color(0xFFE74C3C).copy(alpha = 0.15f),
                    modifier = Modifier
                        .wrapContentSize()
                        .padding(horizontal = 8.dp)
                ) {
                    Text(
                        text = if (tx.type == TransactionType.INCOME) "💰 درآمد" else "💸 هزینه",
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Medium,
                        color = if (tx.type == TransactionType.INCOME)
                            Color(0xFF2E7D32)
                        else
                            Color(0xFFC62828),
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 6.dp)
                    )
                }

                Spacer(modifier = Modifier.height(8.dp))

                // 📝 عنوان تراکنش
                Text(
                    text = tx.title,
                    fontSize = 26.sp,
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Center
                )

                Spacer(modifier = Modifier.height(4.dp))

                // 💰 مبلغ
                Text(
                    text = formatCurrency(tx.amount),
                    fontSize = 32.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = if (tx.type == TransactionType.INCOME)
                        Color(0xFF4CAF50)
                    else
                        Color(0xFFE74C3C),
                    textAlign = TextAlign.Center
                )

                Spacer(modifier = Modifier.height(24.dp))

                // 📋 کارت اطلاعات تکمیلی
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.surfaceVariant
                    ),
                    elevation = CardDefaults.cardElevation(2.dp)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        // دسته‌بندی
                        DetailRow(
                            icon = "📂",
                            label = "دسته‌بندی",
                            value = tx.category
                        )

                        Divider(
                            color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.2f)
                        )

                        // تاریخ
                        DetailRow(
                            icon = "📅",
                            label = "تاریخ",
                            value = tx.date
                        )

                        Divider(
                            color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.2f)
                        )

                        // شناسه تراکنش
                        DetailRow(
                            icon = "🆔",
                            label = "شماره تراکنش",
                            value = "#${tx.id}"
                        )
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                // 📝 توضیحات (در صورت وجود)
                // برای آینده که فیلد توضیحات اضافه شود
                if (false) { // شرط برای زمان اضافه شدن توضیحات
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = MaterialTheme.colorScheme.surfaceVariant
                        )
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(16.dp)
                        ) {
                            Text(
                                text = "📝 توضیحات",
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Medium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = "توضیحات تراکنش اینجا قرار می‌گیرد...",
                                fontSize = 14.sp
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.weight(1f))

                // 🔄 دکمه‌های عملیاتی در پایین صفحه
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    // دکمه بازگشت به لیست
                    OutlinedButton(
                        onClick = onBack,
                        modifier = Modifier.weight(1f),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Icon(
                            Icons.Default.ArrowBack,
                            contentDescription = null,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("بازگشت")
                    }

                    // دکمه اشتراک‌گذاری (برای آینده)
                    Button(
                        onClick = {
                            // اشتراک‌گذاری جزئیات تراکنش
                        },
                        modifier = Modifier.weight(1f),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Icon(
                            Icons.Default.Share,
                            contentDescription = null,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("اشتراک")
                    }
                }
            }
        } ?: run {
            // ❌ اگر تراکنش پیدا نشد
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues),
                contentAlignment = Alignment.Center
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    Text(
                        text = "❌",
                        fontSize = 64.sp
                    )
                    Text(
                        text = "تراکنش مورد نظر یافت نشد!",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Medium,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = "ممکن است تراکنش حذف شده باشد.",
                        fontSize = 14.sp,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )

                    Button(
                        onClick = onBack,
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Icon(
                            Icons.Default.ArrowBack,
                            contentDescription = null
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("بازگشت به صفحه اصلی")
                    }
                }
            }
        }
    }

    // 🗑️ دیالوگ تأیید حذف
    if (showDeleteDialog && transaction != null) {
        AlertDialog(
            onDismissRequest = { showDeleteDialog = false },
            title = {
                Text(
                    text = "🗑️ حذف تراکنش",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold
                )
            },
            text = {
                Column {
                    Text(
                        text = "آیا از حذف این تراکنش اطمینان دارید؟",
                        fontSize = 14.sp
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Card(
                        shape = RoundedCornerShape(8.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = MaterialTheme.colorScheme.surfaceVariant
                        )
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(12.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = transaction.icon,
                                fontSize = 20.sp
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Column {
                                Text(
                                    text = transaction.title,
                                    fontSize = 14.sp,
                                    fontWeight = FontWeight.Medium
                                )
                                Text(
                                    text = formatCurrency(transaction.amount),
                                    fontSize = 12.sp,
                                    color = if (transaction.type == TransactionType.INCOME)
                                        Color(0xFF4CAF50)
                                    else
                                        Color(0xFFE74C3C)
                                )
                            }
                        }
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "⚠️ این عمل غیرقابل بازگشت است!",
                        fontSize = 13.sp,
                        color = MaterialTheme.colorScheme.error
                    )
                }
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        onDelete?.invoke(transaction)
                        showDeleteDialog = false
                    },
                    colors = ButtonDefaults.textButtonColors(
                        contentColor = MaterialTheme.colorScheme.error
                    )
                ) {
                    Text("حذف")
                }
            },
            dismissButton = {
                TextButton(onClick = { showDeleteDialog = false }) {
                    Text("انصراف")
                }
            },
            shape = RoundedCornerShape(16.dp)
        )
    }
}

// 📋 کامپوننت نمایش یک ردیف از اطلاعات
@Composable
fun DetailRow(
    icon: String,
    label: String,
    value: String
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 2.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(
                text = icon,
                fontSize = 18.sp
            )
            Text(
                text = label,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                fontSize = 14.sp,
                fontWeight = FontWeight.Medium
            )
        }
        Text(
            text = value,
            fontWeight = FontWeight.SemiBold,
            fontSize = 14.sp,
            textAlign = TextAlign.End
        )
    }
}