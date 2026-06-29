package com.example.armadillolearn.core.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.material3.MaterialTheme
import androidx.compose.ui.res.painterResource
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.paddingFrom
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.unit.dp
import com.example.armadillolearn.core.ui.theme.Text
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.Alignment
import androidx.compose.ui.draw.alpha
import com.example.armadillolearn.R
import com.example.armadillolearn.core.ui.theme.Cactus
import com.example.armadillolearn.core.ui.theme.ErrorRed
import com.example.armadillolearn.feature.add_word.ValidationResult

@Composable
fun Toast(result: ValidationResult) {
    Row(
        modifier = Modifier

            .fillMaxWidth(0.9f)
            .heightIn(min = 65.dp)
            .background(Text, RoundedCornerShape(12.dp)),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        if (result.isValid) {
            Image(
                modifier = Modifier
                    .padding(start = 10.dp)
                    .size(35.dp),
                painter = painterResource(id = R.drawable.check),
                contentDescription = "Done successfully",
            )
            Text(result.message, color = Cactus, style = MaterialTheme.typography.titleMedium)
        } else {
            Image(
                modifier = Modifier
                    .padding(horizontal = 10.dp)
                    .size(35.dp),
                painter = painterResource(
                    id = R.drawable.x_ico,
                ),
                colorFilter = ColorFilter.tint(ErrorRed),
                contentDescription = "Error",
            )
            Text(
                result.message, color = ErrorRed, style = MaterialTheme.typography.titleMedium
            )
        }
    }
}