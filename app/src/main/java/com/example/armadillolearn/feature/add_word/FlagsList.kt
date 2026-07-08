package com.example.armadillolearn.feature.add_word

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
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp

@Composable
fun FlagsList(
    flags: List<Pair<String, String>>,
    onFlagSelected: (String) -> Unit,
    modifier: Modifier = Modifier,
) {
    val context = LocalContext.current

    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(10.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        flags.forEach { (drawableName, _) ->
            val flagId = context.resources.getIdentifier(
                drawableName, "drawable", context.packageName
            )
            Icon(
                modifier = Modifier
                    .size(24.dp)
                    .clip(RoundedCornerShape(100.dp))
                    .clickable { onFlagSelected(drawableName) },
                painter = painterResource(id = flagId),
                contentDescription = "Flag",
                tint = Color.Unspecified
            )
        }
    }
}