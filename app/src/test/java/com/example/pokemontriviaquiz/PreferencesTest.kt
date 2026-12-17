package com.example.pokemontriviaquiz

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class PreferencesTest {

    @Test
    fun testEasyQuestionsCount() {
        val easyQuestions = QuestionRepository.getQuestions(PreferencesManager.DIFFICULTY_EASY)
        assertEquals(25, easyQuestions.size)
        assertTrue(easyQuestions.all { it.difficulty == Difficulty.EASY })
    }

    @Test
    fun testMediumQuestionsCount() {
        val mediumQuestions = QuestionRepository.getQuestions(PreferencesManager.DIFFICULTY_MEDIUM)
        assertEquals(25, mediumQuestions.size)
        assertTrue(mediumQuestions.all { it.difficulty == Difficulty.MEDIUM })
    }

    @Test
    fun testHardQuestionsCount() {
        val hardQuestions = QuestionRepository.getQuestions(PreferencesManager.DIFFICULTY_HARD)
        assertEquals(25, hardQuestions.size)
        assertTrue(hardQuestions.all { it.difficulty == Difficulty.HARD })
    }

    @Test
    fun testQuizLengthTruncation() {
        val fullQuestions = QuestionRepository.getQuestions(PreferencesManager.DIFFICULTY_EASY)
        val sixQuestions = fullQuestions.take(6)
        assertEquals(6, sixQuestions.size)
        val twelveQuestions = fullQuestions.take(12)
        assertEquals(12, twelveQuestions.size)
    }
}
