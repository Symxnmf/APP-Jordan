package com.example.jordaninfo.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

// Colores estilo Jordan
val JordanRed = Color(0xFFC41E3A)
val JordanBlack = Color(0xFF000000)
val JordanWhite = Color(0xFFFFFFFF)
val JordanGrey = Color(0xFF555555)

// Dark theme color scheme
private val DarkColorScheme = darkColorScheme(
    primary = JordanRed,
    secondary = JordanGrey,
    tertiary = JordanWhite,
    background = JordanBlack,
    surface = JordanBlack,
    onPrimary = JordanWhite,
    onSecondary = JordanWhite,
    onTertiary = JordanBlack,
    onBackground = JordanWhite,
    onSurface = JordanWhite,
)

// Light theme color scheme
private val LightColorScheme = lightColorScheme(
    primary = JordanRed,
    secondary = JordanGrey,
    tertiary = JordanBlack,
    background = JordanWhite,
    surface = JordanWhite,
    onPrimary = JordanWhite,
    onSecondary = JordanBlack,
    onTertiary = JordanWhite,
    onBackground = JordanBlack,
    onSurface = JordanBlack,
)

// Tipografía personalizada
val AppTypography = Typography(
    bodyLarge = TextStyle(
        fontFamily = FontFamily.Default,
        fontWeight = FontWeight.Normal,
        fontSize = 16.sp
    ),
    titleLarge = TextStyle(
        fontFamily = FontFamily.Default,
        fontWeight = FontWeight.Bold,
        fontSize = 22.sp
    ),
    titleMedium = TextStyle(
        fontFamily = FontFamily.Default,
        fontWeight = FontWeight.SemiBold,
        fontSize = 18.sp
    ),
    bodyMedium = TextStyle(
        fontFamily = FontFamily.Default,
        fontWeight = FontWeight.Normal,
        fontSize = 14.sp
    )
)

@Composable
fun JordanInfoTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = true,  // Android 12+ dynamic colors
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }
        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = AppTypography,  // Usamos la tipografía personalizada aquí
        content = content
    )
}
