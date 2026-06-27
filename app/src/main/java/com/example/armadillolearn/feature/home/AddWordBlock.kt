package com.example.armadillolearn.feature.home

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.material3.MaterialTheme
import androidx.compose.ui.unit.dp
import com.example.armadillolearn.core.ui.theme.Accent
import com.example.armadillolearn.core.ui.theme.Text
import androidx.compose.material3.OutlinedTextField
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.ui.graphics.Color
import com.example.armadillolearn.core.ui.theme.Cards
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.ui.Alignment
import androidx.compose.foundation.layout.PaddingValues
import com.example.armadillolearn.core.ui.theme.Primary


@Composable
fun AddWordBlock(onShowWindow: () -> Unit) {
    val wordState = rememberTextFieldState()
    val translationState = rememberTextFieldState()

    Column(
        modifier = Modifier
            .background(Cards, RoundedCornerShape(30.dp))
            .padding(
                bottom = 24.dp, top = 18.dp, start = 18.dp, end = 18.dp
            ),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally

    ) {
        Spacer(
            modifier = Modifier
                .background(Text.copy(alpha = 0.34f), RoundedCornerShape(30.dp))
                .width(48.dp)
                .height(5.dp)
        )

        Column(
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text(
                text = "Add word", style = MaterialTheme.typography.headlineLarge
            )

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Text, RoundedCornerShape(24.dp)),
                verticalArrangement = Arrangement.spacedBy(0.dp),
            ) {
                Text(
                    modifier = Modifier.padding(
                        start = 14.dp, end = 14.dp, top = 12.dp, bottom = 7.dp
                    ),
                    text = "Word",
                    color = Primary.copy(alpha = 0.68f),
                    style = MaterialTheme.typography.labelSmall
                )
                OutlinedTextField(
                    modifier = Modifier
                        .padding(start = 14.dp, end = 14.dp, bottom = 12.dp)
                        .height(36.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedContainerColor = Color.Transparent,
                        unfocusedContainerColor = Color.Transparent,
                        focusedBorderColor = Color.Transparent,
                        unfocusedBorderColor = Color.Transparent,
                    ),
                    textStyle = MaterialTheme.typography.titleMedium.copy(Primary),
                    state = wordState,
                    contentPadding = PaddingValues(start = 0.dp),
                    placeholder = {
                        Text(
                            text = "Enter word",
                            color = Primary.copy(alpha = 0.68f),
                            style = MaterialTheme.typography.titleMedium
                        )
                    })
            }

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Text, RoundedCornerShape(24.dp)),
                verticalArrangement = Arrangement.spacedBy(0.dp),
            ) {
                Text(
                    modifier = Modifier.padding(
                        start = 14.dp, end = 14.dp, top = 12.dp, bottom = 7.dp
                    ),
                    text = "Translation",
                    color = Primary.copy(alpha = 0.68f),
                    style = MaterialTheme.typography.labelSmall
                )
                OutlinedTextField(
                    modifier = Modifier
                        .padding(start = 14.dp, end = 14.dp, bottom = 12.dp)
                        .height(36.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedContainerColor = Color.Transparent,
                        unfocusedContainerColor = Color.Transparent,
                        focusedBorderColor = Color.Transparent,
                        unfocusedBorderColor = Color.Transparent,
                    ),
                    textStyle = MaterialTheme.typography.titleMedium.copy(Primary),
                    state = translationState,
                    contentPadding = PaddingValues(start = 0.dp),
                    placeholder = {
                        Text(
                            text = "Enter word",
                            color = Primary.copy(alpha = 0.68f),
                            style = MaterialTheme.typography.titleMedium
                        )
                    })
            }

            Button(
                modifier = Modifier.fillMaxWidth(), colors = ButtonDefaults.buttonColors(
                    containerColor = Accent, contentColor = Text,
                ), shape = RoundedCornerShape(18.dp), onClick = { onShowWindow() }) {
                Text(
                    text = "Save",
                    modifier = Modifier.padding(vertical = 7.dp),
                    style = MaterialTheme.typography.labelLarge
                )
            }
        }
    }
}
