package com.example.armadillolearn.core.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults

import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.collectAsState
import kotlinx.coroutines.flow.MutableStateFlow
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.armadillolearn.R
import com.example.armadillolearn.core.ui.theme.Text
import androidx.compose.material3.Text
import androidx.compose.material3.IconButton
import com.example.armadillolearn.core.ui.theme.Primary
import com.example.armadillolearn.core.ui.theme.Accent
import com.example.armadillolearn.core.ui.theme.Cactus
import com.example.armadillolearn.core.ui.theme.searchPlaceholder

@Composable
fun SearchWord(
    selectedFilter: MutableStateFlow<String>,
    onSearchChanged: (query: String, filter: String) -> Unit
) {
    val state = rememberTextFieldState()
    val focusManager = LocalFocusManager.current
    val currentFilter by selectedFilter.collectAsState()

    fun clear() {
        state.edit {
            replace(0, length, "")
        }
        onSearchChanged("", currentFilter)
        focusManager.clearFocus()
    }

    LaunchedEffect(state.text) {
        onSearchChanged(state.text.toString(), currentFilter)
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
            .padding(bottom = 16.dp)
            .fillMaxWidth()
            .background(Color.Transparent)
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
        }
    )

    if (state.text.isNotEmpty()) {
        Row(
        ) {
            Box(
                modifier = Modifier
                    .background(
                        if (currentFilter == "Word") Accent else Accent.copy(alpha = 0.24f),
                        RoundedCornerShape(99.dp)
                    )
                    .border(1.dp, Accent.copy(alpha = 0.45f), RoundedCornerShape(99.dp))
                    .clickable(
                        interactionSource = remember { MutableInteractionSource() },
                        indication = null
                    ) {
                        onSearchChanged(state.text.toString(), "Word")
                    }
            ) {
                Text(
                    text = "Word",
                    style = MaterialTheme.typography.labelSmall,
                    color = Text,
                    modifier = Modifier.padding(vertical = 7.dp, horizontal = 10.dp)
                )
            }

            Spacer(modifier = Modifier.width(6.dp))

            Box(
                modifier = Modifier
                    .background(
                        if (currentFilter == "Translation") Cactus else Cactus.copy(alpha = 0.24f),
                        RoundedCornerShape(99.dp)
                    )
                    .border(1.dp, Cactus.copy(alpha = 0.45f), RoundedCornerShape(99.dp))
                    .clickable(
                        interactionSource = remember { MutableInteractionSource() },
                        indication = null
                    ) {
                        onSearchChanged(state.text.toString(), "Translation")
                    }
            ) {
                Text(
                    text = "Translation",
                    style = MaterialTheme.typography.labelSmall,
                    color = Text,
                    modifier = Modifier.padding(vertical = 7.dp, horizontal = 10.dp)
                )
            }
        }
    }
}

