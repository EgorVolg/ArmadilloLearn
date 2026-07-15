package com.armadillolearn.core.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.armadillolearn.R
import com.armadillolearn.core.ui.theme.SizeAddButton
import com.armadillolearn.core.ui.theme.SizeImageSmall
import com.armadillolearn.core.ui.theme.SizeContentPadding

@Composable
fun AddButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    androidx.compose.material3.Button(
        onClick = onClick,
        modifier = modifier.size(SizeAddButton),
        shape = CircleShape,
        contentPadding = PaddingValues(SizeContentPadding),
        colors =
            ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.errorContainer,
                contentColor = MaterialTheme.colorScheme.onBackground
            )
    ) {
        Image(
            modifier = Modifier.size(SizeImageSmall),
            painter = painterResource(R.drawable.plus),
            contentDescription = stringResource(R.string.add_word_button)
        )
    }
}
