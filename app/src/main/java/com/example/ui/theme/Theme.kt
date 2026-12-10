package com.example.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val PharmaDarkColorScheme = darkColorScheme(
    primary = Color(0xFFBB86FC),
    onPrimary = Color(0xFF000000),
    primaryContainer = Color(0xFF3700B3),
    onPrimaryContainer = Color(0xFFEADDFF),
    secondary = Color(0xFF03DAC6),
    onSecondary = Color(0xFF000000),
    secondaryContainer = Color(0xFF005047),
    onSecondaryContainer = Color(0xFFCEF6F0),
    background = Color(0xFF121212), // Charcoal black
    onBackground = Color(0xFFE1E1E1),
    surface = Color(0xFF1E1E1E), // Slightly lighter charcoal surface
    onSurface = Color(0xFFF5F5F5),
    surfaceVariant = Color(0xFF2C2C2C),
    onSurfaceVariant = Color(0xFFCAC4D0),
    error = Color(0xFFCF6679),
    onError = Color(0xFF000000)
)

@Composable
fun PharmacyReferenceTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = PharmaDarkColorScheme,
        typography = Typography,
        content = content
    )
}
