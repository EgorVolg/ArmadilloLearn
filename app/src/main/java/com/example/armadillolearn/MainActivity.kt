package com.example.armadillolearn

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Surface
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.armadillolearn.core.ui.components.Header
import androidx.compose.material3.MaterialTheme
import com.example.armadillolearn.core.ui.theme.WordsTheme
import com.example.armadillolearn.feature.home.HomeScreen
import androidx.compose.ui.graphics.toArgb
import androidx.core.view.WindowCompat
import androidx.activity.SystemBarStyle
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.runtime.SideEffect

data class Word(val word: String, val translation: String)

val items = listOf(
    Word("Hello", "Привет"),
    Word("World", "Мир"),
    Word("Cat", "Кошка"),
    Word("Dog", "Собака"),
    Word("Book", "Книга"),
    Word("House", "Дом"),
    Word("Car", "Машина"),
    Word("Tree", "Дерево"),
    Word("Water", "Вода"),
    Word("Fire", "Огонь"),
    Word("Sun", "Солнце"),
    Word("Moon", "Луна"),
    Word("Star", "Звезда"),
    Word("Bird", "Птица"),
    Word("Fish", "Рыба"),
    Word("Time", "Время"),
    Word("Day", "День"),
    Word("Night", "Ночь"),
    Word("Love", "Любовь"),
    Word("Life", "Жизнь"),
    Word("Friend", "Друг"),
    Word("Work", "Работа"),
    Word("School", "Школа"),
    Word("Food", "Еда"),
    Word("Music", "Музыка"),
    Word("Happy", "Счастливый"),
    Word("Sad", "Грустный"),
    Word("Big", "Большой"),
    Word("Small", "Маленький"),
    Word("Good", "Хороший"),
    Word("Bad", "Плохой")
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        actionBar?.hide()
        setContent {
            val isDarkSystem = isSystemInDarkTheme()
            var darkTheme by remember { mutableStateOf(isDarkSystem) }
            WordsTheme(darkTheme = darkTheme) {
                val backgroundColor = MaterialTheme.colorScheme.background

                SideEffect {
                    // Обновляем цвета баров при смене темы
                    enableEdgeToEdge(
                        statusBarStyle = SystemBarStyle.light(
                            Color.Transparent.toArgb(),
                            Color.Transparent.toArgb()
                        ),
                        navigationBarStyle = SystemBarStyle.light(
                            Color.Transparent.toArgb(),
                            Color.Transparent.toArgb()
                        )
                    )

                    // Устанавливаем цвет иконок
                    val windowInsetsController =
                        WindowCompat.getInsetsController(window, window.decorView)
                    windowInsetsController?.isAppearanceLightStatusBars = !darkTheme
                    windowInsetsController?.isAppearanceLightNavigationBars = !darkTheme
                }
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    Column(
                        modifier = Modifier
                            .navigationBarsPadding()
                            .fillMaxSize()
                            .padding(end = 24.dp, start = 24.dp, top = 14.dp)
                    ) {
                        Header(items.size, onThemeToggle = { darkTheme = !darkTheme })
                        HomeScreen(items)
                    }
                }
            }
        }
    }
}
