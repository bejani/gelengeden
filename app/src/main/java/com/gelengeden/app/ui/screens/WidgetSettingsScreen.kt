package com.gelengeden.app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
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
import androidx.compose.foundation.rememberScrollState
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
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Slider
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.gelengeden.app.R
import com.gelengeden.app.data.WidgetAppearance
import com.gelengeden.app.data.WidgetAppearanceManager
import com.gelengeden.app.widget.BalanceWidgetUpdater
import kotlinx.coroutines.launch

private val widgetBackgroundPalette = listOf(
    Color(0xFF1565C0), Color(0xFF00695C), Color(0xFF2E7D32),
    Color(0xFF6D4C41), Color(0xFF6A1B9A), Color(0xFFE65100),
    Color(0xFFAD1457), Color(0xFF37474F), Color(0xFF263238)
)

private val widgetPrimaryPalette = listOf(
    Color.White, Color(0xFFFFF8E1), Color(0xFFE3F2FD),
    Color(0xFF101820), Color(0xFF263238), Color(0xFF4E342E)
)

private val widgetAccentPalette = listOf(
    Color(0xFFFFCDD2), Color(0xFFB2FFB2), Color(0xFFFFE082),
    Color(0xFFB3E5FC), Color(0xFFD1C4E9), Color(0xFFFFCCBC),
    Color(0xFFF8BBD0), Color.White
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun WidgetSettingsScreen(
    onBack: () -> Unit
) {
    val context = androidx.compose.ui.platform.LocalContext.current
    val initial = remember(context) { WidgetAppearanceManager.load(context) }
    val scope = rememberCoroutineScope()
    val snackbarHostState = remember { SnackbarHostState() }

    var backgroundColor by remember { mutableIntStateOf(initial.backgroundColor) }
    var primaryColor by remember { mutableIntStateOf(initial.primaryColor) }
    var accentColor by remember { mutableIntStateOf(initial.accentColor) }
    var fontSize by remember { mutableFloatStateOf(initial.fontSizeSp) }

    fun save() {
        WidgetAppearanceManager.save(
            context,
            WidgetAppearance(backgroundColor, primaryColor, accentColor, fontSize)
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
                        Icon(
                            Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = stringResource(R.string.back)
                        )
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
                        verticalArrangement = Arrangement.spacedBy(14.dp)
                    ) {
                        Text(
                            text = stringResource(R.string.widget_settings_colors_title),
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.SemiBold
                        )
                        WidgetColorPalette(
                            label = stringResource(R.string.widget_settings_background),
                            colors = widgetBackgroundPalette,
                            selectedColor = backgroundColor,
                            onColorSelected = { backgroundColor = it }
                        )
                        WidgetColorPalette(
                            label = stringResource(R.string.widget_settings_primary),
                            colors = widgetPrimaryPalette,
                            selectedColor = primaryColor,
                            onColorSelected = { primaryColor = it }
                        )
                        WidgetColorPalette(
                            label = stringResource(R.string.widget_settings_accent),
                            colors = widgetAccentPalette,
                            selectedColor = accentColor,
                            onColorSelected = { accentColor = it }
                        )
                        Text(
                            text = stringResource(R.string.widget_settings_preview),
                            style = MaterialTheme.typography.labelLarge
                        )
                        WidgetPreview(
                            background = backgroundColor,
                            primary = primaryColor,
                            accent = accentColor,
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
private fun WidgetColorPalette(
    label: String,
    colors: List<Color>,
    selectedColor: Int,
    onColorSelected: (Int) -> Unit
) {
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Text(label, style = MaterialTheme.typography.labelLarge)
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            colors.forEach { color ->
                val colorInt = color.toArgb()
                val isSelected = colorInt == selectedColor
                Box(
                    modifier = Modifier
                        .size(40.dp)
                        .clip(CircleShape)
                        .background(color)
                        .then(
                            if (isSelected) {
                                Modifier.border(3.dp, MaterialTheme.colorScheme.primary, CircleShape)
                            } else {
                                Modifier.border(1.dp, MaterialTheme.colorScheme.outlineVariant, CircleShape)
                            }
                        )
                        .clickable { onColorSelected(colorInt) }
                )
            }
        }
    }
}

@Composable
private fun WidgetPreview(
    background: Int,
    primary: Int,
    accent: Int,
    fontSize: Float
) {
    val bg = Color(background)
    val fg = Color(primary)
    val secondary = Color(accent)
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(14.dp))
            .background(bg)
            .padding(14.dp)
    ) {
        Text("گلنگدن", color = fg.copy(alpha = 0.75f), fontSize = (fontSize * 0.75f).sp)
        Text("موجودی کل", color = fg.copy(alpha = 0.75f), fontSize = (fontSize * 0.75f).sp)
        Text(
            "۱۲٬۵۰۰٬۰۰۰ تومان",
            color = fg,
            fontSize = (fontSize * 1.35f).sp,
            fontWeight = FontWeight.Bold
        )
        Spacer(modifier = Modifier.height(6.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
            Text("هزینه امروز", color = fg.copy(alpha = 0.75f), fontSize = (fontSize * 0.65f).sp)
            Text("۲۵۰٬۰۰۰", color = secondary, fontSize = (fontSize * 0.8f).sp, fontWeight = FontWeight.Bold)
        }
    }
}
