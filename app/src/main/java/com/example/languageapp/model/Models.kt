package com.example.languageapp.model

import java.util.Locale

enum class Language(val displayName: String, val flag: String, val locale: Locale) {
    SPANISH("Spanish", "🇪🇸", Locale("es", "ES")),
    FRENCH("French", "🇫🇷", Locale.FRANCE),
    GERMAN("German", "🇩🇪", Locale.GERMANY)
}

enum class Category(val title: String, val emoji: String) {
    VOCABULARY("Vocabulary", "📚"),
    PHRASES("Phrases", "💬"),
    SENTENCES("Sentences", "✍️"),
    GRAMMAR("Grammar", "📐")
}

data class Word(
    val id: String,
    val language: Language,
    val category: Category,
    val original: String,       // word in target language
    val translation: String,    // meaning in English
    val pronunciation: String,  // phonetic guide
    val example: String = ""
)

data class QuizQuestion(
    val word: Word,
    val options: List<String>,
    val correctIndex: Int
)

data class UserProgress(
    val learnedIds: Set<String> = emptySet(),
    val quizAttempts: Int = 0,
    val quizCorrect: Int = 0,
    val streak: Int = 0,
    val lastStudyDay: Long = -1L
)
class Models {
}