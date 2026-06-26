package com.example.armadillolearn.core.ui.components

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults

import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.material3.MaterialTheme

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.armadillolearn.R
import com.example.armadillolearn.core.ui.theme.Text
import androidx.compose.material3.Text
import com.example.armadillolearn.core.ui.theme.Primary

@Composable
fun SearchWord() {
    val state = rememberTextFieldState()

    OutlinedTextField(
        placeholder = {
            Text(
                text = "Search word or translation",
                style = MaterialTheme.typography.labelLarge,
                color = Primary
            )
        },
        modifier = Modifier
            .fillMaxWidth()
            .height(56.dp),
        state = state,
        shape = RoundedCornerShape(20.dp),
        colors = OutlinedTextFieldDefaults.colors(
            focusedContainerColor = Text,
            unfocusedContainerColor = Text,
            focusedBorderColor = Color.Transparent,
            unfocusedBorderColor = Color.Transparent,
        ),
         
        leadingIcon = {
            Icon(
                painter = painterResource(id = R.drawable.search_ico),
                modifier = Modifier.size(24.dp),
                contentDescription = "Поиск",
                tint = Primary
            )
        })
}