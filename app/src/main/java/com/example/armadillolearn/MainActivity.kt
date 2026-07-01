package com.example.armadillolearn

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column


import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Surface
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.unit.dp
import com.example.armadillolearn.core.ui.components.Header
import androidx.compose.material3.MaterialTheme
import com.example.armadillolearn.core.ui.theme.WordsTheme
import com.example.armadillolearn.feature.home.HomeScreen
import androidx.compose.ui.graphics.toArgb
import androidx.core.view.WindowCompat
import androidx.activity.SystemBarStyle
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource


import androidx.compose.ui.graphics.Color
import com.example.armadillolearn.core.ui.components.Toast

import androidx.compose.runtime.SideEffect
import com.example.armadillolearn.core.ui.theme.Primary
import com.example.armadillolearn.feature.add_word.AddWordPopUpScreen
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.tween
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.core.FastOutSlowInEasing


import kotlinx.coroutines.delay
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.armadillolearn.feature.add_word.AddWordPopUpView
import com.example.armadillolearn.feature.splash_screen.SplashScreen
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.example.armadillolearn.feature.add_word.ValidationResult
import kotlin.time.Duration.Companion.milliseconds


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        actionBar?.hide()
        setContent {
            val isDarkSystem = isSystemInDarkTheme()
            val addWordPopUpView: AddWordPopUpView = viewModel()
            val items by addWordPopUpView.words.collectAsState()
            val searchQuery by addWordPopUpView.searchQuery.collectAsState()
            val words by addWordPopUpView.words.collectAsState()
            val allWords by addWordPopUpView.allWords.collectAsState()

            var darkTheme by remember {
                mutableStateOf(isDarkSystem)
            }

            var show by remember {
                mutableStateOf(false)
            }

            var toastResult by remember {
                mutableStateOf<ValidationResult?>(null)
            }

            var showSplash by remember {
                mutableStateOf(true)
            }

            LaunchedEffect(Unit) {
                addWordPopUpView.loadWords(this@MainActivity)
            }

            LaunchedEffect(Unit) {
                if (showSplash) {
                    delay(1000.milliseconds)
                    showSplash = false
                }
            }

            LaunchedEffect(toastResult) {
                if (toastResult != null) {
                    delay(2400.milliseconds)
                    toastResult = null
                }
            }

            fun onShowWindow() {
                show = !show
            }

            fun showToast(result: ValidationResult) {
                toastResult = result
            }

            WordsTheme(darkTheme = darkTheme) {
                SideEffect {
                    enableEdgeToEdge(
                        statusBarStyle = SystemBarStyle.light(
                            Color.Transparent.toArgb(), Color.Transparent.toArgb()
                        ), navigationBarStyle = SystemBarStyle.light(
                            Color.Transparent.toArgb(), Color.Transparent.toArgb()
                        )
                    )

                    WindowCompat.getInsetsController(window, window.decorView)?.apply {
                        isAppearanceLightStatusBars = !darkTheme
                        isAppearanceLightNavigationBars = !darkTheme
                    }
                }

                Surface(
                    modifier = Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background
                ) {

                    if (showSplash) {

                        SplashScreen()

                    } else {

                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .navigationBarsPadding()
                        ) {

                            Column(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .padding(
                                        start = 24.dp, end = 24.dp, top = 14.dp
                                    )
                            ) {
                                Header(
                                    cardCount = items.size,
                                    searchQuery = searchQuery.isNotEmpty(),
                                    onThemeToggle = {
                                        darkTheme = !darkTheme
                                    })

                                HomeScreen(
                                    onShowWindow = { onShowWindow() },
                                    showToast = { result -> showToast(result) })

                            }

                            toastResult?.let { result ->
                                Column(
                                    modifier = Modifier
                                        .fillMaxSize()
                                        .padding(top = 56.dp),
                                    horizontalAlignment = Alignment.CenterHorizontally,
                                ) {
                                    Toast(result)
                                }
                            }

                            AnimatedVisibility(
                                visible = show, enter = fadeIn(
                                    animationSpec = tween(
                                        durationMillis = 300, easing = FastOutSlowInEasing
                                    )
                                ), exit = fadeOut(
                                    animationSpec = tween(
                                        durationMillis = 300,
                                        delayMillis = 400,
                                        easing = FastOutSlowInEasing
                                    )
                                )
                            ) {
                                // затемненный фон
                                Box(
                                    modifier = Modifier
                                        .fillMaxSize()
                                        .background(
                                            Primary.copy(alpha = 0.72f)
                                        )
                                        .clickable {
                                            onShowWindow()
                                        })
                            }

                            // окно поверх
                            AnimatedVisibility(
                                visible = show, enter = slideInVertically(
                                    initialOffsetY = { fullHeight -> fullHeight },
                                    animationSpec = tween(
                                        durationMillis = 400, easing = FastOutSlowInEasing
                                    )
                                ), exit = slideOutVertically(
                                    targetOffsetY = { fullHeight -> fullHeight }, animationSpec = tween(
                                        durationMillis = 400, easing = FastOutSlowInEasing
                                    )
                                ), modifier = Modifier.align(Alignment.BottomCenter)
                            ) {
                                Box(
                                    modifier = Modifier
                                        .padding(
                                            start = 18.dp, end = 18.dp, bottom = 18.dp
                                        )
                                        .imePadding()
                                        .clickable(
                                            indication = null, interactionSource = remember {
                                                MutableInteractionSource()
                                            }) {}) {
                                    AddWordPopUpScreen(
                                        viewModel = addWordPopUpView,
                                        onShowWindow = { onShowWindow() },
                                        showToast = { result -> showToast(result) })
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
