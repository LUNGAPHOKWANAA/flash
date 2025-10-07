package com.example.flashedcardsmaths


import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class WelcomeActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_welcome)

        val tvTitle: TextView = findViewById(R.id.tvTitle)
        val tvDescription: TextView = findViewById(R.id.tvDescription)
        val btnStart: Button = findViewById(R.id.btnStart)

        tvTitle.text = "Math Flashcards"
        tvDescription.text =
            "Welcome to Math Flashcards! Test your math skills with quick True/False questions."

        btnStart.setOnClickListener {
            QuizRepository.reset()
            QuizRepository.shuffleQuestions()
            startActivity(Intent(this, QuizActivity::class.java))
        }
    }
}