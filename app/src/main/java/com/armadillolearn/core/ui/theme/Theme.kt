package com.armadillolearn.core.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.staticCompositionLocalOf

val LocalIsDarkTheme = staticCompositionLocalOf { false }

private val LightColorScheme = lightColorScheme(
    // Фон приложения — Desert/Background
    primary = Primary,
    // Позитивный акцент — Desert/Cactus Green
    secondary = Cactus,
    // Глубокий акцент — Desert/Dark Green
    tertiary = DarkGreen,
    // Фон приложения — Desert/Background
    background = Primary,
    // Карточки — Desert/Card
    surface = Cards,
    // Карточки — Desert/Card
    surfaceVariant = Cards,
    // Основной текст — Desert/Cream Text
    onPrimary = Text,
    onSecondary = Text,
    onTertiary = Text,
    onBackground = Text,
    onSurface = Text,
    error = ErrorRed,
    // Акцент — Desert/Accent
    errorContainer = Accent
)

private val DarkColorScheme = darkColorScheme(
    // Фон приложения — Desert/Background Dark
    primary = PrimaryDark,
    // Позитивный акцент — Desert/Cactus Green Dark
    secondary = CactusDark,
    // Глубокий акцент — Desert/Dark Green Dark
    tertiary = DarkGreenDark,
    // Фон приложения — Desert/Background Dark
    background = PrimaryDark,
    // Карточки — Desert/Card Dark
    surface = CardsDark,
    // Карточки — Desert/Card Dark
    surfaceVariant = CardsDark,
    // Основной текст — Desert/Cream Text Dark
    onPrimary = TextDark,
    onSecondary = TextDark,
    onTertiary = TextDark,
    onBackground = TextDark,
    onSurface = TextDark,
    error = ErrorRed,
    // Акцент — Desert/Accent Dark
    errorContainer = AccentDark
)

private val AppTypography = Typography(
    displayLarge = TextStyle(
        fontFamily = Nunito,
        fontWeight = FontWeight.ExtraBold,
        fontSize = 42.sp,
        lineHeight = 44.sp,
        letterSpacing = (-0.03).sp
    ),

    displayMedium = TextStyle(
        fontFamily = Nunito,
        fontWeight = FontWeight.ExtraBold,
        fontSize = 26.sp,
        lineHeight = 30.sp,
        letterSpacing = (-0.02).sp
    ),

    displaySmall = TextStyle(
        fontFamily = Nunito, fontWeight = FontWeight.Black, fontSize = 26.sp, lineHeight = 29.sp
    ),

    headlineLarge = TextStyle(
        fontFamily = Nunito, fontWeight = FontWeight.Black, fontSize = 24.sp, lineHeight = 26.sp
    ),

    headlineMedium = TextStyle(
        fontFamily = Nunito,
        fontWeight = FontWeight.ExtraBold,
        fontSize = 28.sp,
        lineHeight = 31.sp,
        letterSpacing = (-0.02).sp
    ),

    headlineSmall = TextStyle(
        fontFamily = Nunito, fontWeight = FontWeight.Black, fontSize = 19.sp, lineHeight = 21.sp
    ),

    titleLarge = TextStyle(
        fontFamily = Nunito, fontWeight = FontWeight.ExtraBold, fontSize = 18.sp, lineHeight = 21.sp
    ),

    titleMedium = TextStyle(
        fontFamily = Nunito, fontWeight = FontWeight.ExtraBold, fontSize = 17.sp, lineHeight = 19.sp
    ),

    titleSmall = TextStyle(
        fontFamily = Nunito, fontWeight = FontWeight.ExtraBold, fontSize = 13.sp, lineHeight = 14.sp
    ),

    bodyLarge = TextStyle(
        fontFamily = Nunito,
        fontWeight = FontWeight.Medium,
        fontSize = 16.sp,
        lineHeight = 23.sp,
        letterSpacing = (-0.02).sp
    ),

    bodyMedium = TextStyle(
        fontFamily = Nunito, fontWeight = FontWeight.SemiBold, fontSize = 14.sp, lineHeight = 18.sp
    ),

    bodySmall = TextStyle(
        fontFamily = Nunito,
        fontWeight = FontWeight.Bold,
        fontSize = 13.sp,
        lineHeight = 16.sp,
        letterSpacing = 0.02.sp
    ),

    labelLarge = TextStyle(
        fontFamily = Nunito, fontWeight = FontWeight.Black, fontSize = 16.sp, lineHeight = 16.sp
    ),

    labelMedium = TextStyle(
        fontFamily = Nunito, fontWeight = FontWeight.Bold, fontSize = 14.sp, lineHeight = 14.sp
    ),

    labelSmall = TextStyle(
        fontFamily = Nunito, fontWeight = FontWeight.ExtraBold, fontSize = 12.sp, lineHeight = 12.sp
    )
)

// Project-specific typography extensions

// App Title: Nunito, 800, 42.sp
val Typography.appTitle: TextStyle
    get() = displayLarge

// Mobile Heading: Nunito, 800, 26.sp
val Typography.mobileHeading: TextStyle
    get() = displayMedium

// Mobile Body: Nunito, 500, 16.sp
val Typography.mobileBody: TextStyle
    get() = bodyLarge

// Mobile Caption: Nunito, 700, 13.sp
val Typography.mobileCaption: TextStyle
    get() = bodySmall

// Screen title: Nunito, 900, 26.sp
val Typography.screenTitle: TextStyle
    get() = displaySmall

// Sheet or state title: Nunito, 900, 24.sp
val Typography.sheetTitle: TextStyle
    get() = headlineLarge

// Word card word: Nunito, 800, 18.sp
val Typography.wordCardWord: TextStyle
    get() = titleLarge

// Word card translation: Nunito, 600, 14.sp
val Typography.wordCardTranslation: TextStyle
    get() = bodyMedium

// Button text: Nunito, 900, 16.sp
val Typography.buttonText: TextStyle
    get() = labelLarge

// Input label: Nunito, 800, 12.sp
val Typography.inputLabel: TextStyle
    get() = labelSmall

// Input value: Nunito, 800, 17.sp
val Typography.inputValue: TextStyle
    get() = titleMedium

// Search placeholder: Nunito, 700, 14.sp
val Typography.searchPlaceholder: TextStyle
    get() = labelMedium

// Widget word: Nunito, 900, 19.sp
val Typography.widgetWord: TextStyle
    get() = headlineSmall

// Widget translation: Nunito, 800, 13.sp
val Typography.widgetTranslation: TextStyle
    get() = titleSmall

// Chip text: Nunito, 800, 12.sp
val Typography.chipText: TextStyle
    get() = labelSmall

@Composable
fun WordsTheme(darkTheme: Boolean = isSystemInDarkTheme(), content: @Composable () -> Unit) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme
    CompositionLocalProvider(LocalIsDarkTheme provides darkTheme) {
        MaterialTheme(colorScheme = colorScheme, typography = AppTypography, content = content)
    }
}
