package com.armadillolearn.feature.add_word

import androidx.annotation.DrawableRes
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.size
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

enum class Flags(val code: String, @DrawableRes val iconRes: Int) {
    GB("gb", R.drawable.gb),
    IT("it", R.drawable.it),
    BG("bg", R.drawable.bg);
}

@Composable
fun FlagsList(
    onFlagSelected: (String) -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(10.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Flags.entries.forEach { flag ->
            Icon(
                modifier = Modifier
                    .size(24.dp)
                    .clip(RoundedCornerShape(100.dp))
                    .clickable { onFlagSelected(flag.code) },
                painter = painterResource(id = flag.iconRes),
                contentDescription = flag.code,
                tint = Color.Unspecified
            )
        }
    }
}