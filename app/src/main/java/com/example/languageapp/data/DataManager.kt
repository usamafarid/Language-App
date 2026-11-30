package com.example.languageapp.data

import android.content.Context
import com.example.languageapp.model.Category
import com.example.languageapp.model.Language
import com.example.languageapp.model.QuizQuestion
import com.example.languageapp.model.UserProgress
import com.example.languageapp.model.Word
import org.json.JSONArray
import org.json.JSONObject

/** Single place for all data handling: word content, daily lessons, quizzes and local persistence. */
class DataManager(context: Context) {

    private val prefs = context.getSharedPreferences("language_learning_prefs", Context.MODE_PRIVATE)
    private val allWords = SeedData.words

    // ---------- Content ----------

    fun wordsFor(language: Language, category: Category? = null): List<Word> =
        allWords.filter { it.language == language && (category == null || it.category == category) }

    fun dailyLesson(language: Language, dayNumber: Long = todayEpochDay()): List<Word> {
        val pool = wordsFor(language)
        if (pool.isEmpty()) return emptyList()
        val count = minOf(5, pool.size)
        val start = ((dayNumber * 5) % pool.size).toInt()
        return List(count) { pool[(start + it) % pool.size] }
    }

    fun buildQuiz(language: Language, category: Category?, maxQuestions: Int = 5): List<QuizQuestion> {
        val questionWords = wordsFor(language, category).shuffled().take(maxQuestions)
        val pool = wordsFor(language)
        return questionWords.map { word ->
            val distractors = pool.filter { it.id != word.id }.shuffled().take(3).map { it.original }
            val options = (distractors + word.original).shuffled()
            QuizQuestion(word = word, options = options, correctIndex = options.indexOf(word.original))
        }
    }

    // ---------- Persistence ----------

    fun loadLanguage(): Language {
        val name = prefs.getString(KEY_LANGUAGE, Language.SPANISH.name) ?: Language.SPANISH.name
        return runCatching { Language.valueOf(name) }.getOrDefault(Language.SPANISH)
    }

    fun saveLanguage(language: Language) {
        prefs.edit().putString(KEY_LANGUAGE, language.name).apply()
    }

    fun loadProgress(): UserProgress {
        val json = prefs.getString(KEY_PROGRESS, null) ?: return UserProgress()
        return try {
            val obj = JSONObject(json)
            val arr = obj.optJSONArray("learned") ?: JSONArray()
            UserProgress(
                learnedIds = (0 until arr.length()).map { arr.getString(it) }.toSet(),
                quizAttempts = obj.optInt("attempts"),
                quizCorrect = obj.optInt("correct"),
                streak = obj.optInt("streak"),
                lastStudyDay = obj.optLong("lastDay", -1L)
            )
        } catch (e: Exception) {
            UserProgress()
        }
    }

    fun saveProgress(progress: UserProgress) {
        val obj = JSONObject().apply {
            put("learned", JSONArray(progress.learnedIds.toList()))
            put("attempts", progress.quizAttempts)
            put("correct", progress.quizCorrect)
            put("streak", progress.streak)
            put("lastDay", progress.lastStudyDay)
        }
        prefs.edit().putString(KEY_PROGRESS, obj.toString()).apply()
    }

    companion object {
        private const val KEY_LANGUAGE = "selected_language"
        private const val KEY_PROGRESS = "user_progress"
    }
}

fun todayEpochDay(): Long = System.currentTimeMillis() / 86_400_000L
