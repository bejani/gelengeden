package com.gelengeden.app.ui.screens

import android.graphics.Color
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Slider
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.gelengeden.app.R
import com.gelengeden.app.data.WidgetAppearance
import com.gelengeden.app.data.WidgetAppearanceManager
import com.gelengeden.app.widget.BalanceWidgetUpdater
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun WidgetSettingsScreen(
    onBack: () -> Unit
) {
    val context = LocalContext.current
    val initial = remember(context) { WidgetAppearanceManager.load(context) }
    val scope = rememberCoroutineScope()
    val snackbarHostState = remember { SnackbarHostState() }

    var backgroundHex by remember { mutableStateOf(initial.backgroundColor.toHex()) }
    var primaryHex by remember { mutableStateOf(initial.primaryColor.toHex()) }
    var accentHex by remember { mutableStateOf(initial.accentColor.toHex()) }
    var fontSize by remember { mutableFloatStateOf(initial.fontSizeSp) }
    var error by remember { mutableStateOf<String?>(null) }

    fun parseHex(value: String): Int? = runCatching {
        Color.parseColor(if (value.startsWith("#")) value else "#$value")
    }.getOrNull()

    fun save() {
        val background = parseHex(backgroundHex)
        val primary = parseHex(primaryHex)
        val accent = parseHex(accentHex)
        if (background == null || primary == null || accent == null) {
            error = context.getString(R.string.widget_settings_invalid_color)
            return
        }
        error = null
        WidgetAppearanceManager.save(
            context,
            WidgetAppearance(background, primary, accent, fontSize)
        )
        scope.launch {
            BalanceWidgetUpdater.refreshFromDatabase(context)
            snackbarHostState.showSnackbar(context.getString(R.string.widget_settings_saved))
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(stringResource(R.string.widget_settings_title)) },
                navigationIcon = {
                    androidx.compose.material3.IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = stringResource(R.string.back))
                    }
                }
            )
        },
        snackbarHost = { SnackbarHost(snackbarHostState) }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item {
                Text(
                    text = stringResource(R.string.widget_settings_body),
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Text(
                            text = stringResource(R.string.widget_settings_colors_title),
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.SemiBold
                        )
                        ColorInput(
                            label = stringResource(R.string.widget_settings_background),
                            value = backgroundHex,
                            onValueChange = { backgroundHex = it }
                        )
                        ColorInput(
                            label = stringResource(R.string.widget_settings_primary),
                            value = primaryHex,
                            onValueChange = { primaryHex = it }
                        )
                        ColorInput(
                            label = stringResource(R.string.widget_settings_accent),
                            value = accentHex,
                            onValueChange = { accentHex = it }
                        )
                        Text(
                            text = stringResource(R.string.widget_settings_preview),
                            style = MaterialTheme.typography.labelLarge
                        )
                        WidgetPreview(
                            background = parseHex(backgroundHex),
                            primary = parseHex(primaryHex),
                            accent = parseHex(accentHex),
                            fontSize = fontSize
                        )
                    }
                }
            }
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(
                            text = stringResource(R.string.widget_settings_font_size),
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.SemiBold
                        )
                        Slider(
                            value = fontSize,
                            onValueChange = { fontSize = it },
                            valueRange = 10f..24f,
                            steps = 13
                        )
                        Text(
                            text = String.format("%.0f sp", fontSize),
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
            item {
                error?.let {
                    Text(it, color = MaterialTheme.colorScheme.error)
                }
                Button(
                    onClick = ::save,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(52.dp),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Text(stringResource(R.string.widget_settings_save))
                }
            }
        }
    }
}

@Composable
private fun ColorInput(
    label: String,
    value: String,
    onValueChange: (String) -> Unit
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        modifier = Modifier.fillMaxWidth(),
        singleLine = true,
        label = { Text(label) },
        leadingIcon = {
            val color = runCatching { Color.parseColor(value) }.getOrNull()
            Box(
                modifier = Modifier
                    .size(22.dp)
                    .clip(CircleShape)
                    .background(
                        color?.let { androidx.compose.ui.graphics.Color(it) }
                            ?: MaterialTheme.colorScheme.surfaceVariant
                    )
            )
        },
        supportingText = { Text("#RRGGBB") }
    )
}

@Composable
private fun WidgetPreview(
    background: Int?,
    primary: Int?,
    accent: Int?,
    fontSize: Float
) {
    val bg = background?.let { androidx.compose.ui.graphics.Color(it) }
        ?: MaterialTheme.colorScheme.primary
    val fg = primary?.let { androidx.compose.ui.graphics.Color(it) }
        ?: MaterialTheme.colorScheme.onPrimary
    val secondary = accent?.let { androidx.compose.ui.graphics.Color(it) }
        ?: MaterialTheme.colorScheme.error
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(14.dp))
            .background(bg)
            .padding(14.dp)
    ) {
        Text("گلنگدن", color = fg.copy(alpha = 0.75f), fontSize = (fontSize * 0.75f).sp)
        Text("موجودی کل", color = fg.copy(alpha = 0.75f), fontSize = (fontSize * 0.75f).sp)
        Text("۱۲٬۵۰۰٬۰۰۰ تومان", color = fg, fontSize = (fontSize * 1.35f).sp, fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.height(6.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
            Text("هزینه امروز", color = fg.copy(alpha = 0.75f), fontSize = (fontSize * 0.65f).sp)
            Text("۲۵۰٬۰۰۰", color = secondary, fontSize = (fontSize * 0.8f).sp, fontWeight = FontWeight.Bold)
        }
    }
}

private fun Int.toHex(): String = "#%06X".format(this and 0xFFFFFF)
