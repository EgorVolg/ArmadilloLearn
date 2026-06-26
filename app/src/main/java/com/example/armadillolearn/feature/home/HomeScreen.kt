package com.example.armadillolearn.feature.home
 
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.ui.text.style.TextAlign
import com.example.armadillolearn.core.ui.theme.Nunito
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.armadillolearn.R

@Composable
fun HomeScreen(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        Image(
            painter = painterResource(id = R.drawable.potted_plant),
            contentDescription = "App logo",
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