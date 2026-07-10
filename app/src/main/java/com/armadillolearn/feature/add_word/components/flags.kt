package com.armadillolearn.feature.add_word.components

import androidx.annotation.DrawableRes
import com.armadillolearn.R

enum class Flags(val code: String, @DrawableRes val iconRes: Int) {
    GB("gb", R.drawable.gb), IT("it", R.drawable.it), BG("bg", R.drawable.bg);
}
