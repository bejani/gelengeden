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

private val OceanLightColorScheme = lightColorScheme(
    primary = Color(0xFF006A6A),
    onPrimary = Color.White,
    primaryContainer = Color(0xFF9CF1F0),
    onPrimaryContainer = Color(0xFF002020),
    secondary = Color(0xFF4A5F7A),
    onSecondary = Color.White,
    secondaryContainer = Color(0xFFDCE5F5),
    onSecondaryContainer = Color(0xFF071B31),
    background = Color(0xFFF3FBFA),
    onBackground = Color(0xFF171D1D),
    surface = Color(0xFFFAFDFC),
    onSurface = Color(0xFF171D1D),
    surfaceVariant = Color(0xFFDCE9E8),
    onSurfaceVariant = Color(0xFF3F4948),
    error = ExpenseRed,
    onError = Color.White
)

private val OceanDarkColorScheme = darkColorScheme(
    primary = Color(0xFF4DDADA),
    onPrimary = Color(0xFF003737),
    primaryContainer = Color(0xFF005252),
    onPrimaryContainer = Color(0xFF9CF1F0),
    secondary = Color(0xFFB9C9E2),
    onSecondary = Color(0xFF203349),
    secondaryContainer = Color(0xFF354A63),
    onSecondaryContainer = Color(0xFFDCE5F5),
    background = Color(0xFF0E1414),
    onBackground = Color(0xFFE0E9E8),
    surface = Color(0xFF161E1E),
    onSurface = Color(0xFFE0E9E8),
    surfaceVariant = Color(0xFF3F4948),
    onSurfaceVariant = Color(0xFFBECAC9),
    error = ExpenseRedLight,
    onError = Color.Black
)

private val ForestLightColorScheme = lightColorScheme(
    primary = Color(0xFF356859),
    onPrimary = Color.White,
    primaryContainer = Color(0xFFB8D9C0),
    onPrimaryContainer = Color(0xFF062116),
    secondary = Color(0xFF657B39),
    onSecondary = Color.White,
    secondaryContainer = Color(0xFFE4EBC8),
    onSecondaryContainer = Color(0xFF1B2505),
    background = Color(0xFFF7FBF4),
    onBackground = Color(0xFF191D18),
    surface = Color(0xFFFCFEF9),
    onSurface = Color(0xFF191D18),
    surfaceVariant = Color(0xFFE0E9DD),
    onSurfaceVariant = Color(0xFF424A40),
    error = ExpenseRed,
    onError = Color.White
)

private val ForestDarkColorScheme = darkColorScheme(
    primary = Color(0xFF9DD0A9),
    onPrimary = Color(0xFF123727),
    primaryContainer = Color(0xFF1F4D3B),
    onPrimaryContainer = Color(0xFFB8D9C0),
    secondary = Color(0xFFC4D58C),
    onSecondary = Color(0xFF2B3708),
    secondaryContainer = Color(0xFF4B5D22),
    onSecondaryContainer = Color(0xFFE4EBC8),
    background = Color(0xFF101510),
    onBackground = Color(0xFFE1E8DC),
    surface = Color(0xFF192119),
    onSurface = Color(0xFFE1E8DC),
    surfaceVariant = Color(0xFF424A40),
    onSurfaceVariant = Color(0xFFC2CCC0),
    error = ExpenseRedLight,
    onError = Color.Black
)

private val SunsetLightColorScheme = lightColorScheme(
    primary = Color(0xFFA03F00),
    onPrimary = Color.White,
    primaryContainer = Color(0xFFFFDBCB),
    onPrimaryContainer = Color(0xFF351000),
    secondary = Color(0xFF8A4F34),
    onSecondary = Color.White,
    secondaryContainer = Color(0xFFFFDBCC),
    onSecondaryContainer = Color(0xFF32130B),
    background = Color(0xFFFFF8F5),
    onBackground = Color(0xFF211A17),
    surface = Color(0xFFFFFCFA),
    onSurface = Color(0xFF211A17),
    surfaceVariant = Color(0xFFF4E1D8),
    onSurfaceVariant = Color(0xFF55433B),
    error = Color(0xFFBA1A1A),
    onError = Color.White
)

