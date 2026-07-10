package com.armadillolearn.feature.add_word.components

fun hasWordError(word: CharSequence): Boolean {
    return word.trim().isBlank()
}

fun hasTranslationError(translation: CharSequence): Boolean {
    return translation.trim().isBlank()
}
