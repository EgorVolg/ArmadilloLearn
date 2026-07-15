package com.armadillolearn

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.SystemBarStyle
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.unit.dp
import androidx.core.view.WindowCompat
import androidx.lifecycle.viewmodel.compose.viewModel
import com.armadillolearn.core.ui.components.Header
import com.armadillolearn.core.ui.components.Toast
import com.armadillolearn.core.ui.theme.AlphaOverlay
import com.armadillolearn.core.ui.theme.AnimationDelayMs
import com.armadillolearn.core.ui.theme.AnimationFastMs
import com.armadillolearn.core.ui.theme.AnimationSlowMs
import com.armadillolearn.core.ui.theme.AppBorderDark
import com.armadillolearn.core.ui.theme.AppBorderLight
import com.armadillolearn.core.ui.theme.PaddingCardBottom
import com.armadillolearn.core.ui.theme.PaddingCardHorizontal
import com.armadillolearn.core.ui.theme.PaddingScreenHorizontal
import com.armadillolearn.core.ui.theme.PaddingScreenTop
import com.armadillolearn.core.ui.theme.PaddingToastTop
import com.armadillolearn.core.ui.theme.SplashDurationMs
import com.armadillolearn.core.ui.theme.ToastDurationMs
import com.armadillolearn.core.ui.theme.WordsTheme
import com.armadillolearn.feature.add_word.components.WordsViewModel
import com.armadillolearn.feature.add_word.components.ValidationResult
import com.armadillolearn.feature.add_word.ui.AddWordPopUpScreen
import com.armadillolearn.feature.home.HomeScreen
import com.armadillolearn.feature.splash_screen.SplashScreen
import kotlinx.coroutines.delay
import kotlin.time.Duration.Companion.milliseconds


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        actionBar?.hide()
        setContent {
            val isDarkSystem = isSystemInDarkTheme()
            val wordsViewModel: WordsViewModel = viewModel()
            val words by wordsViewModel.words.collectAsState()
            val searchQuery by wordsViewModel.searchQuery.collectAsState()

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
                wordsViewModel.loadWords(this@MainActivity)
            }

            LaunchedEffect(Unit) {
                if (showSplash) {
                    delay(SplashDurationMs.milliseconds)
                    showSplash = false
                }
            }

            LaunchedEffect(toastResult) {
                if (toastResult != null) {
                    delay(ToastDurationMs.milliseconds)
                    toastResult = null
                }
            }

            fun onShowWindow() {
                show = !show
            }

            fun showToast(result: ValidationResult) {
                toastResult = result
            }

            val appBorderColor = if (darkTheme) AppBorderDark else AppBorderLight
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
                if (showSplash) {
                    SplashScreen()
                } else {
                    Surface(
                        modifier = Modifier
                            .fillMaxSize()
                            .border(8.dp, appBorderColor, RoundedCornerShape(36.dp)),
                        color = MaterialTheme.colorScheme.background

                    ) {

                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .navigationBarsPadding()
                        ) {

                            Column(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .padding(
                                        start = PaddingScreenHorizontal,
                                        end = PaddingScreenHorizontal,
                                        top = PaddingScreenTop
                                    )
                            ) {
                                Header(
                                    cardCount = words.size,
                                    searchQuery = searchQuery.isNotEmpty(),
                                    onThemeToggle = {
                                        darkTheme = !darkTheme
                                    })

                                HomeScreen(
                                    viewModel = wordsViewModel,
                                    onShowWindow = { onShowWindow() },
                                    showToast = { result -> showToast(result) })

                            }

                            toastResult?.let { result ->
                                Column(
                                    modifier = Modifier
                                        .fillMaxSize()
                                        .padding(top = PaddingToastTop),
                                    horizontalAlignment = Alignment.CenterHorizontally,
                                ) {
                                    Toast(result)
                                }
                            }

                            AnimatedVisibility(
                                visible = show, enter = fadeIn(
                                    animationSpec = tween(
                                        durationMillis = AnimationFastMs,
                                        easing = FastOutSlowInEasing
                                    )
                                ), exit = fadeOut(
                                    animationSpec = tween(
                                        durationMillis = AnimationFastMs,
                                        delayMillis = AnimationDelayMs,
                                        easing = FastOutSlowInEasing
                                    )
                                )
                            ) {
                                // затемненный фон
                                Box(
                                    modifier = Modifier
                                        .fillMaxSize()
                                        .background(
                                            MaterialTheme.colorScheme.primary.copy(alpha = AlphaOverlay)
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
                                        durationMillis = AnimationSlowMs,
                                        easing = FastOutSlowInEasing
                                    )
                                ), exit = slideOutVertically(
                                    targetOffsetY = { fullHeight -> fullHeight },
                                    animationSpec = tween(
                                        durationMillis = AnimationSlowMs,
                                        easing = FastOutSlowInEasing
                                    )
                                ), modifier = Modifier.align(Alignment.BottomCenter)
                            ) {
                                Box(
                                    modifier = Modifier
                                        .padding(
                                            start = PaddingCardHorizontal,
                                            end = PaddingCardHorizontal,
                                            bottom = PaddingCardBottom
                                        )
                                        .imePadding()
                                        .clickable(
                                            indication = null, interactionSource = remember {
                                                MutableInteractionSource()
                                            }) {}) {
                                    AddWordPopUpScreen(
                                        viewModel = wordsViewModel,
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