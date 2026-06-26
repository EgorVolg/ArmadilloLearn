package com.example.armadillolearn.core.ui.theme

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
                                fontFamily = Nunito,
                                fontWeight = FontWeight.Medium,
                                fontSize = 16.sp
                        ),
                bodyMedium =
                        TextStyle(
                                fontFamily = Nunito,
                                fontWeight = FontWeight.SemiBold,
                                fontSize = 14.sp
                        ),
                labelLarge =
                        TextStyle(
                                fontFamily = Nunito,
                                fontWeight = FontWeight.Bold,
                                fontSize = 14.sp
                        ),
                labelMedium =
                        TextStyle(
                                fontFamily = Nunito,
                                fontWeight = FontWeight.Bold,
                                fontSize = 12.sp
                        ),
                titleLarge =
                        TextStyle(
                                fontFamily = Nunito,
                                fontWeight = FontWeight.ExtraBold,
                                fontSize = 28.sp
                        ),
                titleMedium =
                        TextStyle(
                                fontFamily = Nunito,
                                fontWeight = FontWeight.ExtraBold,
                                fontSize = 22.sp
                        ),
                titleSmall =
                        TextStyle(
                                fontFamily = Nunito,
                                fontWeight = FontWeight.Black,
                                fontSize = 18.sp
                        )
        )

@Composable
fun WordsTheme(content: @Composable () -> Unit) {
        MaterialTheme(colorScheme = AppColorScheme, typography = AppTypography, content = content)
}
