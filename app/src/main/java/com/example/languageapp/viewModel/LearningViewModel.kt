package com.example.languageapp.viewModel


import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.languageapp.data.DataManager
import com.example.languageapp.data.TtsManager
import com.example.languageapp.data.todayEpochDay
import com.example.languageapp.model.Category
import com.example.languageapp.model.Language
import com.example.languageapp.model.QuizQuestion
import com.example.languageapp.model.UserProgress
import com.example.languageapp.model.Word
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class LearningViewModel(application: Application) : AndroidViewModel(application) {

    private val dataManager = DataManager(application)
    private val tts = TtsManager(application)

    private val _language = MutableStateFlow(dataManager.loadLanguage())
    val language: StateFlow<Language> = _language.asStateFlow()

    private val _progress = MutableStateFlow(dataManager.loadProgress())
    val progress: StateFlow<UserProgress> = _progress.asStateFlow()

    // ---------- Language & content ----------

    fun selectLanguage(language: Language) {
        _language.value = language
        dataManager.saveLanguage(language)
    }

    fun wordsFor(category: Category?): List<Word> =
        dataManager.wordsFor(_language.value, category)

    fun dailyLesson(): List<Word> = dataManager.dailyLesson(_language.value)

    fun buildQuiz(category: Category?): List<QuizQuestion> =
        dataManager.buildQuiz(_language.value, category)

    fun speak(word: Word) {
        tts.speak(word.original, word.language.locale)
    }

    // ---------- Progress ----------

    fun markLearned(word: Word) {
        val current = _progress.value
        val today = todayEpochDay()
        val newStreak = when (current.lastStudyDay) {
            today -> current.streak
            today - 1 -> current.streak + 1
            else -> 1
        }
        save(
            current.copy(
                learnedIds = current.learnedIds + word.id,
                streak = newStreak,
                lastStudyDay = today
            )
        )
    }

    fun recordQuiz(correct: Int, total: Int) {
        val current = _progress.value
        save(
            current.copy(
                quizAttempts = current.quizAttempts + total,
                quizCorrect = current.quizCorrect + correct
            )
        )
    }

    private fun save(updated: UserProgress) {
        _progress.value = updated
        dataManager.saveProgress(updated)
    }

    override fun onCleared() {
        tts.shutdown()
        super.onCleared()
    }
}