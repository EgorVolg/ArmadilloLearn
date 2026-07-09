package com.armadillolearn.feature.add_word

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.armadillolearn.R
import com.armadillolearn.core.ui.theme.Accent
import androidx.compose.ui.draw.clip
import androidx.compose.material3.Icon
import androidx.compose.foundation.layout.offset
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource


@Composable
fun LanguageSwitcher(closeFlagList: () -> Unit, flagId: Int) {

    Box(
        modifier = Modifier
            .width(50.dp)
            .height(30.dp)
            .clip(RoundedCornerShape(18.dp))
            .clickable() { closeFlagList() }
            .background(Accent), contentAlignment = Alignment.Center) {

        Icon(
            modifier = Modifier
                .size(24.dp)
                .offset(x = 8.dp)
                .clip(RoundedCornerShape(100.dp)),
            painter = painterResource(id = R.drawable.ru),
            contentDescription = "Flag",
            tint = Color.Unspecified
        )

        Icon(
            modifier = Modifier
                .size(24.dp)
                .offset(x = (-8).dp)
                .clip(RoundedCornerShape(100.dp)),
            painter = painterResource(id = flagId),
            contentDescription = "Flag",
            tint = Color.Unspecified
        )
    }
}