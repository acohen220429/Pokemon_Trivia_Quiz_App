package com.example.pokemontriviaquiz

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class QuizLogicTest {

    @Test
    fun testQuestionsRepositoryContainsAtLeastTenQuestions() {
        val questions = QuestionRepository.getQuestions()
        assertTrue("Questions count should be at least 10", questions.size >= 10)
    }

    @Test
    fun testQuestionsValidity() {
        val questions = QuestionRepository.getQuestions()
        for (q in questions) {
            assertTrue("Question text should not be empty", q.questionText.isNotBlank())
            assertEquals("Each question must have exactly 4 options", 4, q.options.size)
            assertTrue("Correct answer index must be between 0 and 3", q.correctAnswerIndex in 0..3)
            for (option in q.options) {
                assertTrue("Option text should not be empty", option.isNotBlank())
            }
        }
    }
}
