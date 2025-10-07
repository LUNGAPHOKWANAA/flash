package com.example.flashedcardsmaths

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.flashedcardsmaths.databinding.ItemReviewQuestionBinding
import com.example.flashedcardsmaths.model.Question

class ReviewAdapter (private val items: List<Question>) :
     RecyclerView.Adapter<ReviewAdapter.VH>() {
    inner class VH(val binding: ItemReviewQuestionBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val binding = ItemReviewQuestionBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return VH(binding)
    }

    override fun onBindViewHolder(holder: VH, position: Int) {
        val q = items[position]
        holder.binding.tvQuestion.text = q.text
        holder.binding.tvAnswer.text = "Answer: ${if (q.correctAnswer) "True" else "False"}"
    }

    override fun getItemCount(): Int = items.size
}