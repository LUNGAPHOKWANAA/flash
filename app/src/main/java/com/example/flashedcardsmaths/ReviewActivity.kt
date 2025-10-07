package com.example.flashedcardsmaths

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.flashedcardsmaths.databinding.ActivityReviewBinding
import com.example.flashedcardsmaths.model.QuizRepository
import com.example.flashedcardsmaths.ui.ReviewAdapter

class ReviewActivity : AppCompatActivity() {
    private lateinit var binding: ActivityReviewBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityReviewBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.recycler.layoutManager = LinearLayoutManager (this)
        binding.recycler.adapter = ReviewAdapter(QuizRepository.questions)
    }
}