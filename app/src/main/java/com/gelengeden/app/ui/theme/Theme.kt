package com.gelengeden.app.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import com.gelengeden.app.data.AppearanceManager

private val LightColorScheme = lightColorScheme(
    primary = PrimaryBlue,
    onPrimary = Color.White,
    primaryContainer = Color(0xFFD0E4FF),
    onPrimaryContainer = PrimaryBlueDark,
    secondary = SecondaryTeal,
    onSecondary = Color.White,
    background = SurfaceLight,
    onBackground = Color(0xFF1A1C1E),
    surface = CardLight,
    onSurface = Color(0xFF1A1C1E),
    surfaceVariant = Color(0xFFE8EEF5),
    onSurfaceVariant = Color(0xFF42474E),
    error = ExpenseRed,
    onError = Color.White
)

private val DarkColorScheme = darkColorScheme(
    primary = Color(0xFF90CAF9),
    onPrimary = PrimaryBlueDark,
    primaryContainer = PrimaryBlue,
    onPrimaryContainer = Color.White,
    secondary = Color(0xFF4DB6AC),
    onSecondary = Color(0xFF003731),
    background = SurfaceDark,
    onBackground = Color(0xFFE2E2E6),
    surface = CardDark,
    onSurface = Color(0xFFE2E2E6),
    surfaceVariant = Color(0xFF2C2C2C),
    onSurfaceVariant = Color(0xFFC2C7CF),
    error = ExpenseRedLight,
    onError = Color.Black
)

private val ClassicLightColorScheme = lightColorScheme(
    primary = Color(0xFF6D4C41),
    onPrimary = Color.White,
    primaryContainer = Color(0xFFEFEBE9),
    onPrimaryContainer = Color(0xFF3E2723),
    secondary = Color(0xFF8D6E63),
    onSecondary = Color.White,
    secondaryContainer = Color(0xFFFFDBCC),
    onSecondaryContainer = Color(0xFF32130B),
    background = Color(0xFFFAF7F2),
    onBackground = Color(0xFF211A17),
    surface = Color(0xFFFFFDF9),
    onSurface = Color(0xFF211A17),
    surfaceVariant = Color(0xFFEDE3DE),
    onSurfaceVariant = Color(0xFF51443E),
    error = ExpenseRed,
    onError = Color.White
)

private val ClassicDarkColorScheme = darkColorScheme(
    primary = Color(0xFFD7A98C),
    onPrimary = Color(0xFF3E2723),
    primaryContainer = Color(0xFF6D4C41),
    onPrimaryContainer = Color(0xFFFFDBCC),
    secondary = Color(0xFFD7A98C),
    onSecondary = Color(0xFF3E2723),
    secondaryContainer = Color(0xFF5D4037),
    onSecondaryContainer = Color(0xFFFFDBCC),
    background = Color(0xFF1C1512),
    onBackground = Color(0xFFEDE0DA),
    surface = Color(0xFF271D19),
    onSurface = Color(0xFFEDE0DA),
    surfaceVariant = Color(0xFF51443E),
    onSurfaceVariant = Color(0xFFD8C2B8),
    error = ExpenseRedLight,
    onError = Color.Black
)

private val YouthfulLightColorScheme = lightColorScheme(
    primary = Color(0xFF6750A4),
    onPrimary = Color.White,
    primaryContainer = Color(0xFFEADDFF),
    onPrimaryContainer = Color(0xFF21005D),
    secondary = Color(0xFFB3261E),
    onSecondary = Color.White,
    secondaryContainer = Color(0xFFFFDAD6),
    onSecondaryContainer = Color(0xFF410002),
    background = Color(0xFFFFF8FC),
    onBackground = Color(0xFF201A20),
    surface = Color.White,
    onSurface = Color(0xFF201A20),
    surfaceVariant = Color(0xFFF0E7EF),
    onSurfaceVariant = Color(0xFF51464F),
    error = ExpenseRed,
    onError = Color.White
)

private val YouthfulDarkColorScheme = darkColorScheme(
    primary = Color(0xFFD0BCFF),
    onPrimary = Color(0xFF381E72),
    primaryContainer = Color(0xFF4F378B),
    onPrimaryContainer = Color(0xFFEADDFF),
    secondary = Color(0xFFFFB4AB),
    onSecondary = Color(0xFF690005),
    secondaryContainer = Color(0xFF93000A),
    onSecondaryContainer = Color(0xFFFFDAD6),
    background = Color(0xFF1A111B),
    onBackground = Color(0xFFE9DDE8),
    surface = Color(0xFF241722),
    onSurface = Color(0xFFE9DDE8),
    surfaceVariant = Color(0xFF514451),
    onSurfaceVariant = Color(0xFFD5C2D3),
    error = ExpenseRedLight,
    onError = Color.Black
)

@Composable
fun GelengedenTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    themeStyle: AppearanceManager.ThemeStyle = AppearanceManager.ThemeStyle.MODERN,
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit
) {
    val customColorScheme = when (themeStyle) {
        AppearanceManager.ThemeStyle.MODERN -> if (darkTheme) DarkColorScheme else LightColorScheme
        AppearanceManager.ThemeStyle.CLASSIC -> if (darkTheme) ClassicDarkColorScheme else ClassicLightColorScheme
        AppearanceManager.ThemeStyle.YOUTHFUL -> if (darkTheme) YouthfulDarkColorScheme else YouthfulLightColorScheme
    }
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }
        else -> customColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
