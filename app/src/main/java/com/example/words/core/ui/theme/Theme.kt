package com.example.words.core.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Typography
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

private val AppColorScheme =
        lightColorScheme(
                background = Primary,
                secondary = Cactus,
                surface = Secondary,
                onPrimary = Text,
                onBackground = Text,
                onSurface = Text
        )

private val AppTypography =
        Typography(
                bodyLarge =
                        TextStyle(
                                fontFamily = NunitoBlack,
                                fontWeight = FontWeight.Normal,
                                fontSize = 16.sp
                        ),
                titleLarge =
                        TextStyle(
                                fontFamily = NunitoBlack,
                                fontWeight = FontWeight.Bold,
                                fontSize = 28.sp
                        )
        )

@Composable
fun WordsTheme(content: @Composable () -> Unit) {
        MaterialTheme(colorScheme = AppColorScheme, typography = AppTypography, content = content)
}
