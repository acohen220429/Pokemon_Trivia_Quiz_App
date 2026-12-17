package com.example.pokemontriviaquiz

enum class Difficulty {
    EASY, MEDIUM, HARD
}

/**
 * Data class representing a single Pokemon Trivia Question.
 *
 * @property id Unique identifier for the question.
 * @property questionText The text of the trivia question.
 * @property options List of 4 multiple-choice answers.
 * @property correctAnswerIndex 0-based index of the correct answer in the options list.
 * @property difficulty The difficulty level of the question.
 */
data class Question(
    val id: Int,
    val questionText: String,
    val options: List<String>,
    val correctAnswerIndex: Int,
    val difficulty: Difficulty = Difficulty.EASY
)
