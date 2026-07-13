package com.armadillolearn.feature.add_word.components

import androidx.annotation.DrawableRes
import com.armadillolearn.R

enum class Flags(val code: String, @DrawableRes val iconRes: Int) {
    GB("en", R.drawable.en), IT("it", R.drawable.it), BG("bg", R.drawable.bg);
}


fun getFlagId(lang: String): Int {
    return Flags.entries.find { it.code == lang }?.iconRes ?: R.drawable.ru
}