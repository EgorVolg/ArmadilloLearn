package com.example.armadillolearn.feature.add_word

import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.foundation.layout.Box
import com.example.armadillolearn.core.ui.theme.Accent
import com.example.armadillolearn.core.ui.theme.Text
import androidx.compose.material3.OutlinedTextField
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.width
import androidx.compose.ui.graphics.Color
import com.example.armadillolearn.core.ui.theme.Cards
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.ui.Alignment
import androidx.compose.foundation.layout.PaddingValues
import com.example.armadillolearn.core.ui.theme.Primary

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.foundation.gestures.awaitEachGesture
import androidx.compose.foundation.gestures.awaitFirstDown
import androidx.compose.foundation.gestures.verticalDrag
import androidx.compose.foundation.layout.Row
import androidx.compose.ui.input.pointer.positionChange
import com.example.armadillolearn.data.repository.Word
import androidx.compose.ui.platform.LocalContext
import com.example.armadillolearn.core.ui.theme.ErrorRed


@Composable
fun AddWordPopUpScreen(
    viewModel: AddWordPopUpView, onShowWindow: () -> Unit, showToast: (ValidationResult) -> Unit
) {
    val context = LocalContext.current
    val wordState = rememberTextFieldState()
    val translationState = rememberTextFieldState()

    var offsetY by remember { mutableFloatStateOf(0f) }
    var hasAttemptedSave by remember { mutableStateOf(false) }
    var wordError by remember { mutableStateOf(false) }
    var translationError by remember { mutableStateOf(false) }

    fun validate() {
        wordError = validateWord(wordState.text.toString())
        translationError = validateTranslation(translationState.text.toString())
    }

    fun saveResult() {
        hasAttemptedSave = true
        validate()
        if (wordError || translationError) {
            return
        }
        val wordText = wordState.text.toString()
        val translationText = translationState.text.toString()

        viewModel.addWordAndReload(
            context, Word(
                words = listOf(wordText), translations = listOf(translationText)
            )
        )

        onShowWindow()
        showToast(
            ValidationResult(
                isValid = true,
                message = "Word saved successfully"
            )
        )
    }

    Column(
        modifier = Modifier
            .graphicsLayer {
                translationY = offsetY.coerceAtLeast(0f)
            }
            .background(Cards, RoundedCornerShape(30.dp))
            .padding(
                bottom = 24.dp, top = 18.dp, start = 18.dp, end = 18.dp
            )
            .pointerInput(Unit) {
                awaitEachGesture {
                    val down = awaitFirstDown()
                    var totalDrag = 0f

                    verticalDrag(down.id) { change ->
                        val dragAmount = change.positionChange().y
                        totalDrag += dragAmount
                        offsetY += dragAmount
                        change.consume()
                    }

                    if (totalDrag > 100f) {
                        onShowWindow()
                    } else {
                        offsetY = 0f
                    }
                }
            },
        verticalArrangement = Arrangement.spacedBy(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally

    ) {
        Box(
            modifier = Modifier.fillMaxWidth(),
            contentAlignment = Alignment.Center
        ) {
            Spacer(
                modifier = Modifier
                    .background(Text.copy(alpha = 0.34f), RoundedCornerShape(30.dp))
                    .width(48.dp)
                    .height(5.dp)
            )
        }

        Column(
            modifier = Modifier.pointerInput(Unit) {
                awaitEachGesture {
                    val down = awaitFirstDown()
                    var totalDrag = 0f

                    verticalDrag(down.id) { change ->
                        val dragAmount = change.positionChange().y
                        totalDrag += dragAmount
                        offsetY += dragAmount
                        change.consume()
                    }

                    if (totalDrag > 100f) {
                        onShowWindow()
                    } else {
                        offsetY = 0f
                    }
                }
            },
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text(
                text = "Add word", style = MaterialTheme.typography.headlineLarge
            )

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .border(if (wordError) 2.dp else 0.dp, ErrorRed, RoundedCornerShape(24.dp))
                    .background(Text, RoundedCornerShape(24.dp)),
                verticalArrangement = Arrangement.spacedBy(0.dp),
            ) {
                Text(
                    modifier = Modifier.padding(
                        start = 14.dp, end = 14.dp, top = 12.dp, bottom = 7.dp
                    ),
                    text = if (wordError) "Field Word cannot be empty!" else "Word",
                    color = if (wordError) ErrorRed else Primary.copy(alpha = 0.68f),
                    style = MaterialTheme.typography.labelSmall
                )
                OutlinedTextField(
                    modifier = Modifier
                        .padding(start = 14.dp, end = 14.dp, bottom = 12.dp)
                        .heightIn(min = 36.dp),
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
                            text = "Enter the word",
                            color = Primary.copy(alpha = 0.68f),
                            style = MaterialTheme.typography.titleMedium
                        )
                    })
            }

            Column(
                modifier = Modifier
                    .border(
                        if (translationError) 2.dp else 0.dp, ErrorRed, RoundedCornerShape(24.dp)
                    )
                    .fillMaxWidth()
                    .background(Text, RoundedCornerShape(24.dp)),
                verticalArrangement = Arrangement.spacedBy(0.dp),
            ) {
                Row() {
                    Text(
                        modifier = Modifier.padding(
                            start = 14.dp, end = 14.dp, top = 12.dp, bottom = 7.dp
                        ),
                        text = if (translationError) "Field Translation cannot be empty!" else "Translation",
                        color = if (translationError) ErrorRed else Primary.copy(alpha = 0.68f),
                        style = MaterialTheme.typography.labelSmall
                    )
                }
                OutlinedTextField(
                    modifier = Modifier
                        .padding(start = 14.dp, end = 14.dp, bottom = 12.dp)
                        .heightIn(min = 36.dp),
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
                            text = "Enter the translation",
                            color = Primary.copy(alpha = 0.68f),
                            style = MaterialTheme.typography.titleMedium
                        )
                    })
            }

            Button(
                modifier = Modifier.fillMaxWidth(), colors = ButtonDefaults.buttonColors(
                    containerColor = Accent, contentColor = Text,
                ), shape = RoundedCornerShape(18.dp), onClick = { saveResult() }) {
                Text(
                    text = "Save",
                    modifier = Modifier.padding(vertical = 7.dp),
                    style = MaterialTheme.typography.labelLarge
                )
            }
        }
    }
}
