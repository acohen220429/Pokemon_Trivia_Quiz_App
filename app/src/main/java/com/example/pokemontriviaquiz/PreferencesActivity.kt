package com.example.pokemontriviaquiz

import android.os.Bundle
import android.widget.RadioButton
import android.widget.RadioGroup
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.button.MaterialButton

class PreferencesActivity : AppCompatActivity() {

    private lateinit var prefsManager: PreferencesManager

    private lateinit var rgDifficulty: RadioGroup
    private lateinit var rbDiffEasy: RadioButton
    private lateinit var rbDiffMedium: RadioButton
    private lateinit var rbDiffHard: RadioButton

    private lateinit var rgQuestionCount: RadioGroup
    private lateinit var rbLength6: RadioButton
    private lateinit var rbLength12: RadioButton

    private lateinit var rgFeedback: RadioGroup
    private lateinit var rbFeedbackOn: RadioButton
    private lateinit var rbFeedbackOff: RadioButton

    private lateinit var btnSavePreferences: MaterialButton

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_preferences)

        prefsManager = PreferencesManager(this)

        initViews()
        loadSavedPreferences()
        setupListeners()
    }

    override fun onPause() {
        super.onPause()
        savePreferences()
    }

    private fun initViews() {
        rgDifficulty = findViewById(R.id.rgDifficulty)
        rbDiffEasy = findViewById(R.id.rbDiffEasy)
        rbDiffMedium = findViewById(R.id.rbDiffMedium)
        rbDiffHard = findViewById(R.id.rbDiffHard)

        rgQuestionCount = findViewById(R.id.rgQuestionCount)
        rbLength6 = findViewById(R.id.rbLength6)
        rbLength12 = findViewById(R.id.rbLength12)

        rgFeedback = findViewById(R.id.rgFeedback)
        rbFeedbackOn = findViewById(R.id.rbFeedbackOn)
        rbFeedbackOff = findViewById(R.id.rbFeedbackOff)

        btnSavePreferences = findViewById(R.id.btnSavePreferences)
    }

    private fun loadSavedPreferences() {
        // Load Difficulty
        when (prefsManager.difficulty) {
            PreferencesManager.DIFFICULTY_MEDIUM -> rbDiffMedium.isChecked = true
            PreferencesManager.DIFFICULTY_HARD -> rbDiffHard.isChecked = true
            else -> rbDiffEasy.isChecked = true
        }

        // Load Question Count
        when (prefsManager.questionCount) {
            12 -> rbLength12.isChecked = true
            else -> rbLength6.isChecked = true
        }

        // Load Feedback Setting
        if (prefsManager.isFeedbackEnabled) {
            rbFeedbackOn.isChecked = true
        } else {
            rbFeedbackOff.isChecked = true
        }
    }

    private fun setupListeners() {
        btnSavePreferences.setOnClickListener {
            savePreferences()
            Toast.makeText(this, getString(R.string.preferences_saved), Toast.LENGTH_SHORT).show()
            finish()
        }
    }

    private fun savePreferences() {
        // Save Difficulty
        val selectedDifficulty = when (rgDifficulty.checkedRadioButtonId) {
            R.id.rbDiffMedium -> PreferencesManager.DIFFICULTY_MEDIUM
            R.id.rbDiffHard -> PreferencesManager.DIFFICULTY_HARD
            else -> PreferencesManager.DIFFICULTY_EASY
        }
        prefsManager.difficulty = selectedDifficulty

        // Save Question Count
        val selectedLength = when (rgQuestionCount.checkedRadioButtonId) {
            R.id.rbLength12 -> 12
            else -> 6
        }
        prefsManager.questionCount = selectedLength

        // Save Answer Feedback
        val isFeedbackOn = (rgFeedback.checkedRadioButtonId == R.id.rbFeedbackOn)
        prefsManager.isFeedbackEnabled = isFeedbackOn
    }
}