private val SunsetDarkColorScheme = darkColorScheme(
    primary = Color(0xFFFFB68E),
    onPrimary = Color(0xFF552000),
    primaryContainer = Color(0xFF7D2F00),
    onPrimaryContainer = Color(0xFFFFDBCB),
    secondary = Color(0xFFF4B69A),
    onSecondary = Color(0xFF482516),
    secondaryContainer = Color(0xFF6B3927),
    onSecondaryContainer = Color(0xFFFFDBCC),
    background = Color(0xFF1A110D),
    onBackground = Color(0xFFF1DFD6),
    surface = Color(0xFF261A15),
    onSurface = Color(0xFFF1DFD6),
    surfaceVariant = Color(0xFF55433B),
    onSurfaceVariant = Color(0xFFD8C1B7),
    error = ExpenseRedLight,
    onError = Color.Black
)

private val RoseLightColorScheme = lightColorScheme(
    primary = Color(0xFF9C2F67),
    onPrimary = Color.White,
    primaryContainer = Color(0xFFFFD9E6),
    onPrimaryContainer = Color(0xFF3E0022),
    secondary = Color(0xFF76536A),
    onSecondary = Color.White,
    secondaryContainer = Color(0xFFFFD9E9),
    onSecondaryContainer = Color(0xFF2C1223),
    background = Color(0xFFFFF8FA),
    onBackground = Color(0xFF201A1D),
    surface = Color(0xFFFFFBFC),
    onSurface = Color(0xFF201A1D),
    surfaceVariant = Color(0xFFF2E1E7),
    onSurfaceVariant = Color(0xFF524349),
    error = Color(0xFFBA1A1A),
    onError = Color.White
)

private val RoseDarkColorScheme = darkColorScheme(
    primary = Color(0xFFFFAFCB),
    onPrimary = Color(0xFF5E1038),
    primaryContainer = Color(0xFF7D174E),
    onPrimaryContainer = Color(0xFFFFD9E6),
    secondary = Color(0xFFE6B9D0),
    onSecondary = Color(0xFF422638),
    secondaryContainer = Color(0xFF5B3C4E),
    onSecondaryContainer = Color(0xFFFFD9E9),
    background = Color(0xFF1A1015),
    onBackground = Color(0xFFF2DEE6),
    surface = Color(0xFF261820),
    onSurface = Color(0xFFF2DEE6),
    surfaceVariant = Color(0xFF524349),
    onSurfaceVariant = Color(0xFFD8C2CB),
    error = ExpenseRedLight,
    onError = Color.Black
)

private val MonochromeLightColorScheme = lightColorScheme(
    primary = Color(0xFF4F5B66),
    onPrimary = Color.White,
    primaryContainer = Color(0xFFD7E2EC),
    onPrimaryContainer = Color(0xFF101820),
    secondary = Color(0xFF5E6063),
    onSecondary = Color.White,
    secondaryContainer = Color(0xFFE2E3E5),
    onSecondaryContainer = Color(0xFF1A1B1D),
    background = Color(0xFFF8F9FA),
    onBackground = Color(0xFF191C1F),
    surface = Color.White,
    onSurface = Color(0xFF191C1F),
    surfaceVariant = Color(0xFFE3E7EB),
    onSurfaceVariant = Color(0xFF454B52),
    error = Color(0xFFBA1A1A),
    onError = Color.White
)

private val MonochromeDarkColorScheme = darkColorScheme(
    primary = Color(0xFFBAC8D6),
    onPrimary = Color(0xFF24313D),
    primaryContainer = Color(0xFF3B4A58),
    onPrimaryContainer = Color(0xFFD7E2EC),
    secondary = Color(0xFFC6C6C9),
    onSecondary = Color(0xFF303033),
    secondaryContainer = Color(0xFF47474A),
    onSecondaryContainer = Color(0xFFE2E3E5),
    background = Color(0xFF111315),
    onBackground = Color(0xFFE2E2E5),
    surface = Color(0xFF1A1C1E),
    onSurface = Color(0xFFE2E2E5),
    surfaceVariant = Color(0xFF454B52),
    onSurfaceVariant = Color(0xFFC4CAD1),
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
        AppearanceManager.ThemeStyle.OCEAN -> if (darkTheme) OceanDarkColorScheme else OceanLightColorScheme
        AppearanceManager.ThemeStyle.FOREST -> if (darkTheme) ForestDarkColorScheme else ForestLightColorScheme
        AppearanceManager.ThemeStyle.SUNSET -> if (darkTheme) SunsetDarkColorScheme else SunsetLightColorScheme
        AppearanceManager.ThemeStyle.ROSE -> if (darkTheme) RoseDarkColorScheme else RoseLightColorScheme
        AppearanceManager.ThemeStyle.MONOCHROME -> if (darkTheme) MonochromeDarkColorScheme else MonochromeLightColorScheme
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
