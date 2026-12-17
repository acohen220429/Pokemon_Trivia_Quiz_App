package com.example.pokemontriviaquiz

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.ProgressBar
import android.widget.RadioButton
import android.widget.RadioGroup
import android.widget.ScrollView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.button.MaterialButton

class QuizActivity : AppCompatActivity() {

    private lateinit var prefsManager: PreferencesManager

    private lateinit var tvTrainerGreeting: TextView
    private lateinit var tvQuestionProgress: TextView
    private lateinit var quizProgressBar: ProgressBar
    private lateinit var quizContainer: ScrollView
    private lateinit var tvQuestionText: TextView
    private lateinit var rgAnswers: RadioGroup
    private lateinit var rbOption1: RadioButton
    private lateinit var rbOption2: RadioButton
    private lateinit var rbOption3: RadioButton
    private lateinit var rbOption4: RadioButton
    private lateinit var btnNextQuestion: MaterialButton

    private lateinit var resultContainer: ScrollView
    private lateinit var tvResultScore: TextView
    private lateinit var tvResultRank: TextView
    private lateinit var btnShareScore: MaterialButton
    private lateinit var btnReturnHome: MaterialButton

    private var playerName: String = "Trainer"
    private var questions: List<Question> = emptyList()
    private var currentQuestionIndex: Int = 0
    private var score: Int = 0

    private var isFeedbackEnabled: Boolean = true
    private var isShowingFeedback: Boolean = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_quiz)

        prefsManager = PreferencesManager(this)
        playerName = intent.getStringExtra(MainActivity.EXTRA_PLAYER_NAME) ?: "Trainer"
        isFeedbackEnabled = prefsManager.isFeedbackEnabled

        val difficulty = prefsManager.difficulty
        val count = prefsManager.questionCount
        questions = QuestionRepository.getQuestions(difficulty).take(count)

        initViews()
        setupListeners()
        displayQuestion()
    }

    private fun initViews() {
        tvTrainerGreeting = findViewById(R.id.tvTrainerGreeting)
        tvQuestionProgress = findViewById(R.id.tvQuestionProgress)
        quizProgressBar = findViewById(R.id.quizProgressBar)
        quizContainer = findViewById(R.id.quizContainer)
        tvQuestionText = findViewById(R.id.tvQuestionText)
        rgAnswers = findViewById(R.id.rgAnswers)
        rbOption1 = findViewById(R.id.rbOption1)
        rbOption2 = findViewById(R.id.rbOption2)
        rbOption3 = findViewById(R.id.rbOption3)
        rbOption4 = findViewById(R.id.rbOption4)
        btnNextQuestion = findViewById(R.id.btnNextQuestion)

        resultContainer = findViewById(R.id.resultContainer)
        tvResultScore = findViewById(R.id.tvResultScore)
        tvResultRank = findViewById(R.id.tvResultRank)
        btnShareScore = findViewById(R.id.btnShareScore)
        btnReturnHome = findViewById(R.id.btnReturnHome)

        tvTrainerGreeting.text = getString(R.string.trainer_greeting, playerName)
        quizProgressBar.max = questions.size
    }

    private fun setupListeners() {
        btnNextQuestion.setOnClickListener {
            handleNextButtonClick()
        }

        btnShareScore.setOnClickListener {
            val shareText = getString(
                R.string.score_summary,
                playerName,
                score,
                questions.size
            )
            val shareIntent = Intent(Intent.ACTION_SEND).apply {
                type = "text/plain"
                putExtra(Intent.EXTRA_TEXT, shareText)
            }
            startActivity(Intent.createChooser(shareIntent, getString(R.string.share_title)))
        }

        btnReturnHome.setOnClickListener {
            finish()
        }
    }

    private fun displayQuestion() {
        if (questions.isEmpty() || currentQuestionIndex >= questions.size) {
            showResults()
            return
        }

        val question = questions[currentQuestionIndex]

        tvQuestionProgress.text = getString(
            R.string.question_progress,
            currentQuestionIndex + 1,
            questions.size
        )
        quizProgressBar.progress = currentQuestionIndex + 1

        tvQuestionText.text = question.questionText

        val options = listOf(rbOption1, rbOption2, rbOption3, rbOption4)
        for (i in options.indices) {
            options[i].text = question.options[i]
            options[i].setBackgroundResource(R.drawable.bg_radio_option)
            options[i].isEnabled = true
        }

        rgAnswers.clearCheck()
        isShowingFeedback = false

        if (currentQuestionIndex == questions.size - 1) {
            btnNextQuestion.text = getString(R.string.finish_quiz)
        } else {
            btnNextQuestion.text = getString(R.string.next_question)
        }
    }

    private fun handleNextButtonClick() {
        if (isShowingFeedback) {
            // Player already saw feedback, advance to next question
            advanceToNextQuestion()
            return
        }

        val checkedRadioButtonId = rgAnswers.checkedRadioButtonId
        if (checkedRadioButtonId == -1) {
            Toast.makeText(
                this,
                getString(R.string.select_option_warning),
                Toast.LENGTH_SHORT
            ).show()
            return
        }

        val selectedIndex = when (checkedRadioButtonId) {
            R.id.rbOption1 -> 0
            R.id.rbOption2 -> 1
            R.id.rbOption3 -> 2
            R.id.rbOption4 -> 3
            else -> -1
        }

        val currentQuestion = questions[currentQuestionIndex]
        val isCorrect = (selectedIndex == currentQuestion.correctAnswerIndex)

        if (isCorrect) {
            score++
        }

        if (isFeedbackEnabled) {
            showAnswerFeedback(selectedIndex, currentQuestion.correctAnswerIndex, isCorrect)
        } else {
            advanceToNextQuestion()
        }
    }

    private fun showAnswerFeedback(selectedIndex: Int, correctIndex: Int, isCorrect: Boolean) {
        val options = listOf(rbOption1, rbOption2, rbOption3, rbOption4)

        // Disable options during feedback phase
        for (option in options) {
            option.isEnabled = false
        }

        // Highlight correct option in green
        options[correctIndex].setBackgroundResource(R.drawable.bg_option_correct)

        if (!isCorrect && selectedIndex in options.indices) {
            // Highlight selected wrong option in red
            options[selectedIndex].setBackgroundResource(R.drawable.bg_option_incorrect)
        }

        val feedbackMsg = if (isCorrect) {
            getString(R.string.feedback_correct)
        } else {
            getString(R.string.feedback_incorrect, options[correctIndex].text)
        }

        Toast.makeText(this, feedbackMsg, Toast.LENGTH_SHORT).show()

        isShowingFeedback = true
        btnNextQuestion.text = getString(R.string.continue_button)
    }

    private fun advanceToNextQuestion() {
        if (currentQuestionIndex + 1 < questions.size) {
            currentQuestionIndex++
            displayQuestion()
        } else {
            showResults()
        }
    }

    private fun showResults() {
        quizContainer.visibility = View.GONE
        resultContainer.visibility = View.VISIBLE

        tvResultScore.text = getString(
            R.string.score_summary,
            playerName,
            score,
            questions.size
        )

        val percentage = if (questions.isNotEmpty()) (score * 100) / questions.size else 0
        tvResultRank.text = when {
            percentage >= 90 -> getString(R.string.score_rank_master)
            percentage >= 70 -> getString(R.string.score_rank_expert)
            percentage >= 50 -> getString(R.string.score_rank_apprentice)
            else -> getString(R.string.score_rank_novice)
        }
    }
}
