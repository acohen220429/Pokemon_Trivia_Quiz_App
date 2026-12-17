package com.example.pokemontriviaquiz

import android.content.Context
import android.content.SharedPreferences

class PreferencesManager(context: Context) {

    private val prefs: SharedPreferences =
        context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

    var difficulty: String
        get() = prefs.getString(KEY_DIFFICULTY, DIFFICULTY_EASY) ?: DIFFICULTY_EASY
        set(value) {
            prefs.edit().putString(KEY_DIFFICULTY, value).apply()
        }

    var questionCount: Int
        get() = prefs.getInt(KEY_QUESTION_COUNT, DEFAULT_QUESTION_COUNT)
        set(value) {
            prefs.edit().putInt(KEY_QUESTION_COUNT, value).apply()
        }

    var isFeedbackEnabled: Boolean
        get() = prefs.getBoolean(KEY_SHOW_FEEDBACK, DEFAULT_FEEDBACK_ENABLED)
        set(value) {
            prefs.edit().putBoolean(KEY_SHOW_FEEDBACK, value).apply()
        }

    companion object {
        private const val PREFS_NAME = "pokemon_quiz_prefs"

        const val KEY_DIFFICULTY = "key_difficulty"
        const val KEY_QUESTION_COUNT = "key_question_count"
        const val KEY_SHOW_FEEDBACK = "key_show_feedback"

        const val DIFFICULTY_EASY = "EASY"
        const val DIFFICULTY_MEDIUM = "MEDIUM"
        const val DIFFICULTY_HARD = "HARD"

        const val DEFAULT_QUESTION_COUNT = 6
        const val DEFAULT_FEEDBACK_ENABLED = true
    }
}
