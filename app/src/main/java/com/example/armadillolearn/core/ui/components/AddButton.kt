package com.example.armadillolearn.core.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.ButtonDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.armadillolearn.R
import com.example.armadillolearn.core.ui.theme.Accent
import com.example.armadillolearn.core.ui.theme.Text

@Composable
fun AddButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    androidx.compose.material3.Button(
        onClick = onClick,
        modifier = modifier.size(62.dp),
        shape = CircleShape,
        contentPadding = PaddingValues(18.dp),
        colors =
            ButtonDefaults.buttonColors(
                containerColor = Accent,
                contentColor = Text
            )
    ) {
        Image(
            modifier = Modifier.size(26.dp),
            painter = painterResource(R.drawable.plus),

            contentDescription = "Add word button"
        )
    }
}