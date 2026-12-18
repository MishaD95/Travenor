package com.example.travenor

import android.graphics.Color
import android.text.Spannable
import android.text.SpannableString
import android.text.style.ForegroundColorSpan
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class OnboardingAdapter(
    private val items: List<OnboardingItem>
) : RecyclerView.Adapter<OnboardingAdapter.OnboardingViewHolder>() {

    inner class OnboardingViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        private val ivImage: ImageView = view.findViewById(R.id.ivOnboardImage)
        private val tvTitle: TextView = view.findViewById(R.id.tvOnboardTitle)
        private val tvDescription: TextView = view.findViewById(R.id.tvOnboardDescription)

        fun bind(item: OnboardingItem) {
            ivImage.setImageResource(item.imageResId)
            tvDescription.text = item.description

            val fullTitle = "${item.titlePrefix} ${item.highlightedWord}"
            val spannable = SpannableString(fullTitle)
            val startIndex = fullTitle.length - item.highlightedWord.length
            spannable.setSpan(
                ForegroundColorSpan(Color.parseColor("#FF7029")),
                startIndex,
                fullTitle.length,
                Spannable.SPAN_EXCLUSIVE_EXCLUSIVE
            )
            tvTitle.text = spannable
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): OnboardingViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_onboarding, parent, false)
        return OnboardingViewHolder(view)
    }

    override fun onBindViewHolder(holder: OnboardingViewHolder, position: Int) {
        holder.bind(items[position])
    }

    override fun getItemCount(): Int = items.size
}