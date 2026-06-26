package com.example.armadillolearn.core.ui.theme

import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import com.example.armadillolearn.R

val Nunito =
        FontFamily(
                Font(resId = R.font.nunito_medium, weight = FontWeight.Medium, style = FontStyle.Normal),
                Font(resId = R.font.nunito_semi_bold, weight = FontWeight.SemiBold, style = FontStyle.Normal),
                Font(resId = R.font.nunito_bold, weight = FontWeight.Bold, style = FontStyle.Normal),
                Font(resId = R.font.nunito_extra_bold, weight = FontWeight.ExtraBold, style = FontStyle.Normal),
                Font(resId = R.font.nunito_black, weight = FontWeight.Black, style = FontStyle.Normal)
        )
