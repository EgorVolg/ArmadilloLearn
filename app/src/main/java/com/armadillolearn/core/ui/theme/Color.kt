package com.armadillolearn.core.ui.theme

import androidx.compose.ui.graphics.Color


// ===== Light Theme (from style-table.md) =====

/** Фон приложения — Desert/Background: rgb(123, 74, 52) */
val Primary = Color(0xFF7B4A34)

/** Карточки — Desert/Card: rgb(168, 109, 84) */
val Cards = Color(0xFFA86D54)

/** Акцент — Desert/Accent: rgb(231, 139, 97) */
val Accent = Color(0xFFE78B61)

/** Основной текст — Desert/Cream Text: rgb(245, 228, 216) */
val Text = Color(0xFFF5E4D8)

/** Позитивный акцент — Desert/Cactus Green: rgb(125, 170, 88) */
val Cactus = Color(0xFF7DAA58)

/** Глубокий акцент — Desert/Dark Green: rgb(45, 110, 86) */
val DarkGreen = Color(0xFF2D6E56)

/** Прозрачная поверхность — Subtle Transparency: rgba(245, 228, 216, 0.08) */
val SubtleTransparency = Color(0x14F5E4D8)


// ===== Dark Theme (from style-table.md) =====

/** Фон приложения — Desert/Background Dark: rgb(45, 31, 26) */
val PrimaryDark = Color(0xFF2D1F1A)

/** Карточки — Desert/Card Dark: rgb(53, 35, 30) — совпадает с фоном инпута */
val CardsDark = Color(0xFF35231E)

/** Акцент — Desert/Accent Dark: rgb(231, 139, 97) */
val AccentDark = Color(0xFFE78B61)

/** Основной текст — Desert/Cream Text Dark: rgb(255, 239, 226) */
val TextDark = Color(0xFFFFEFE2)

/** Позитивный акцент — Desert/Cactus Green Dark: rgb(125, 170, 88) */
val CactusDark = Color(0xFF7DAA58)

/** Глубокий акцент — Desert/Dark Green Dark: rgb(28, 82, 64) */
val DarkGreenDark = Color(0xFF1C5240)

/** Прозрачная поверхность — Subtle Transparency Dark: rgba(255, 239, 226, 0.10) */
val SubtleTransparencyDark = Color(0x1AFFEFE2)


// ===== App Border Colors =====

/** Рамка приложения — светлая тема: F5E4D8 14% */
val AppBorderLight = Color(0x24F5E4D8)

/** Рамка приложения — тёмная тема: F5E4D8 10% */
val AppBorderDark = Color(0x1AF5E4D8)


// ===== Card & Header Text Colors (muted for eye comfort) =====

/** Текст на карточках — светлая тема: фон A86D54, текст мягкий */
val CardTextLight = Color(0xFFD7B8A5)

/** Текст на карточках — тёмная тема: фон 35231E, текст мягкий */
val CardTextDark = Color(0xFFD4C5B8)

/** Подзаголовок в Header — светлая тема */
val HeaderSubtextLight = Color(0xFFD7B8A5)

/** Подзаголовок в Header — тёмная тема */
val HeaderSubtextDark = Color(0xFFD4C5B8)


// ===== Input-Specific Colors =====

/** Input background — light: Desert/Cream Text (F5E4D8), dark: Desert/Card Dark (35231E) */
val InputBackgroundLight = Text
val InputBackgroundDark = Color(0xFF35231E)

/** Input border — dark: Desert/Accent Dark (F0A06C) */
val InputBorderDark = Color(0xFFF0A06C)

/** Input icon color — Primary (7B4A34) for both themes */
val InputIconColor = Primary


// ===== Additional UI Colors (kept for backward compatibility) =====

val Secondary = Color(0xFF8F5A42)
val SecondaryText = Color(0xFFD7B8A5)
val SecondaryTextDark = Color(0xFFFFEFE2)
val ErrorRed = Color(0xFFD65A5A)