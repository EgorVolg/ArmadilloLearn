package com.example.words.feature.home

import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.words.R
import com.example.words.core.ui.theme.Accent

@Composable
fun HomeScreen() {
        Column(
                modifier = Modifier.fillMaxSize(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
        ) {
                Image(
                        painter = painterResource(id = R.drawable.ic_launcher_playstore),
                        contentDescription = "App logo",
                        modifier =
                                Modifier.size(132.dp)
                                        .clip(RoundedCornerShape(100.dp))
                                        .border(2.dp, Accent, RoundedCornerShape(100.dp))
                )

                Spacer(modifier = Modifier.height(18.dp))

                Text(
                        text = "Armadillo Learn",
                        style = MaterialTheme.typography.titleLarge,
                        modifier = Modifier.width(300.dp)
                )

                Spacer(modifier = Modifier.height(18.dp))

                Text(text = "Let's start together!", style = MaterialTheme.typography.bodyLarge)
        }
}
