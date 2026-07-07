package com.example.ui.theme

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

private val DarkColorScheme =
  darkColorScheme(
    primary = CleanMinimalPrimaryContainer,
    primaryContainer = CleanMinimalPrimary,
    onPrimaryContainer = CleanMinimalPrimaryContainer,
    background = Color(0xFF0F1113),
    surface = Color(0xFF0F1113),
    onBackground = Color(0xFFE2E2E6),
    onSurface = Color(0xFFE2E2E6),
    onSurfaceVariant = Color(0xFFC3C7D0),
    surfaceVariant = Color(0xFF1F2329),
    outline = Color(0xFF8D9199)
  )

private val LightColorScheme =
  lightColorScheme(
    primary = CleanMinimalPrimary,
    primaryContainer = CleanMinimalPrimaryContainer,
    onPrimaryContainer = CleanMinimalOnPrimaryContainer,
    background = CleanMinimalBackground,
    surface = CleanMinimalSurface,
    onPrimary = Color.White,
    onSecondary = Color.White,
    onBackground = CleanMinimalOnSurface,
    onSurface = CleanMinimalOnSurface,
    onSurfaceVariant = CleanMinimalOnSurfaceVariant,
    surfaceVariant = CleanMinimalSurfaceVariant,
    outline = CleanMinimalOutline
  )


@Composable
fun MyApplicationTheme(
  darkTheme: Boolean = isSystemInDarkTheme(),
  // Dynamic color is available on Android 12+
  dynamicColor: Boolean = true,
  content: @Composable () -> Unit,
) {
  val colorScheme =
    when {
      dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
        val context = LocalContext.current
        if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
      }

      darkTheme -> DarkColorScheme
      else -> LightColorScheme
    }

  MaterialTheme(colorScheme = colorScheme, typography = Typography, content = content)
}
