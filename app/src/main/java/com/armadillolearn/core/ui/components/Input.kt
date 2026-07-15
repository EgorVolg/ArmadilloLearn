package com.armadillolearn.core.ui.components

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
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.armadillolearn.R
import androidx.compose.material3.Text
import androidx.compose.material3.IconButton
import com.armadillolearn.core.ui.theme.Accent
import com.armadillolearn.core.ui.theme.Cactus
import com.armadillolearn.core.ui.theme.InputBackgroundDark
import com.armadillolearn.core.ui.theme.InputBackgroundLight
import com.armadillolearn.core.ui.theme.InputBorderDark
import com.armadillolearn.core.ui.theme.InputIconColor
import com.armadillolearn.core.ui.theme.LocalIsDarkTheme
import com.armadillolearn.core.ui.theme.SecondaryText
import com.armadillolearn.core.ui.theme.SmallButton
import com.armadillolearn.core.ui.theme.TextDark
import com.armadillolearn.core.ui.theme.searchPlaceholder

@Composable
fun SearchWord(
    selectedFilter: MutableStateFlow<String>,
    onSearchChanged: (query: String, filter: String) -> Unit
) {
    val state = rememberTextFieldState()
    val focusManager = LocalFocusManager.current
    val currentFilter by selectedFilter.collectAsState()

    val isDark = LocalIsDarkTheme.current
    val inputBackground = if (isDark) InputBackgroundDark else InputBackgroundLight
    val inputTextColor = if (isDark) TextDark else InputIconColor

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
                text = stringResource(R.string.search_hint),
                style = MaterialTheme.typography.searchPlaceholder,
                color = inputTextColor
            )
        },
        modifier = Modifier
            .padding(bottom = 8.dp)
            .fillMaxWidth()
            .background(Color.Transparent)
            .height(56.dp),
        state = state,
        textStyle = MaterialTheme.typography.labelLarge.copy(
            color = inputTextColor
        ),
        shape = RoundedCornerShape(25.dp),
        colors = OutlinedTextFieldDefaults.colors(
            focusedContainerColor = inputBackground,
            unfocusedContainerColor = inputBackground,
            focusedBorderColor = InputBorderDark,
            unfocusedBorderColor = Color.Transparent,
        ),

        leadingIcon = {
            Icon(
                painter = painterResource(id = R.drawable.search_ico),
                modifier = Modifier.size(24.dp),
                contentDescription = stringResource(R.string.search),
                tint = InputIconColor
            )
        },

        trailingIcon = {
            if (state.text.isNotEmpty()) {
                IconButton(onClick = { clear() }) {
                    Icon(
                        painter = painterResource(id = R.drawable.x_ico),
                        modifier = Modifier.size(24.dp),
                        contentDescription = stringResource(R.string.remove),
                        tint = InputIconColor
                    )
                }
            }
        }
    )

    if (state.text.isNotEmpty()) {
        Row {
            SmallButton(
                onClick = { onSearchChanged(state.text.toString(), "Word") },
                containerColor = if (currentFilter == "Word") Accent else Accent.copy(alpha = 0.24f),
                borderColor = Accent.copy(alpha = 0.45f),
                contentColor = inputTextColor
            ) {
                Text(
                    text = stringResource(R.string.word),
                    fontSize = 12.sp,
                    fontWeight = FontWeight.ExtraBold,
                    lineHeight = 12.sp,
                    letterSpacing = 0.sp,
                    color = SecondaryText,
                    maxLines = 1,
                    overflow = TextOverflow.Clip
                )
            }

            Spacer(modifier = Modifier.width(6.dp))

            SmallButton(
                onClick = { onSearchChanged(state.text.toString(), "Translation") },
                containerColor = if (currentFilter == "Translation") Cactus else Cactus.copy(alpha = 0.24f),
                borderColor = Cactus.copy(alpha = 0.45f),
                contentColor = inputTextColor
            ) {
                Text(
                    text = stringResource(R.string.translation),
                    fontSize = 12.sp,
                    fontWeight = FontWeight.ExtraBold,
                    lineHeight = 12.sp,
                    letterSpacing = 0.sp,
                    color = SecondaryText,
                    maxLines = 1,
                    overflow = TextOverflow.Clip
                )
            }
        }
    }
}