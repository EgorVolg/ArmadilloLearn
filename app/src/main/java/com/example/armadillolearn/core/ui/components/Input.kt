package com.example.armadillolearn.core.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults

import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.armadillolearn.R
import com.example.armadillolearn.core.ui.theme.Text
import androidx.compose.material3.Text
import androidx.compose.material3.IconButton
import androidx.compose.material3.ButtonDefaults
import com.example.armadillolearn.core.ui.theme.Primary
import com.example.armadillolearn.core.ui.theme.Accent
import com.example.armadillolearn.core.ui.theme.Cactus
import com.example.armadillolearn.core.ui.theme.DarkGreen
import com.example.armadillolearn.core.ui.theme.searchPlaceholder

@Composable
fun SearchWord() {
    val state = rememberTextFieldState()
    val focusManager = LocalFocusManager.current

    fun clear() {
        state.edit {
            replace(0, length, "")
        }
        focusManager.clearFocus()
    }

    OutlinedTextField(
        placeholder = {
            Text(
                text = "Search word or translation",
                style = MaterialTheme.typography.searchPlaceholder,
                color = Primary
            )
        },
        modifier = Modifier
            .fillMaxWidth()
            .height(56.dp),
        state = state,
        textStyle = MaterialTheme.typography.labelLarge.copy(
            color = Primary
        ),
        shape = RoundedCornerShape(20.dp),
        colors = OutlinedTextFieldDefaults.colors(
            focusedContainerColor = Text,
            unfocusedContainerColor = Text,
            focusedBorderColor = Accent,
            unfocusedBorderColor = Color.Transparent,
        ),


        leadingIcon = {
            Icon(
                painter = painterResource(id = R.drawable.search_ico),
                modifier = Modifier.size(24.dp),
                contentDescription = "Поиск",
                tint = Primary
            )
        },

        trailingIcon = {
            if (state.text.isNotEmpty()) {
                IconButton(onClick = { clear() }) {
                    Icon(
                        painter = painterResource(id = R.drawable.x_ico),
                        modifier = Modifier.size(24.dp),
                        contentDescription = "Clear",
                        tint = Primary
                    )
                }
            }
        })
    if (state.text.isNotEmpty()) {


        Row(modifier = Modifier.padding(vertical = 18.dp)) {
            Button(
                onClick = { },
                modifier = Modifier
                    .height(49.dp)
                    .border(
                        1.dp, Accent,
                        RoundedCornerShape(99.dp)
                    ),

                colors = ButtonDefaults.buttonColors(
                    containerColor = Accent.copy(alpha = 0.24f),
                )

            ) {
                Text(
                    text = "Word",
                    style = MaterialTheme.typography.labelSmall,
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 7.dp)
                )
            }

            Spacer(modifier = Modifier.width(8.dp))

            Button(
                onClick = {}, modifier = Modifier.border(
                    1.dp, DarkGreen.copy(alpha = 0.45f),
                    RoundedCornerShape(99.dp)
                ),
                colors = ButtonDefaults.buttonColors(
                    containerColor = DarkGreen.copy(alpha = 0.24f),
                )

            ) {
                Text(
                    text = "Translation",
                    style = MaterialTheme.typography.labelSmall,
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 7.dp)
                )
            }
        }
    }
}

