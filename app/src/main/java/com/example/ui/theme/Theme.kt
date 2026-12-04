package com.example.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val DarkColorScheme =
  darkColorScheme(
    primary = Color(0xFF6C63FF),
    secondary = Color(0xFF1E1E20),
    background = Color(0xFF0F0F10),
    surface = Color(0xFF1E1E20),
    onPrimary = Color.White,
    onSecondary = Color.White,
    onTertiary = Color.White,
  )

@Composable
fun LectiaTheme(
  darkTheme: Boolean = isSystemInDarkTheme(),
  @Suppress("UNUSED_PARAMETER") dynamicColor: Boolean = false,
  content: @Composable () -> Unit,
) {
  // Force dark for now as per design
  val colorScheme = DarkColorScheme

  MaterialTheme(colorScheme = colorScheme, content = content)
}
