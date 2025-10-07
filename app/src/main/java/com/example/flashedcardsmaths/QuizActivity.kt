package com.example.flashedcardsmaths

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.compose.ui.test.isEnabled

private val ActivityQuizBinding.btnFalse: Any

annotation class ActivityQuizBinding

private var ERROR.text: String
private val ActivityQuizBinding.tvFeedback: Any
private val ActivityQuizBinding.tvFeedback: Any

class QuizActivity : AppCompatActivity () {
    private lateinit var binding: ActivityQuizBinding
    private var currentIndex = 0
    private var selectedAnswer: Boolean? = null
    private val totalQuestion get() = QuizRepository.questions.size

    override fun onCreate (savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityQuizBinding.inflate(layoutInflater)
        setContentView(binding.root)

        showQuestion()

        binding.btnTrue.setOnClickListener { selectAnswer(true) }
        binding.btnFalse.setOnClickListener { selectAnswer(false) }

        binding.btnNext.setOnClickListener {
            if (selectedAnswer == null) {
                binding.tvFeedback.text = "Please select an answer."
                return@setOnClickListener
            }

            // check answer and give immediate feedback
            val q = QuizRepository.questions[currentIndex]
            if (selectedAnswer == q.correctAnswer) {
                QuizRepository.correctCount++
                binding.tvFeedback.text = "Correct!"
            } else {
                val correctText = if (q.correctAnswer) "True" else "False"
                binding.tvFeedback.text = "Incorrect - correct answer: $correctText"
            }

            //disable answer buttons after answering current question
            binding.btnTrue.isEnabled = false
            binding.btnFalse.isEnabled = false

            //move to next question or show score
            currentIndex++
            if (currentIndex >= totalQuestions) {
                val intent = Intent(this, ScoreActivity::class.java).apply {
                    putExtra(ScoreActivity.EXTRA_SCORE, QuizRepository.correctCount)
                    putExtra(ScoreActicity.EXTRA_TOTAL, totalQuestions)
                }
                startActivity(intent)
                finish()
            } else {
                selectedAnswer = null
                binding.tvSelected.text = ""
                binding.btnTrue.isEnabled = true
                binding.btnFalse.isEnabled = true
                "".also { binding.tvFeedback.text = it }
                showQuestion()
            }
        }
    }

    private fun showQuestion() {
        val q = QuizRepository.questions[currentIndex]
        binding.tvQuestion.text = q.text
        binding.tvProgress.text = "Question ${currentIndex + 1} / $totalQuestions"
        binding.btnNext.text = if (currentIndex == totalQuestions -1)"Finish" else "Next"
    }
    private fun selectAnswer(answer:Boolean) {
        selectedAnswer = answer
        binding.tvSelected.text = "Selected: ${if (answer) "True" else "False"}"
    }
}