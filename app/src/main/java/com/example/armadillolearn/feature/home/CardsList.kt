package com.example.armadillolearn.feature.home

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.armadillolearn.core.ui.components.SearchWord

@Composable
fun CardsList() {
    Column(
        modifier = Modifier
            .fillMaxWidth()
    ) {
        SearchWord()
    }
}
