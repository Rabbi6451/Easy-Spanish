package com.example.vocabularyapps.data

data class VocabularyItem(
    val id: Int,
    val english: String,
    val spanish: String,
    val phonetic: String,
    val partOfSpeech: String,
    val exampleEnglish: String,
    val exampleSpanish: String,
    val category: String
)
