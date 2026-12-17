package com.example.pokemontriviaquiz

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.button.MaterialButton
import com.google.android.material.textfield.TextInputEditText

class MainActivity : AppCompatActivity() {

    companion object {
        const val EXTRA_PLAYER_NAME = "extra_player_name"
    }

    private lateinit var etPlayerName: TextInputEditText
    private lateinit var btnStartQuiz: MaterialButton
    private lateinit var btnPreferences: MaterialButton
    private lateinit var btnHelp: MaterialButton

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        etPlayerName = findViewById(R.id.etPlayerName)
        btnStartQuiz = findViewById(R.id.btnStartQuiz)
        btnPreferences = findViewById(R.id.btnPreferences)
        btnHelp = findViewById(R.id.btnHelp)

        btnStartQuiz.setOnClickListener {
            val nameInput = etPlayerName.text?.toString()?.trim()
            val playerName = if (!nameInput.isNullOrEmpty()) nameInput else "Trainer"

            val intent = Intent(this, QuizActivity::class.java).apply {
                putExtra(EXTRA_PLAYER_NAME, playerName)
            }
            startActivity(intent)
        }

        btnPreferences.setOnClickListener {
            startActivity(Intent(this, PreferencesActivity::class.java))
        }

        btnHelp.setOnClickListener {
            startActivity(Intent(this, HelpActivity::class.java))
        }
    }
}
