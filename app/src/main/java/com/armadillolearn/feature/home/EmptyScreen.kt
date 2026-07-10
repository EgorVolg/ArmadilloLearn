package com.armadillolearn.feature.home

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.padding

import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.armadillolearn.R
import com.armadillolearn.core.ui.theme.Accent
import com.armadillolearn.core.ui.theme.AlphaEmptyBox
import com.armadillolearn.core.ui.theme.PaddingEmptyTop
import com.armadillolearn.core.ui.theme.PaddingEmptyVertical
import com.armadillolearn.core.ui.theme.PaddingEmptyBottom
import com.armadillolearn.core.ui.theme.RadiusImage
import com.armadillolearn.core.ui.theme.RadiusPopup
import com.armadillolearn.core.ui.theme.SizeBorderThin
import com.armadillolearn.core.ui.theme.SizeEmptyBoxHeight
import com.armadillolearn.core.ui.theme.SizeImageLarge
import com.armadillolearn.core.ui.theme.SizeSpacerDefault
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.ui.graphics.Color
import com.armadillolearn.core.ui.components.AddButton
import com.armadillolearn.core.ui.theme.Text
import com.armadillolearn.core.ui.theme.mobileBody
import com.armadillolearn.core.ui.theme.sheetTitle

@Composable
fun EmptyScreen(onShowWindow: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(top = PaddingEmptyVertical, bottom = PaddingEmptyBottom),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .height(SizeEmptyBoxHeight)
                .clip(RoundedCornerShape(RadiusPopup))
                .background(Text.copy(alpha = AlphaEmptyBox)),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center

        ) {
            Image(
                painter = painterResource(id = R.drawable.ic_launcher_playstore),
                contentDescription = stringResource(R.string.app_logo),
                modifier =
                    Modifier
                        .size(SizeImageLarge)
                        .clip(RoundedCornerShape(RadiusImage))
                        .border(SizeBorderThin, Accent, RoundedCornerShape(RadiusImage))
            )

            Spacer(modifier = Modifier.height(SizeSpacerDefault))

            Text(
                text = stringResource(R.string.app_name),
                style = MaterialTheme.typography.sheetTitle,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(SizeSpacerDefault))

            Text(text = stringResource(R.string.let_start_together), style = MaterialTheme.typography.mobileBody)
        }
        Spacer(modifier = Modifier.height(PaddingEmptyTop))

        AddButton(
            onShowWindow
        )
    }
}
