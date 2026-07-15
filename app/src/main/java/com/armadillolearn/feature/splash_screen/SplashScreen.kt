package com.armadillolearn.feature.splash_screen

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.armadillolearn.R
import com.armadillolearn.core.ui.theme.RadiusImage
import com.armadillolearn.core.ui.theme.SizeBorderThin
import com.armadillolearn.core.ui.theme.SizeImageLarge
import com.armadillolearn.core.ui.theme.SizeSpacerLarge
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import com.armadillolearn.core.ui.theme.mobileBody
import com.armadillolearn.core.ui.theme.sheetTitle

@Composable
fun SplashScreen(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        Image(
            painter = painterResource(id = R.drawable.ic_launcher_playstore),
            contentDescription = stringResource(R.string.app_logo),
            modifier = Modifier
                .size(SizeImageLarge)
                .clip(RoundedCornerShape(RadiusImage))
                .border(
                    SizeBorderThin,
                    MaterialTheme.colorScheme.errorContainer,
                    RoundedCornerShape(RadiusImage)
                )
        )

        Spacer(modifier = Modifier.height(SizeSpacerLarge))

        Text(
            text = stringResource(R.string.app_name),
            style = MaterialTheme.typography.sheetTitle,
            textAlign = TextAlign.Center,
            color = MaterialTheme.colorScheme.onBackground
        )

        Spacer(modifier = Modifier.height(SizeSpacerLarge))

        Text(
            text = stringResource(R.string.let_start_together),
            style = MaterialTheme.typography.mobileBody,
            color = MaterialTheme.colorScheme.onBackground
        )
    }
}
