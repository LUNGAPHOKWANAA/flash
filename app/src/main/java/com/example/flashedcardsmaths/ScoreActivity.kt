package com.example.flashedcardsmaths

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.flashedcardsmaths.databinding.ActivityScoreBinding
import com.example.flashedcardsmaths.model.QuizRepository

class ScoreActivity : AppCompatActivity() {
    companion object {
        const val EXTRA_SCORE = "extra_score"
        const val EXTRA_TOTAL = "extra_total"
    }

    private lateinit var binding: ActivityScoreBinding

    override fun OnCreate(savedInstanceState: Bundle?) {
        super.OnCreate(savedInstanceState)
        binding = ActivityScoreBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val score = intent.getIntExtra(EXTRA_SCORE,0)
        val total = intent.getIntExtra(EXTRA_TOTAL, 0)

        binding.tvScore.text = "You scored $score out of $total"

        val percentage = if (total > 0) score * 100 / total else 0
        binding.tvFeedback.text = when {
            percentage >= 80 -> "Great job!"
            percentage >=50 -> "Not bad - keep practising!"
            else -> "Keep practising - you got this!"
        }

        binding.btnReview.setOnClickListener {
            startActivity(Intent(this, ReviewActivity::class.java))
        }

        binding.btnRestart.setOnClickListener {
            QuizRepository.reset()
            startActivity(Intent(this, WelcomeActivity::class.java))
        }
    }
}