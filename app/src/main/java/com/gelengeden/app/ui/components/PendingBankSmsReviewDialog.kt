package com.gelengeden.app.ui.components

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.relocation.BringIntoViewRequester
import androidx.compose.foundation.relocation.bringIntoViewRequester
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.gelengeden.app.R
import com.gelengeden.app.data.PendingBankSms
import com.gelengeden.app.data.TransactionType
import com.gelengeden.app.ui.util.formatDateTime
import com.gelengeden.app.ui.util.formatMoney

/**
 * A mandatory human confirmation gate for imported bank-SMS drafts.
 * Selecting "later" leaves the draft pending and does not create a transaction.
 */
@OptIn(ExperimentalFoundationApi::class)
@Composable
fun PendingBankSmsReviewDialog(
    pendingSms: PendingBankSms,
    categories: List<String>,
    onLater: () -> Unit,
    onConfirm: (title: String, category: String) -> Unit
) {
    var title by remember(pendingSms.id) { mutableStateOf("") }
    var showTitleError by remember(pendingSms.id) { mutableStateOf(false) }
    val other = stringResource(R.string.other)
    var category by remember(categories, other) {
        mutableStateOf(
            categories.firstOrNull { it == other } ?: categories.firstOrNull().orEmpty()
        )
    }
    val confirmButtonRequester = remember { BringIntoViewRequester() }
    LaunchedEffect(category) {
        if (category.isNotBlank()) {
            confirmButtonRequester.bringIntoView()
        }
    }
    val typeName = stringResource(
        if (pendingSms.suggestedType == TransactionType.INCOME) R.string.income else R.string.expense
    )

    Dialog(
        onDismissRequest = onLater,
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 12.dp)
                .heightIn(max = 680.dp)
                .imePadding()
                .navigationBarsPadding(),
            shape = MaterialTheme.shapes.extraLarge,
            color = MaterialTheme.colorScheme.surface,
            tonalElevation = 6.dp
        ) {
            Column {
                Column(
                    modifier = Modifier
                        .weight(1f, fill = false)
                        .verticalScroll(rememberScrollState())
                        .padding(horizontal = 24.dp, vertical = 20.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = stringResource(R.string.sms_review_title),
                        style = MaterialTheme.typography.headlineSmall,
                        fontWeight = FontWeight.SemiBold
                    )
                    Text(
                        text = stringResource(
                            R.string.sms_review_source,
                            pendingSms.senderLabel,
                            formatDateTime(pendingSms.receivedAt)
                        ),
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Text(
                        text = formatMoney(pendingSms.displayAmount ?: 0.0),
                        style = MaterialTheme.typography.headlineSmall,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = typeName,
                        style = MaterialTheme.typography.bodyMedium,
                        color = if (pendingSms.suggestedType == TransactionType.INCOME) {
                            MaterialTheme.colorScheme.primary
                        } else {
                            MaterialTheme.colorScheme.error
                        }
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    OutlinedTextField(
                        value = title,
                        onValueChange = {
                            title = it
                            showTitleError = false
                        },
                        modifier = Modifier.fillMaxWidth(),
                        singleLine = true,
                        label = { Text(stringResource(R.string.sms_review_title_label)) },
                        placeholder = { Text(stringResource(R.string.sms_review_title_hint)) },
                        isError = showTitleError,
                        supportingText = {
                            if (showTitleError) {
                                Text(stringResource(R.string.sms_review_missing_title))
                            }
                        }
                    )
                    if (categories.isNotEmpty()) {
                        Text(
                            text = stringResource(R.string.sms_review_category_label),
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.padding(top = 4.dp)
                        )
                        Card(
                            modifier = Modifier.fillMaxWidth(),
                            colors = CardDefaults.cardColors(
                                containerColor = MaterialTheme.colorScheme.surfaceContainerLow
                            ),
                            shape = MaterialTheme.shapes.large
                        ) {
                            LazyColumn(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .heightIn(max = 220.dp)
                                    .padding(12.dp),
                                verticalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                items(categories, key = { it }) { option ->
                                    FilterChip(
                                        selected = category == option,
                                        onClick = { category = option },
                                        label = { Text(option) },
                                        modifier = Modifier.fillMaxWidth()
                                    )
                                }
                            }
                        }
                    }
                }

                HorizontalDivider()
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 12.dp),
                    horizontalArrangement = Arrangement.End
                ) {
                    TextButton(onClick = onLater) {
                        Text(stringResource(R.string.sms_review_later))
                    }
                    Spacer(modifier = Modifier.width(8.dp))
                    Button(
                        onClick = {
                            if (title.isBlank()) {
                                showTitleError = true
                            } else if (category.isNotBlank()) {
                                onConfirm(title, category)
                            }
                        },
                        modifier = Modifier.bringIntoViewRequester(confirmButtonRequester),
                        enabled = category.isNotBlank()
                    ) {
                        Text(stringResource(R.string.sms_review_confirm))
                    }
                }
            }
        }
    }
}
