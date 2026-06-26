package com.example.armadillolearn.feature.SplachScreen

import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.ui.text.style.TextAlign
import com.example.armadillolearn.core.ui.theme.Nunito
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.armadillolearn.R
import com.example.armadillolearn.core.ui.theme.Accent
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text

@Composable fun SplashScreen(modifier: Modifier = Modifier) {


Column(
        modifier = modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        Image(
            painter = painterResource(id = R.drawable.ic_launcher_playstore),
            contentDescription = "App logo",
            modifier =
                Modifier
                    .size(132.dp)
                    .clip(RoundedCornerShape(100.dp))
                    .border(2.dp, Accent, RoundedCornerShape(100.dp))
        )

        Spacer(modifier = Modifier.height(18.dp))

        Text(
            text = "Armadillo Learn",
            style = MaterialTheme.typography.titleLarge,
            textAlign = TextAlign.Center,
            fontFamily = Nunito

        )

        Spacer(modifier = Modifier.height(18.dp))

        Text(text = "Let's start together!", style = MaterialTheme.typography.bodyLarge)
    }
}