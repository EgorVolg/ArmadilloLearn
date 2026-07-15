package com.armadillolearn.feature.add_word.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.armadillolearn.R
import com.armadillolearn.core.ui.theme.InputBackgroundDark
import com.armadillolearn.core.ui.theme.InputBackgroundLight
import com.armadillolearn.core.ui.theme.InputBorderDark
import com.armadillolearn.core.ui.theme.LocalIsDarkTheme
import com.armadillolearn.core.ui.theme.RadiusFlagList
import com.armadillolearn.feature.add_word.components.getFlagId

@Composable
fun LanguageSwitcher(
    closeFlagList: () -> Unit,
    originalLanguage: Int,
    translationLanguage: Int
) {
    val isDark = LocalIsDarkTheme.current
    val switcherBackground = if (isDark) InputBackgroundDark else InputBackgroundLight
    val switcherBorder = if (isDark) InputBorderDark else InputBorderDark

    Box(
        modifier = Modifier
            .width(50.dp)
            .height(30.dp)
            .clip(RoundedCornerShape(RadiusFlagList))
            .clickable() { closeFlagList() }
            .border(1.dp, switcherBorder, RoundedCornerShape(RadiusFlagList))
            .background(switcherBackground, RoundedCornerShape(RadiusFlagList)),
        contentAlignment = Alignment.Center) {

        Icon(
            modifier = Modifier
                .size(24.dp)
                .offset(x = 8.dp)
                .clip(RoundedCornerShape(100.dp)),
            painter = painterResource(id = originalLanguage),
            contentDescription = stringResource(com.armadillolearn.R.string.flag),
            tint = Color.Unspecified
        )

        Icon(
            modifier = Modifier
                .size(24.dp)
                .offset(x = (-8).dp)
                .clip(RoundedCornerShape(100.dp)),
            painter = painterResource(id = translationLanguage),
            contentDescription = stringResource(com.armadillolearn.R.string.flag),
            tint = Color.Unspecified
        )
    }
}