package com.auratv.cinema.ui.theme

import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.ui.graphics.Color

val DarkColorScheme = darkColorScheme(
    primary = Color(0xFFE50914), // Netflix Red / Cinema Red
    onPrimary = Color.White,
    secondary = Color(0xFFE5A909), // Gold VIP accent
    background = Color(0xFF0B0F19), // Deep luxury black-blue
    surface = Color(0xFF131825),
    onSurface = Color(0xFFF8FAFC)
)

val LightColorScheme = lightColorScheme(
    primary = Color(0xFFE50914),
    background = Color(0xFF0B0F19),
    surface = Color(0xFF131825)
)
